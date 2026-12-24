/**
 * Soccer-Themed Slot Machine Game
 * <p>
 * Description:
 * This Java-based game combines the excitement of a slot machine with soccer.
 * Players spin reels featuring iconic soccer jerseys (e.g., Messi's #10, Ronaldo's #7, Haaland's #11)
 * to match symbols and win rewards. Special features like wildcards, missions, and soccer trivia
 * enhance gameplay and add strategic elements. Players start with an initial bank balance and
 * their goal is to maximize their winnings while enjoying smooth animations and engaging mechanics.
 * <p>
 * Features:
 * - Betting and winning mechanics:
 * - 2x bet for matching 2 symbols.
 * - 10x bet for matching 3 symbols.
 * - Wildcards increase chances of winning.
 * - Mission system for additional rewards.
 * - Score tracker to display game history (bets, winnings, and losses).
 * - Soccer trivia for a second chance to earn money when players lose.
 * - Spinning animation for a smooth and immersive experience.
 * <p>
 * Author: Andy Dinh
 * Date: 21/1/2025
 * Course: ICS3U1
 * School: Humberside CI
 * <p>
 * Instructions:
 * 1. Launch the program.
 * 2. Navigate the menu to start the game, view instructions, or exit.
 * 3. Place bets, spin the reels, and match symbols to win.
 * 4. Complete missions and use wildcards strategically to maximize rewards.
 * 5. If you lose all your money, answer a soccer trivia question for a second chance.
 * <p>
 * Have fun and good luck
 */


import hsa_ufa3.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import javax.swing.*;

class DinhAndy8Of8 {
    static int bankbalance = 100;
    static Boolean mission1wascompleted = false;
    static Boolean mission2wascompleted = false;
    static int timesspun = 0;

    public static void main(String[] args) {
        Console c = new Console(800, 800, 25, "GAMBLING IS THE GOAT");
        Image poster = c.image.load("./Images/poster.png");

        int cycle = 0;

        while (true) {
            cycle++;

            // If user decides to play the game
            if (c.isKeyDown(KeyEvent.VK_SPACE)) {
                drawtheslotmachine(c);
            }

            // If user decides to quit the game
            if (c.isKeyDown(KeyEvent.VK_BACK_SPACE)) {
                c.clear();
                c.setBackgroundColor(Color.WHITE);
                c.text.draw("Exiting program...", 300, 700);
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException ex) {
                }
                System.exit(0);
            }
            synchronized (c) {
                // Drawing the main menu
                c.clear();
                if (cycle % 40 == 0) {

                    c.setBackgroundColor(new Color((int) (Math.random() * 256), (int) (Math.random() * 256), (int) (Math.random() * 256)));
                }
                c.text.setFont(new Font("Helvetica", Font.BOLD, 25));
                c.text.draw("WELCOME! PRESS SPACE TO PLAY ", 0, 200);
                c.text.draw(" OR ESC TO EXIT IF YOU WISH TO RETURN TO THE ", 0, 250);
                c.text.draw("MENU AT ANY TIME, BACKSPACE TO EXIT PROGRAM", 0, 300);
                c.text.draw("MATCH 2 = WIN 2X BET. MATCH 3 = WIN 10X BET", 0, 350);
                c.text.draw("THERE IS OCCASIONALLY A WILDCARD SYMBOL", 0, 400);
                c.text.draw("THESE ARE MARKED BY A '777' ", 0, 450);
                c.text.draw("THESE SUBSTITUTE FOR ANY JERSEY", 0, 500);
                c.image.draw(poster, 600, 500);

            }
            c.clock(60);

        }
    }


    public static int playtheslotmachine(Console c) {
        // Spinning the slo(t machine
        int spinresult1 = (int) (Math.random() * 5) + 1;
        int spinresult2 = (int) (Math.random() * 4) + 1;
        int spinresult3 = (int) (Math.random() * 4) + 1;

        // Print for easier debugging
        System.out.println("Spin Result 1: " + spinresult1);
        System.out.println("Spin Result 2: " + spinresult2);
        System.out.println("Spin Result 3: " + spinresult3);
        int typeofrollresult;

        // Match 2 without wildcard
        if ((spinresult1 != 5) && ((spinresult1 == spinresult2 && spinresult1 != spinresult3) || (spinresult3 == spinresult1 && spinresult3 != spinresult2) || (spinresult3 == spinresult2 && spinresult3 != spinresult1))) {
            typeofrollresult = 1;
            System.out.println("Type of Roll Result: " + typeofrollresult);
            return 1;
        }

        // Match 3 with wildcard
        else if ((spinresult1 == 5 && spinresult2 == spinresult3)) {
            typeofrollresult = 2;
            System.out.println("Type of Roll Result: " + typeofrollresult);
            return 2;
        }

        // Match 2 with wildcard
        else if ((spinresult1 == 5 && spinresult2 != spinresult3)) {
            typeofrollresult = 3;
            System.out.println("Type of Roll Result: " + typeofrollresult);
            return 3;
        }

        // Match 3 without wildcard
        else if ((spinresult1 == spinresult2 && spinresult1 == spinresult3)) {
            typeofrollresult = 4;
            System.out.println("Type of Roll Result: " + typeofrollresult);
            return 4;
        }

        // No match
        else {
            typeofrollresult = 5;
            System.out.println("Type of Roll Result: " + typeofrollresult);
            return 5;
        }
    }


    public static void drawtheslotmachine(Console c) {
        Image messi = c.image.load("./Images/messi.png");
        Image beckham = c.image.load("./Images/beckham.png");
        Image haaland = c.image.load("./Images/haaland.png");
        Image ronaldo = c.image.load("./Images/ronaldo.png");
        Image wildcard = c.image.load("./Images/wildcard.png");
        ArrayList<Integer> betrecords = new ArrayList<>();
        ArrayList<Integer> bankbalancerecords = new ArrayList<>();
        Color slotitselfcolor = new Color(200, 200, 200);
        Color slotcolor1 = new Color(0, 115, 255);
        Color slotcolor2 = new Color(57, 255, 20);
        Color slotcolor3 = new Color(255, 102, 0);
        Color grasscolor = new Color(0, 128, 85);
        Color machinecolor = new Color(242, 189, 44);
        Color randomcolor = new Color((int) (Math.random() * 256), (int) (Math.random() * 256), (int) (Math.random() * 256));

        int buttonX = 715, buttonY = 500, typeofrollresult = 0, testimer = 0, bet = 0, timesplayedtrivia = 0, counterforcompletedmission1 = 0, counterforcompletedmission2 = 0;

        Boolean buttonwaspressed = false, isdrawingresult = false;

        JButton myButton = c.component.addJButton("SPIN", buttonX, buttonY, 75, 150);

        JButton pressedButton = null;
        while (true) {
            // Checking if a button is pressed
            for (ConsoleEvent event : c.getEvents()) {
                if (event != null && event.isType(ConsoleEvent.ACTIONEVENT)) {
                    if (event.getSource() == myButton) {
                        pressedButton = myButton;
                    }
                }
            }

            // Checking if the user wants to return to the main menu
            if (c.isKeyDown(KeyEvent.VK_ESCAPE)) {
                c.setBackgroundColor(Color.WHITE);
                c.setColor(Color.BLACK);
                myButton.setVisible(false);
                break;
            }
            if (c.isKeyDown(KeyEvent.VK_R)) {
                myButton.setVisible(false);
                drawBetRecords(bankbalancerecords, c, betrecords);
                myButton.setVisible(true);
            }


            // Spinning Animation conditions and placing bets
            if (pressedButton != null) {
                timesspun++;
                typeofrollresult = playtheslotmachine(c);
                if (pressedButton == myButton) {
                    if (testimer < 300) {
                        buttonwaspressed = true;
                    }
                    myButton.setVisible(false);
                    bet = betting(c, bankbalance);
                    myButton.setVisible(true);
                    betrecords.add(bet);
                    if (bet == 0) {
                        buttonwaspressed = false;
                    }
                }
            }

            // Drawing the result of the slot machine, checking for missions
            if (isdrawingresult) {

                // Drawing the result of the slot machine,randomized
                c.setColor(slotitselfcolor);
                c.shape.fillRect(175, 265, 95, 270);
                c.shape.fillRect(345, 265, 95, 270);
                c.shape.fillRect(515, 265, 95, 270);
                drawResults(c, messi, beckham, haaland, ronaldo, wildcard, typeofrollresult);

                // Checking the results to see if a mission is completed
                switch (typeofrollresult) {
                    case 1 -> {
                        bankbalance += (bet * 2);
                        bankbalancerecords.add(bankbalance);
                        for (int i = 0; i < bankbalancerecords.size(); i++) {
                            System.out.println("Turn Number " + (i + 1));
                            System.out.println("Balance(Excluding missions) " + bankbalancerecords.get(i));
                            System.out.println("Bet " + betrecords.get(i));
                        }
                        mission2wascompleted = true;
                    }
                    case 3 -> {
                        bankbalance += (bet * 2);
                        bankbalancerecords.add(bankbalance);
                        for (int i = 0; i < bankbalancerecords.size(); i++) {
                            System.out.println("Turn Number " + (i + 1));
                            System.out.println("Balance(Excluding missions) " + bankbalancerecords.get(i));
                            System.out.println("Bet " + betrecords.get(i));
                        }
                        mission2wascompleted = true;
                    }
                    case 2 -> {
                        bankbalance += (bet * 10);
                        bankbalancerecords.add(bankbalance);
                        for (int i = 0; i < bankbalancerecords.size(); i++) {
                            System.out.println("Turn Number " + (i + 1));
                            System.out.println("Balance(Excluding missions) " + bankbalancerecords.get(i));
                            System.out.println("Bet " + betrecords.get(i));
                        }
                        mission1wascompleted = true;
                    }
                    case 4 -> {
                        bankbalance += (bet * 10);
                        bankbalancerecords.add(bankbalance);
                        for (int i = 0; i < bankbalancerecords.size(); i++) {
                            System.out.println("Turn Number " + (i + 1));
                            System.out.println("Balance(Excluding missions) " + bankbalancerecords.get(i));
                            System.out.println("Bet " + betrecords.get(i));
                        }
                        mission1wascompleted = true;
                    }
                    default -> {
                        bankbalance -= bet;
                        bankbalancerecords.add(bankbalance);
                        for (int i = 0; i < bankbalancerecords.size(); i++) {
                            System.out.println("Turn Number " + (i + 1));
                            System.out.println("Balance(Including missions) " + bankbalancerecords.get(i));
                            System.out.println("Bet " + betrecords.get(i));
                        }
                    }
                }

                // Checking if the missions are completed and ensuring it is a one-time event
                if (mission1wascompleted && counterforcompletedmission1 == 0) {
                    bankbalance += 200;
                    counterforcompletedmission1++;
                }
                if (mission2wascompleted && counterforcompletedmission2 == 0) {
                    bankbalance += 100;
                    counterforcompletedmission2++;
                }
                if (timesspun == 5) {
                    bankbalance += 50;
                }

                // Pausing so the player can digest the information
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException ex) {
                }

                // Make the button visible again and nullify the if statement
                myButton.setVisible(true);
                isdrawingresult = false;
            }

            // Offering a chance to play trivia games
            if (bankbalance == 0 && timesplayedtrivia == 0) {
                // Hiding the button and setting up the trivia game
                myButton.setVisible(false);
                Boolean wonthegame = triviagame(c, bankbalancerecords, betrecords);

                // Checking if they won the game
                if (wonthegame) {
                    c.clear();
                    c.text.draw("Trivia won. $100 will be added. Returning...", 200, 400);
                    c.text.draw("Note that records will be deleted since this is starting over from scratch", 100, 500);
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException ex) {
                    }
                    // Setting button visibility and updating bank balance. Also make it so they can't play again.
                    bankbalancerecords.clear();
                    betrecords.clear();
                    myButton.setVisible(true);
                    bankbalance += 100;
                    timesplayedtrivia++;
                }


                // If they lose the game/click escape
                else {
                    c.clear();
                    c.setBackgroundColor(Color.WHITE);
                    myButton.setVisible(false);
                    c.text.draw("You lost/gave up. Exiting...", 200, 400);
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException ex) {
                    }
                    System.exit(0);
                }
            }

            // If they have played the trivia game already before
            else if (bankbalance == 0 && timesplayedtrivia > 0) {
                c.clear();
                c.setBackgroundColor(Color.WHITE);
                myButton.setVisible(false);
                c.text.draw("Insufficient money! Exiting now.", 200, 400);
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException ex) {
                }
                System.exit(0);
            }

            synchronized (c) {
                // Drawing loop. Setting background color
                c.setBackgroundColor(grasscolor);
                c.clear();

                // Drawing the machine(machine and connection to handle as well as base of handle)
                c.setColor(machinecolor);
                c.shape.fillRoundRect(100, 200, 600, 400, 50, 50);
                c.shape.fillRoundRect(700, 400, 25, 75, 25, 25);
                c.shape.fillRect(725, 410, 50, 55);
                c.shape.fillRect(125, 600, 550, 500);

                // Outline of slot 1
                c.setColor(slotcolor1);
                c.shape.fillRoundRect(160, 250, 125, 300, 25, 25);

                // Outline of slot 2
                c.setColor(slotcolor2);
                c.shape.fillRoundRect(330, 250, 125, 300, 25, 25);

                // Outline of slot 3
                c.setColor(slotcolor3);
                c.shape.fillRoundRect(500, 250, 125, 300, 25, 25);

                // Content of the 3 slots
                c.setColor(slotitselfcolor);
                c.shape.fillRect(175, 265, 95, 270);
                c.shape.fillRect(345, 265, 95, 270);
                c.shape.fillRect(515, 265, 95, 270);
                c.shape.drawRect(175, 265, 95, 270);
                c.shape.drawRect(345, 265, 95, 270);
                c.shape.drawRect(515, 265, 95, 270);

                // Various cosmetics and texts
                c.setColor(Color.BLACK);

                // Outline of the 3 slots border
                c.shape.drawRoundRect(160, 250, 125, 300, 25, 25);
                c.shape.drawRoundRect(330, 250, 125, 300, 25, 25);
                c.shape.drawRoundRect(500, 250, 125, 300, 25, 25);

                // The handle's outline
                c.shape.drawRoundRect(700, 400, 25, 75, 25, 25);
                c.shape.drawRoundRect(100, 200, 600, 400, 50, 50);
                c.shape.drawRect(725, 410, 50, 55);
                c.shape.fillRoundRect(745, 355, 10, 60, 10, 10);
                c.shape.fillOval(738, 340, 25, 25);
                c.shape.drawRect(125, 600, 550, 500);
                c.text.draw("Press ESC to quit this anytime", 300, 700);
                c.text.draw("Press R to view records", 300, 750);

                // Bulb of the handle(red ball)
                c.setColor(Color.RED);
                c.shape.fillOval(738, 340, 25, 25);


                // Drawing mission boards and bank balance
                drawMissionBoard(c, mission1wascompleted, mission2wascompleted, timesspun);
                c.text.draw("Bank Balance: $" + bankbalance, 500, 100);

                // Drawing the spinning animation
                if (buttonwaspressed) {
                    drawspinninganimation(c, messi, beckham, haaland, ronaldo, typeofrollresult, randomcolor);
                    if (testimer == 300) {
                        testimer = 0;
                        isdrawingresult = true;
                        buttonwaspressed = false;
                    }
                    testimer++;
                    System.out.println(testimer);
                }
            }
            c.clock(60);
            pressedButton = null;

        }
    }

    // Drawing the record
    public static void drawBetRecords(ArrayList<Integer> bankrecords, Console c, ArrayList<Integer> betrecords) {
        while (true) {

            // If the user decides to exit
            if (c.isKeyDown(KeyEvent.VK_E)) {
                c.clear();
                c.text.draw("Exiting now...", 200, 200);
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException ex) {
                }
                break;
            }

            // Printing the records. Otherwise say the user haven't placed the bet
            synchronized (c) {
                c.clear();
                drawMissionBoard(c, mission1wascompleted, mission2wascompleted, timesspun);
                c.text.draw("10 recent winnings records(Note that first bank balance is always 100):", 0, 200);
                c.text.draw("Three symbols match: win 10x the bet. Two symbols match: win 2x the bet.", 0, 225);
                c.text.draw("No match: Lose bet. Press E to quit the records", 0, 250);

                // Checking if the array actually has something so I don't get an out of bounds
                if (!betrecords.isEmpty()) {
                    for (int i = 0; i < betrecords.size(); i++) {
                        c.text.draw("Turn number: " + (i + 1), 0, 275 + (i * 50));
                        c.text.draw("Balance(Including completed mission bonus) " + bankrecords.get(i) + ". Bet: " + betrecords.get(i), 0, 300 + (i * 50));
                    }
                }

                // If the array is empty
                else {
                    c.text.draw("No bet placed as of now", 0, 275);
                }

            }
        }
    }

    // Drawing the result based on the kind of type of roll result the spins give me
    public static void drawResults(Console c, Image messi, Image beckham, Image haaland, Image ronaldo, Image wildcard, int typeofrollresult) {

        // Initializing image array and jackpot checks as well as timer
        Image[] images = {messi, beckham, haaland, ronaldo, wildcard};
        Image hakari = c.image.load("./Images/Hakari.png");
        Image[] randomjackpotimage = {hakari, wildcard};
        Image slot1image = images[(int) (Math.random() * 5)];
        Image slot2image = images[(int) (Math.random() * 4)];
        Image slot3image = images[(int) (Math.random() * 4)];
        boolean jackpot = false;
        int timer = 0;

        // 2 matches without wildcard
        if (typeofrollresult == 1) {
            slot1image = images[(int) (Math.random() * 4)];
            while (((slot1image == slot2image) && (slot2image == slot3image)) || ((slot1image != slot3image)) && ((slot1image != slot2image) && (slot2image != slot3image))) {
                slot2image = images[(int) (Math.random() * 4)];
                slot3image = images[(int) (Math.random() * 4)];
            }
        }

        // 3 matches with wildcard
        else if (typeofrollresult == 2) {
            slot1image = wildcard;
            jackpot = true;
            while (slot2image != slot3image) {
                slot2image = images[(int) (Math.random() * 4)];
                slot3image = images[(int) (Math.random() * 4)];
            }
        }

        // Match 2 with wildcard
        else if (typeofrollresult == 3) {
            slot1image = wildcard;
            while (slot2image == slot3image) {
                slot2image = images[(int) (Math.random() * 4)];
                slot3image = images[(int) (Math.random() * 4)];
            }

        }

        // Match 3 without wildcard
        else if (typeofrollresult == 4) {
            slot1image = images[(int) (Math.random() * 4)];
            jackpot = true;
            while (!((slot1image == slot2image) && (slot2image == slot3image))) {
                slot2image = images[(int) (Math.random() * 4)];
                slot3image = images[(int) (Math.random() * 4)];
            }

        }

        // No match
        else if (typeofrollresult == 5) {
            slot1image = images[(int) (Math.random() * 4)];
            while (!((slot1image != slot2image) && (slot2image != slot3image) && (slot3image != slot1image))) {
                slot1image = images[(int) (Math.random() * 4)];
                slot2image = images[(int) (Math.random() * 4)];
                slot3image = images[(int) (Math.random() * 4)];
            }
        }

        // If they match 3(e.g jackpot)
        if (jackpot) {
            long periodforspinning = System.currentTimeMillis() + 5000;
            while (System.currentTimeMillis() < periodforspinning) {
                int wildcardx = (int) (Math.random() * 750);
                int wildcardy = (int) (Math.random() * 750);
                timer++;
                while ((wildcardx < 600 && wildcardx > 100) && (wildcardy > 200 && wildcardy < 600)) {
                    wildcardx = (int) (Math.random() * 750);
                    wildcardy = (int) (Math.random() * 750);
                }
                c.image.draw(randomjackpotimage[(int) (Math.random() * 2)], wildcardx, wildcardy);
                c.clock(60);
            }
        }

// Drawing the results finally
        System.out.println(typeofrollresult);
        c.image.draw(slot1image, 192, 400);
        c.image.draw(slot2image, 362, 400);
        c.image.draw(slot3image, 532, 400);
    }


    public static boolean triviagame(Console c, ArrayList<Integer> bankbalancerecords, ArrayList<Integer> betrecords) {
        // I asked ChatGPT to provide me more insight on how System.currentTimeMillis() works, and implemented it in my code
        // currenttimeMillis tracks the input time, and stores it as a last input time. Until I click again, it measures the difference and accepts my bet only if the delay is less than 1000 ms
        int bet = 0;
        long lastInputTime = System.currentTimeMillis();


        // Cooldown period in milliseconds
        int cooldown = 1000;
        Boolean didntplacebet = false;


        // Betting logic
        while (true) {
            if (c.isKeyDown(KeyEvent.VK_R)) {
                drawBetRecords(bankbalancerecords, c, betrecords);
            }

            // Drawing the trivia
            synchronized (c) {
                c.clear();
                c.text.setFont(new Font("Helvetica", Font.BOLD, 20));
                c.text.draw("Trivia to save your bank. One time only.", 0, 50);
                c.text.draw("Who wears the number 10 jersey? ", 0, 100);
                c.text.draw("1: Messi", 100, 150);
                c.text.draw("2: Beckham", 100, 200);
                c.text.draw("3: Haaland", 100, 250);
                c.text.draw("4: Ronaldo", 100, 300);
                c.text.draw("Enter the corresponding digit as an answer", 0, 350);
                c.text.draw("Current answer(0 means there is no answer) " + bet, 0, 400);
                c.text.draw("Press Esc to escape(if you don't want to play and lose) ", 0, 450);
                c.text.draw("Back Space to reset your answer", 0, 500);
                c.text.draw("Press enter to submit your answer", 0, 550);
            }

            // Get current time
            long currentTime = System.currentTimeMillis();
            // Check user input only if cooldown has passed
            if (currentTime - lastInputTime > cooldown) {
                if (c.isKeyDown(KeyEvent.VK_ENTER)) {
                    if (bet > 0 && bet <= 4) {
                        System.out.println("Bet placed: " + bet);
                        break;
                    } else {
                        c.text.draw("Invalid answer!", 300, 700);
                        System.out.println("Invalid bet!");
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException ex) {
                        }
                    }
                    lastInputTime = currentTime;
                } else if (c.isKeyDown(KeyEvent.VK_BACK_SPACE)) {
                    bet = 0; // Reset the bet
                    lastInputTime = currentTime;
                } else if (c.isKeyDown(KeyEvent.VK_ESCAPE)) {
                    didntplacebet = true;
                    break;
                } else {
                    // Loops through 1 to 4, and then check if any key between them is being held down(assuming we've already checked for invalid inputs previously)
                    for (int i = KeyEvent.VK_1; i <= KeyEvent.VK_4; i++) {
                        if (c.isKeyDown(i)) {
                            bet = i - KeyEvent.VK_0;
                            System.out.println("Current answer: " + 1);
                            break;
                        }
                    }
                }
            }


            c.clock(60); // Prevent the program from freezing
        }
        if (didntplacebet || bet != 1) {
            return false;
        } else {
            return true;
        }


    }


    public static void drawspinninganimation(Console c, Image messi, Image beckham, Image haaland, Image ronaldo, int typeofrollresult, Color randomcolor) {

        // Spinning animation, picking from random image
        Image[] images = {messi, beckham, haaland, ronaldo};
        int[] slots = {(int) (Math.random() * 4), (int) (Math.random() * 4), (int) (Math.random() * 4)};
        c.setColor(new Color((int) (Math.random() * 256), (int) (Math.random() * 256), (int) (Math.random() * 256)));
        c.shape.fillRect(175, 265, 95, 270);
        c.shape.fillRect(345, 265, 95, 270);
        c.shape.fillRect(515, 265, 95, 270);
        c.image.draw(images[slots[0]], (int) (Math.random() * 10) + 185, (int) (Math.random() * 200) + 275);
        c.image.draw(images[slots[1]], (int) (Math.random() * 10) + 355, (int) (Math.random() * 200) + 275);
        c.image.draw(images[slots[2]], (int) (Math.random() * 10) + 525, (int) (Math.random() * 200) + 275);
    }


    public static void drawMissionBoard(Console c, Boolean mission1wascompleted, Boolean mission2wascompleted, int timesspun) {

        // Drawing mission board.
        c.setColor(Color.LIGHT_GRAY);
        c.shape.fillRect(50, 50, 700, 130);
        c.setColor(Color.BLACK);
        c.text.setFont(new Font("Helvetica", Font.BOLD, 18));
        c.text.draw("Mission Board (One-time only):", 60, 80);

        // Different appearances depending on completion status of missions
        if (mission1wascompleted) {
            c.text.draw("1. Get a jackpot! - Completed", 60, 110);
        } else {
            c.text.draw("1. Get a jackpot! - Reward: $200", 60, 110);
        }
        if (mission2wascompleted) {
            c.text.draw("2. Get one partial match. - Completed", 60, 130);
        } else {
            c.text.draw("2. Get one partial match. - Reward: $100", 60, 130);
        }
        if (timesspun >= 5) {
            c.text.draw("3. Spin 5 times - Completed", 60, 150);
        } else {
            c.text.draw("3. Spin 5 times - Reward: $50", 60, 150);
        }
    }


    public static int betting(Console c, int bankbalance) {

        // Initialize betting variables
        int bet = 0;

        // Track last input time
        long lastInputTime = System.currentTimeMillis();

        // Cooldown period in milliseconds
        int cooldown = 1000;
        Boolean didntplacebet = false;


        // Betting logic
        while (true) {
            // Drawing prompt
            synchronized (c) {
                c.clear();
                c.text.setFont(new Font("Helvetica", Font.BOLD, 20));
                c.text.draw("Enter your bet(If number doesn't register, enter it until it does): ", 0, 100);
                c.text.draw("Bet: " + bet, 0, 200);
                c.text.draw("Press Enter to confirm, Backspace to reset and S to exit.", 0, 140);
                c.text.draw("Bank Balance: " + bankbalance, 0, 250);
            }


            // Get current time
            long currentTime = System.currentTimeMillis();


            // Check user input only if cooldown has passed
            if (currentTime - lastInputTime > cooldown) {
                if (c.isKeyDown(KeyEvent.VK_ENTER)) {
                    // Checks if bet is valid(less or equal to bankbalance)
                    if (bet > 0 && bet <= bankbalance) {
                        System.out.println("Bet placed: " + bet);
                        break;
                    } else {
                        c.text.draw("Invalid bet!", 300, 400);
                        System.out.println("Invalid bet!");
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException ex) {
                        }
                    }
                    lastInputTime = currentTime;
                }

                // Reset the bet
                else if (c.isKeyDown(KeyEvent.VK_BACK_SPACE)) {
                    bet = 0;
                    System.out.println("Bet reset.");
                    lastInputTime = currentTime;
                }

                // Quit the betting interface
                else if (c.isKeyDown(KeyEvent.VK_S)) {
                    didntplacebet = true;
                    break;
                }

                // If all conditions are met, it iterates 0 through 9, and convers char input to int. It then adds and displays it while updating the time.
                else {
                    for (int i = KeyEvent.VK_0; i <= KeyEvent.VK_9; i++) {
                        if (c.isKeyDown(i)) {
                            int digit = i - KeyEvent.VK_0;
                            bet = bet * 10 + digit;
                            System.out.println("Current bet: " + bet);
                            lastInputTime = currentTime;
                            break;
                        }
                    }
                }
            }


            c.clock(60);
        }

        // If the user didn't place a bet
        if (didntplacebet) {
            return 0;
        }

        // If the user placed a valid bet
        else {
            return bet;
        }
    }
}



