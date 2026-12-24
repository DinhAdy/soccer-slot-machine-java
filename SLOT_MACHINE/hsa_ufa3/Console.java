package hsa_ufa3;

import java.awt.*;
import javax.swing.*;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * Console is a custom JFrame-based window that provides an interactive
 * graphical console for text, graphics, audio, and user input, inspired by
 * the legacy HSA Console used in ICS courses. It serves as the main
 * interface for students to create graphical Java programs easily.
 */
public class Console extends JFrame {

   // Serialization version for JFrame compatibility (not usually modified)
   private static final long serialVersionUID = 1L;
   // Default console window properties
   private static final int DEFAULT_HEIGHT = 500;
   private static final int DEFAULT_WIDTH = 650;
   private static final int DEFAULT_FONTSIZE = 12;
   private static final String DEFAULT_NAME = "HSA_UFA Console";

   // The main drawing and event-handling surface (custom JPanel)
   public ConsoleCanvas canvas;
   // Helpers for sound, images, shapes, text, mouse, UI components, transforms
   public MixerAudio audio;
   public MixerImage image;
   public MixerShape shape;
   public MixerMouse mouse;
   public MixerText text;
   public MixerComponent component;
   public Transform transform;

   /**
    * Default constructor: creates a console window with default size, font, and name.
    */
   public Console() {
      this(DEFAULT_WIDTH, DEFAULT_HEIGHT, DEFAULT_FONTSIZE, DEFAULT_NAME);
   }

   /**
    * Constructor: creates a console with a specific font size.
    */
   public Console(int fontSize) {
      this(DEFAULT_WIDTH, DEFAULT_HEIGHT, fontSize, DEFAULT_NAME);
   }

   /**
    * Constructor: creates a console with a specific window title.
    */
   public Console(String name) {
      this(DEFAULT_WIDTH, DEFAULT_HEIGHT, DEFAULT_FONTSIZE, name);
   }

   /**
    * Constructor: creates a console with specified width and height in pixels.
    */
   public Console(int width, int height) {
      this(width, height, DEFAULT_FONTSIZE, DEFAULT_NAME);
   }

   /**
    * Constructor: creates a console with specified width, height, and font size.
    */
   public Console(int width, int height, int fontSize) {
      this(width, height, fontSize, DEFAULT_NAME);
   }

   /**
    * Constructor: creates a console with specified width, height, and name.
    */
   public Console(int width, int height, String name) {
      this(width, height, DEFAULT_FONTSIZE, name);
   }

   /**
    * Master constructor: creates a console with all custom settings.
    * Sets up the GUI and initializes all helper objects for graphics, input, etc.
    *
    * @param width    window width in pixels
    * @param height   window height in pixels
    * @param fontSize default font size for text output
    * @param name     window title
    */
   public Console(int width, int height, int fontSize, String name) {
      super(name); // Call JFrame constructor with title
      makeGUI(width, height, fontSize, name); // Create and configure window

      // Add event listeners to the canvas for keyboard and mouse input
      canvas.addKeyListener(canvas);
      canvas.addMouseListener(canvas);
      canvas.addMouseMotionListener(canvas);
      canvas.addMouseWheelListener(canvas);
      canvas.addFocusListener(canvas);

      // Initialize all Mixer (helper) objects for multimedia, input, and drawing
      audio = new MixerAudio(this);
      transform = new Transform();
      image = new MixerImage(canvas, transform, this);
      shape = new MixerShape(canvas, transform);
      text = new MixerText(canvas, transform, this);
      component = new MixerComponent(canvas);
      mouse = new MixerMouse(canvas);
   }

   /**
    * Retrieves all unconsumed events (keyboard, mouse, etc.) from the canvas.
    * Thread-safe: locks the event list during access.
    * @return array of current active ConsoleEvent objects
    */
   public ConsoleEvent[] getEvents() {
      ArrayList<ConsoleEvent> active = new ArrayList<>();
      // Lock the event list before copying
      synchronized (canvas.getEvents()) {
         for (ConsoleEvent e : canvas.getEvents()) {
            if (!e.isConsumed()) {
               active.add(e);
            }
         }
      }
      return active.toArray(new ConsoleEvent[0]);
   }

   // ---- Drawing Area and Color Methods ----

   /**
    * Gets the drawing area width in pixels.
    */
   public int getDrawWidth() {
      return canvas.getWidth();
   }

   /**
    * Gets the drawing area height in pixels.
    */
   public int getDrawHeight() {
      return canvas.getHeight();
   }

   /**
    * Clears the drawing area (graphics/text) on the canvas.
    */
   public void clear() {
      canvas.clear();
   }

   @Override
   public int getWidth() {
      return canvas.getWidth();
   }

   @Override
   public int getHeight() {
      return canvas.getHeight();
   }

   /**
    * Copies a rectangular area of the drawing canvas to another location (like a blit).
    */
   public void copyArea(int x, int y, int width, int height, int delta_x, int delta_y) {
      canvas.copyArea(x, y, width, height, delta_x, delta_y);
   }

   /**
    * Sets the current drawing/text color for subsequent operations.
    */
   public void setColor(Color c) {
      canvas.setColor(c);
   }

   /**
    * Sets the background color of the canvas.
    */
   public void setBackgroundColor(Color c) {
      canvas.setBackgroundColor(c);
   }

   /**
    * Sets the paint mode (normal overwrite) for graphics operations.
    */
   public void setPaintMode() {
      canvas.setPaintMode();
   }

   /**
    * Sets XOR drawing mode for special effects (e.g., flashing or erasing).
    */
   public void setXORMode(Color c) {
      canvas.setXORMode(c);
   }

   // ---- Keyboard and Mouse Input Methods ----

   /**
    * Checks if a specific key is currently held down.
    */
   public boolean isKeyDown(int key) {
      return canvas.isKeyDown(key);
   }

   /**
    * Gets an array of key codes for all keys currently held down.
    */
   public int[] getKeysDown() {
      return canvas.getKeysDown();
   }

   /**
    * Checks if a specific mouse button is currently pressed.
    */
   public boolean isMousePressed(int button) {
      for (ConsoleEvent e : getEvents()) {
         if (e.isType(ConsoleEvent.MOUSEPRESSED) && e.getButton() == button) {
            return true;
         }
      }
      return false;
   }

   /**
    * Checks if a specific mouse button was released.
    */
   public boolean isMouseReleased(int button) {
      for (ConsoleEvent e : getEvents()) {
         if (e.isType(ConsoleEvent.MOUSERELEASED) && e.getButton() == button) {
            return true;
         }
      }
      return false;
   }

   // ---- Timer Methods ----

   /**
    * Adds a timer that fires every 'interval' milliseconds.
    * Returns a reference to the Timer for management.
    */
   public Timer addTimer(int interval) {
      return canvas.addTimer(interval);
   }

   /**
    * Gets the number of times a timer has fired since creation or last reset.
    */
   public int getTimerValue(Timer myTimer) {
      return canvas.getTimerValue(myTimer);
   }

   /**
    * Resets the counter for the specified timer.
    */
   public boolean resetTimerValue(Timer myTimer) {
      return canvas.resetTimerValue(myTimer);
   }

   /**
    * Delays execution to achieve a specific frame rate (useful for game loops).
    * Also clears events if too many are pending (to prevent overflow).
    * @param hertz  Target frames per second
    */
   public void clock(double hertz) {
      try {
         TimeUnit.MILLISECONDS.sleep((int) (1000 / hertz));
      } catch (InterruptedException e) {
         System.err.println("Timer was interrupted. Continuing.");
         Thread.currentThread().interrupt();
      }
      // Prevent excessive event list growth
      if (canvas.getEvents().size() > 1000) {
         canvas.clearEvents();
      }
   }

   // ---- Text Cursor and Output Methods ----

   /**
    * Sets the text cursor (row/col) for console output (like classic text terminals).
    */
   public void setCursor(int row, int col) {
      canvas.setCursor(row, col);
   }

   /**
    * Gets the current column of the text cursor.
    */
   public int getColumn() {
      return canvas.getCurrentColumn();
   }

   /**
    * Gets the current row of the text cursor.
    */
   public int getRow() {
      return canvas.getCurrentRow();
   }

   /**
    * Gets the total number of columns in the text grid.
    */
   public int getNumColumns() {
      return canvas.getNumColumns();
   }

   /**
    * Gets the total number of rows in the text grid.
    */
   public int getNumRows() {
      return canvas.getNumRows();
   }

   // ---- Printing and Output Convenience Methods ----

   /**
    * Utility for formatted printing using String.format.
    */
   private void printFormatted(String format, Object... args) {
      print(String.format(Locale.US, format, args));
   }

   /**
    * Prints a string to the console output area.
    */
   public void print(String text) {
      canvas.print(text);
   }

   /**
    * Prints a newline character.
    */
   public void println() {
      print("\n");
   }

   /**
    * Prints a string followed by a newline.
    */
   public void println(String text) {
      print(text + "\n");
   }

   // ---- Overloaded print/println methods for all primitive types ----

   // Print/println for byte, char, double, float, int, long, short, boolean
   // Each provides optional field width/decimal places for formatting.

   // (Commented only one as example; all follow same logic.)

   /**
    * Prints a byte value.
    */
   public void print(byte number) { printFormatted("%d", number); }
   public void print(byte number, int fieldSize) { printFormatted("%" + fieldSize + "d", number); }

   public void print(char ch) { printFormatted("%s", String.valueOf(ch)); }
   public void print(char ch, int fieldSize) { printFormatted("%" + fieldSize + "s", String.valueOf(ch)); }

   public void print(double number) { printFormatted("%f", number); }
   public void print(double number, int fieldSize) { printFormatted("%" + fieldSize + "f", number); }
   public void print(double number, int fieldSize, int decimalPlaces) { printFormatted("%" + fieldSize + "." + decimalPlaces + "f", number); }

   public void print(float number) { printFormatted("%f", number); }
   public void print(float number, int fieldSize) { printFormatted("%" + fieldSize + "f", number); }
   public void print(float number, int fieldSize, int decimalPlaces) { printFormatted("%" + fieldSize + "." + decimalPlaces + "f", number); }

   public void print(int number) { printFormatted("%d", number); }
   public void print(int number, int fieldSize) { printFormatted("%" + fieldSize + "d", number); }

   public void print(long number) { printFormatted("%d", number); }
   public void print(long number, int fieldSize) { printFormatted("%" + fieldSize + "d", number); }

   public void print(short number) { print((int) number); }
   public void print(short number, int fieldSize) { print((int) number, fieldSize); }

   public void print(boolean value) { printFormatted("%s", String.valueOf(value)); }
   public void print(boolean value, int fieldSize) { printFormatted("%" + fieldSize + "s", String.valueOf(value)); }

   // println overloads for all primitive types (all call print, then println)

   public void println(byte number) { print(number); println(); }
   public void println(byte number, int fieldSize) { print(number, fieldSize); println(); }
   public void println(char ch) { print(ch); println(); }
   public void println(char ch, int fieldSize) { print(ch, fieldSize); println(); }
   public void println(double number) { print(number); println(); }
   public void println(double number, int fieldSize) { print(number, fieldSize); println(); }
   public void println(double number, int fieldSize, int decimalPlaces) { print(number, fieldSize, decimalPlaces); println(); }
   public void println(float number) { print(number); println(); }
   public void println(float number, int fieldSize) { print(number, fieldSize); println(); }
   public void println(float number, int fieldSize, int decimalPlaces) { print(number, fieldSize, decimalPlaces); println(); }
   public void println(int number) { print(number); println(); }
   public void println(int number, int fieldSize) { print(number, fieldSize); println(); }
   public void println(long number) { print(number); println(); }
   public void println(long number, int fieldSize) { print(number, fieldSize); println(); }
   public void println(short number) { print(number); println(); }
   public void println(short number, int fieldSize) { print(number, fieldSize); println(); }
   public void println(boolean value) { print(value); println(); }
   public void println(boolean value, int fieldSize) { print(value, fieldSize); println(); }

   // ---- Input Methods ----

   /**
    * Reads a single character from the user (blocking, no echo).
    */
   public char getChar() {
      return canvas.getChar(false);
   }

   /**
    * Reads a boolean value ("true" or "false") from the user. Throws error if input is invalid.
    */
   public boolean readBoolean() {
      String s = readToken().toLowerCase();
      if (s.equals("true"))
         return true;
      else if (s.equals("false"))
         return false;
      else {
         new FatalError("Unable to convert \"" + s + "\" to a boolean", this);
         return false;
      }
   }

   /**
    * Reads a byte value from user input.
    */
   public byte readByte() {
      String s = readToken();
      try {
         return Byte.parseByte(s);
      } catch (NumberFormatException e) {
         new FatalError("Unable to convert \"" + s + "\" to a byte", this);
         return 0;
      }
   }

   /**
    * Reads a double value from user input.
    */
   public double readDouble() {
      String s = readToken();
      return Double.parseDouble(s);
   }

   /**
    * Reads a float value from user input.
    */
   public float readFloat() {
      String s = readToken();
      try {
         return Float.parseFloat(s);
      } catch (NumberFormatException e) {
         new FatalError("Unable to convert \"" + s + "\" to a float", this);
         return 0.0f;
      }
   }

   /**
    * Reads an integer value from user input.
    */
   public int readInt() {
      String s = readToken();
      try {
         return Integer.parseInt(s);
      } catch (NumberFormatException e) {
         new FatalError("Unable to convert \"" + s + "\" to an int", this);
         return 0;
      }
   }

   /**
    * Reads a full line of text from user input.
    */
   public String readLine() {
      StringBuilder sb = new StringBuilder();
      char ch;
      do {
         ch = canvas.readChar();
      } while (ch == ' ');
      if (ch == '\n') ch = canvas.readChar();
      while (ch != '\n') {
         sb.append(ch);
         ch = canvas.readChar();
      }
      return sb.toString();
   }

   /**
    * Reads a long value from user input.
    */
   public long readLong() {
      String s = readToken();
      return Long.parseLong(s);
   }

   /**
    * Reads a short value from user input.
    */
   public short readShort() {
      String s = readToken();
      return Short.parseShort(s);
   }

   /**
    * Reads a single token (word or quoted string) from input.
    * Handles quoted strings and skips whitespace as appropriate.
    */
   public String readToken() {
      StringBuilder sb = new StringBuilder();
      char ch;
      do {
         ch = canvas.readChar();
      } while (Character.isWhitespace(ch));
      if (ch == '"') {
         ch = canvas.readChar();
         while (ch != '"') {
            sb.append(ch);
            ch = canvas.readChar();
            if (ch == '\n') {
               new FatalError("No terminating quote for quoted string", this);
            }
         }
         ch = canvas.readChar();
      } else {
         do {
            sb.append(ch);
            ch = canvas.readChar();
         } while (!Character.isWhitespace(ch));
      }
      while (ch == ' ' || ch == '\t') ch = canvas.readChar();
      if (ch != '\n') canvas.ungotChar = (int) ch;
      return sb.toString();
   }

   // ---- Graphics and Display Options ----

   /**
    * Enables or disables anti-aliasing for smoother graphics.
    */
   public void setAntiAliasing(boolean onOff) {
      canvas.setAntiAliasing(onOff);
   }

   /**
    * Sets the font for all text output and drawing.
    */
   public void setFont(Font f) {
      canvas.setFont(f);
   }

   /**
    * Closes the console window and terminates the program.
    */
   public void close() {
      // Stop the refresh timer in the canvas.
      canvas.stopTimer();
      dispose();
      System.exit(0);
   }

   /**
    * Internal method to build and configure the GUI window and main canvas.
    * This is called by all constructors.
    */
   private void makeGUI(int width, int height, int fontSize, String title) {
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setResizable(false);

      // Create the main drawing canvas (custom JPanel)
      canvas = new ConsoleCanvas(width, height, fontSize, title, this);
      canvas.setLayout(null);
      Container content = getContentPane();

      // Use a FlowLayout with zero horizontal and vertical gaps for layout
      FlowLayout fl = new FlowLayout(FlowLayout.LEFT, 0, 0);
      content.setLayout(fl);

      content.add(canvas);
      setFocusable(true);
      pack();

      setVisible(true);

      // Workaround to ensure canvas is focused (for key events)
      setAlwaysOnTop(true);
      setAlwaysOnTop(false);
      canvas.requestFocusInWindow();
   }
}
