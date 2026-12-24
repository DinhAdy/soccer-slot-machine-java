package hsa_ufa3;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/**
 * MixerText is a utility class for drawing strings on a custom ConsoleCanvas.
 * It supports text rendering with transformations, alignment, wrapping, shadows,
 * and loading fonts or text from files. Integrates with Transform and ConsoleCanvas.
 */
public class MixerText {

    private Transform transform;          // Applies affine transformations to text
    private ConsoleCanvas myCanvas;      // Drawing surface with font and color settings
    private JFrame myFrame;              // UI frame for error reporting

    // File search locations for loading fonts and text files
    private static final String[] CONTENT_ROOTS = {"", "src/", "./", "./src/"};
    private static final String SRC_PREFIX = "src/";
    private static int LEFT_ALIGNED = 0, RIGHT_ALIGNED = 1, CENTER_ALIGNED = 2;

    /**
     * Constructs a MixerText object tied to a canvas and transform system.
     *
     * @param canvas    the canvas to draw on
     * @param transform the transformation system to use
     * @param frame     the top-level frame for error dialogs
     */
    public MixerText(ConsoleCanvas canvas, Transform transform, JFrame frame) {
        this.myFrame = frame;
        this.myCanvas = canvas;
        this.transform = transform;
    }

    /**
     * Attempts to load a text file from various known root folders.
     *
     * @param path path to the text file (relative)
     * @return FileInputStream to the file, or triggers FatalError if not found
     */
    public FileInputStream loadTextFile(String path) {
        File temp = null;

        try {
            // Try loading from each configured root path
            for (String root : CONTENT_ROOTS) {
                temp = new File(root + path);
                if (temp.exists() && temp.isFile()) {
                    return new FileInputStream(temp);
                }
            }

            // Attempt to fix path by removing "src/" prefix if present
            if (path.startsWith(SRC_PREFIX)) {
                String tempPath = path.substring(SRC_PREFIX.length());
                temp = new File(tempPath);
                if (!temp.exists() || !temp.isFile()) {
                    new FatalError("Unable to load text file: " + path, myFrame);
                }
            }

            // Final attempt
            return new FileInputStream(temp);

        } catch (Exception e) {
            // Report failure and halt execution
            new FatalError("Unable to load text file: " + path, myFrame);
            return null;
        }
    }

    /**
     * Returns a Graphics2D context configured with current font and color settings.
     * Used internally to ensure consistent rendering setup.
     */
    private Graphics2D prepareGraphics() {
        Graphics2D g2d = (Graphics2D) myCanvas.getOffscreenGraphics();
        g2d.setColor(myCanvas.getForegroundColor());
        g2d.setFont(myCanvas.getStringFont());
        return g2d;
    }

    /**
     * Computes and returns the full line height (ascent + descent + leading)
     * based on the current font.
     */
    public int getLineHeight() {
        Graphics2D g2d = prepareGraphics();
        FontMetrics fm = g2d.getFontMetrics();
        return fm.getHeight() + fm.getLeading();
    }

    /**
     * Loads a TTF font from disk and applies the given style and size.
     * Searches multiple fallback paths to locate the file.
     *
     * @param path  relative path to the font file
     * @param style font style (Font.PLAIN, Font.BOLD, etc.)
     * @param size  font size in points
     * @return the loaded Font object, or triggers FatalError on failure
     */
    public Font loadFontFile(String path, int style, float size) {
        File temp;
        InputStream is = null;

        try {
            // Try each root directory
            for (String root : CONTENT_ROOTS) {
                temp = new File(root + path);
                if (temp.exists() && temp.isFile()) {
                    is = new FileInputStream(temp);
                    break;
                }
            }

            // Fallback attempt if file begins with "src/"
            if (is == null && path.startsWith(SRC_PREFIX)) {
                String tempPath = path.substring(SRC_PREFIX.length());
                temp = new File(tempPath);
                if (temp.exists() && temp.isFile()) {
                    is = new FileInputStream(temp);
                }
            }

            // Error if stream could not be resolved
            if (is == null) {
                new FatalError("Unable to create font: " + path, myFrame);
            }

            // Load and derive the font with style and size
            Font base = Font.createFont(Font.TRUETYPE_FONT, is);
            Font derived = base.deriveFont(style, size);
            is.close();
            return derived;

        } catch (Exception e) {
            new FatalError("Unable to create font: " + path, myFrame);
            return null;
        }
    }

    /**
     * Renders text using a transformation from the Transform system.
     * Used for rotated/scaled/skewed rendering.
     */
    private void drawTransformedString(String text, int x, int y) {
        TransformedObject tObj = transform.getOrCreateTransformedObject(text);
        Graphics2D g2d = (Graphics2D) myCanvas.getOffscreenGraphics();

        AffineTransform savedTransform = g2d.getTransform();
        g2d.transform(tObj.transform);  // Apply transformation
        g2d.setColor(myCanvas.getForegroundColor());
        g2d.setFont(myCanvas.getStringFont());
        g2d.drawString(text, x, y);
        g2d.setTransform(savedTransform); // Restore original
    }

    /**
     * Draws a single string at x,y with transformation applied.
     */
    public void draw(String text, int x, int y) {
        drawTransformedString(text, x, y);
    }

    /**
     * Draws right-aligned text by calculating its width and shifting x accordingly.
     */
    public void draw(String text, int x, int y, int alignment) {
        Graphics2D g2d = prepareGraphics();
        int textWidth = g2d.getFontMetrics().stringWidth(text);

        if (alignment == RIGHT_ALIGNED) {
            draw(text, x - textWidth, y);
        } else if (alignment == CENTER_ALIGNED) {
            draw(text, x - textWidth / 2, y);
        } else {
            draw(text, x, y);
        }
    }

    /**
     * Draws an array of strings as vertically stacked lines using default spacing.
     */
    public void drawMultiline(String[] lines, int x, int y) {
        int lineHeight = getLineHeight();
        for (int i = 0; i < lines.length; i++) {
            draw(lines[i], x, y + i * lineHeight);
        }
    }

    /**
     * Draws an array of strings as vertically stacked lines using default spacing.
     */
    public void drawMultiline(String[] lines, int x, int y, int spacing, int alignment) {


        for (int i = 0; i < lines.length; i++) {

            draw(lines[i], x, y + i * spacing, alignment);
        }
    }

    /**
     * Renders a plain string without transformation (used for wrapped text).
     */
    private void drawString(String text, int x, int y) {
        TransformedObject tObj = transform.getOrCreateTransformedObject(text);
        Graphics2D g2d = (Graphics2D) myCanvas.getOffscreenGraphics();

        AffineTransform saved = g2d.getTransform();
        g2d.transform(tObj.transform);
        g2d.setColor(myCanvas.getForegroundColor());
        g2d.setFont(myCanvas.getStringFont());
        g2d.drawString(text, x, y);
        g2d.setTransform(saved);
    }

    /**
     * Draws a string within horizontal margins, breaking it into lines as needed.
     * Handles '\n' characters and character-width-based line fitting.
     *
     * @param text        the input text to wrap and draw
     * @param x           initial x position
     * @param y           initial y position
     * @param marginLeft  left margin boundary
     * @param marginRight right margin boundary
     */
    public void draw(String text, int x, int y, int marginLeft, int marginRight) {
        if (text == null) {
            text = "<null>";
        }

        Font textFont = myCanvas.getStringFont();
        FontMetrics fm = myCanvas.getFontMetrics(textFont);
        int fontHeight = getLineHeight();

        // Split the full input into paragraphs using newlines
        String[] paragraphs = text.split("\n");
        int row = 0;

        for (String paragraph : paragraphs) {
            String[] words = paragraph.split(" ");
            StringBuilder line = new StringBuilder();
            int lineWidth = 0;

            for (int i = 0; i < words.length; i++) {
                String word = words[i];
                int wordWidth = fm.stringWidth(word + " ");

                // If the word is too wide and this is the first word in the line,
                // fall back to character-level wrapping
                if (wordWidth > marginRight - marginLeft && line.length() == 0) {
                    int c = 0;
                    while (c < word.length()) {
                        StringBuilder segment = new StringBuilder();
                        int segmentWidth = 0;

                        while (c < word.length()) {
                            char ch = word.charAt(c);
                            int charWidth = fm.charWidth(ch);
                            if (segmentWidth + charWidth > marginRight - marginLeft) break;

                            segment.append(ch);
                            segmentWidth += charWidth;
                            c++;
                        }

                        drawString(segment.toString(), marginLeft, y + row * fontHeight);
                        row++;
                    }
                    continue; // Move on to next word
                }

                // If adding this word would overflow, draw the current line and start a new one
                if (lineWidth + wordWidth > marginRight - marginLeft && line.length() > 0) {
                    drawString(line.toString(), marginLeft, y + row * fontHeight);
                    row++;
                    line = new StringBuilder();
                    lineWidth = 0;
                }

                // Add the word and space
                line.append(word).append(" ");
                lineWidth += wordWidth;
            }

            // Draw any remaining words in the buffer
            if (line.length() > 0) {
                drawString(line.toString().trim(), marginLeft, y + row * fontHeight);
                row++;
            }
        }
    }


    /**
     * /**
     * Draws text with a drop shadow offset by the given pixel value.
     * Useful for highlighting or separating text from background.
     */
    public void drawWithShadow(String text, int x, int y, Color shadowColor, int offset) {
        Graphics2D g2d = (Graphics2D) myCanvas.getOffscreenGraphics();
        Color originalColor = myCanvas.getForegroundColor();

        // Draw shadow text slightly offset
        g2d.setColor(shadowColor);
        g2d.drawString(text, x + offset, y + offset);

        // Draw foreground text in original color
        g2d.setColor(originalColor);
        g2d.drawString(text, x, y);
    }

    /**
     * Sets the font used by the canvas for future text drawing.
     *
     * @param f the new font to apply
     */
    public void setFont(Font f) {
        myCanvas.setFont(f);
    }
}
