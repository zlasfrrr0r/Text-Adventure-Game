package org.uob.a1;

import java.util.Scanner; 

public class Game {

    // Move command on a method of its own
    // Moves the player to specific direction and updates the player's position, returns the new one.
    
    private static Position playerMove(Position currentPosition, String direction) {
        int xCoord = currentPosition.xCoord();
        int yCoord = currentPosition.yCoord();

        switch (direction) {
            case "move north": xCoord--;
                break;
            case "move south": xCoord++;
                break;
            case "move east": yCoord++;
                break;
            case "move west": yCoord--;
                break;
            default:
                return null;
        }
        return new Position(xCoord, yCoord);
    }

    // Provides live feedback on where is the player with respect to the map 
    
    private static String playerHeadingTowards(Position position) {
        if (position.equals(new Position(0, 4)))
            return "The classroom is to your south.";
        if (position.equals(new Position(2, 4)))
            return "You are heading towards the hallway.";
        if (position.equals(new Position(3, 5)))
            return "The library is to your east. The hallway and the art room is to your west";
        if (position.equals(new Position(3, 3)))
            return "The art room is to your west. Hallway and library is to your east";
        if (position.equals(new Position(4, 2)))
            return "You are heading towards the science laboratory. Art room to your north. Teacher's room to your east";
        if (position.equals(new Position(6, 2)))
            return "You are heading towards the cafeteria.";
        if (position.equals(new Position(7, 4)) || position.equals(new Position(7,5)))
            return "The principal's office is to your east, the cafeteria is to your west";
        if (position.equals(new Position(8, 2)))
            return "You are heading towards the music room.";
        if (position.equals(new Position(9, 5)) || position.equals(new Position(9,4)))
            return "The computer lab 9 is to your east, music room to your west.";
        return "You are moving around the school..";
    }

    
    // Main function 
    public static void main(String[] args) {

        // Initialize room objects#

        Room classroom = new Room(           
        "Classroom 11A",
        "Rows of empty desks, faded chalk scribbles. Hours ago, this class was full of cheerful atmosphere, but now... there's nothing of that.",
        'C',
        new Position(1,4));
    
        Room hallway = new Room(
        "School Hallway",
        "Creepily silent corridor.. you hear a faint noise coming from the end.. or is your mind playing tricks on you?",
        'H',
        new Position(3,4));
    
        Room library = new Room(
        "Library",
        "It's not unusual for a libary to be silent, but this silence is eerie. Long lines of bookshelves all around you.",
        'L',
         new Position(3,6));

        Room art = new Room(
         "Art Room",
         "The room is filled with coloured papers and paints. Couple of canvases standing on a corner of the room. There are some supplies that doesn't feel like they are in the right place",
         'A',
         new Position(3,2));
    
         Room science = new Room(
         "Science Laboratory",
         "Equipments all over the place. Cabinets may hide something inside them.",
         'S',
         new Position(5,2));
    
         Room teachers = new Room(
         "Teacher's Room",
         "Strong smell of coffee covers the place. Aside from a folder in your teacher's desk, nothing else to look at.",
         'T',
         new Position(5,5));
    
         Room cafeteria = new Room(
         "Cafeteria",
         "Rows of lined up tables, but the place is different. For a second, that 'fear' sensation was gone.",
         'F',
         new Position(7,2));
    
         Room office = new Room(
         "Principle's Office",
         "As intimidating as ever. The dubious principal office is in front of you.",
         'P',
         new Position(7,5));
    
         Room music = new Room(
         "Music Room",
         "Filled with instruments and scattered sheets of music. This is where you spend most of your time at school.",
         'M',
         new Position(9,2));
    
         Room computer = new Room(
         "Computer Laboratory 9",
         "Rows of computers, all waiting to be used. There are no shortage of printers either.",         
         '9',
         new Position(9,5));

        // store all rooms in an array to make placeRoom() process easier.

        Room[] rooms = {classroom, hallway, library, art, science, teachers, cafeteria, office, music, computer};

        // initialize user's inventory, score and map objects.
        Inventory userInventory = new Inventory();
        Score userScore = new Score(100);
        Map userMap = new Map(10, 11);

        // place each room object in the map given its position and its symbol
        for (Room room : rooms) {
            userMap.placeRoom(room.getPosition(), room.getSymbol());
        }

        // player starting position
        Position playerPosition = new Position(0, 4);
        char playerSymbol = '#'; // symbol representing player in the map
        userMap.placePlayer(playerPosition, playerSymbol); // places the player in the map given their position and symbol

        // inform player about game rules and intro
        Scanner playerInput = new Scanner(System.in);
        System.out.println("Your homework is due tomorrow, and tongiht you remembered that you forgot it at your school. You are now in the school.. good luck finding it");
        System.out.println("You start with 100 points, you lose a point for every room you visit and get 10 points for every puzzle you solve, as well as 5 points for every item you obtain");
        System.out.println("You clear the game once you find your homework. You have no unlock items to do so.");
        // boolean to keep game running until turned off (false)
        boolean gameOn = true;

        // while the game is still running..
        while (gameOn) {
            // all player commands will be stored here
            System.out.println("Enter command");
            String command = playerInput.nextLine().trim().toLowerCase();

            // handling different commands using switch
            switch(command) {
                case "score":
                    System.out.println(userScore.currentScore());
                    continue;
                case "inventory": 
                    System.out.println(userInventory.displayInventory());
                    continue;
                case "map":
                    System.out.println(userMap.display());
                    continue;
                case "quit":
                    gameOn = false;
                    System.out.println("Good game.");
                    break;
                case "help":
                    System.out.println("Don't forget you can always use the items in your inventory.");
                    System.out.println("Use the school map if you are lost");
                    continue;
                default:
                    // otherwise, if command is not recognize, handle player movement
                    Position newPosition = playerMove(playerPosition, command);
                    if (newPosition == null) {
                        // if move is not recognised, show error and continue the loop
                        System.out.println("I don't recognize this command");
                        continue;
                    }

                    // check if player entered a room
                    for (Room room : rooms) {
                        if (playerPosition.equals(room.getPosition())) {
                            userMap.placePlayer(newPosition, room.getSymbol());
                        }
                    }

                    // show the player's current position on the map
                    System.out.println("Current Position: " + newPosition.xCoord() + "," + newPosition.yCoord());

                
                    boolean playerInsideRoom = false;  // Moved outside the if blocks to reset it each loop
                    userMap.placePlayer(playerPosition, ' ');  // player's traces
        
                    // Check and handle specific rooms and specific interations (story script)
                    if (newPosition.equals(classroom.getPosition())) {
                        userScore.visitRoom();
                        playerInsideRoom = true;
                        System.out.println("You're in the classroom. " + classroom.getDescription());
                        System.out.println("You pick up a chalk laying on the teacher's table.");
                        userInventory.addItem("Chalk");
                        System.out.println("There's some writing on the chalkboard");
                        command = playerInput.nextLine().trim().toLowerCase();
                        if (command.equals("look chalkboard")) {
                            System.out.println("There's a series of letters that form a word 'HKOWEMRO'. Use one of the items you have to solve this");
                            command = playerInput.nextLine().toLowerCase();
                            if (command.equals("use chalk")) {
                                System.out.println("You use chalk, now what's the answer?");
                                userInventory.removeItem("Chalk");
                            }
                            command = playerInput.nextLine().trim();
                            if (command.equals("HOMEWORK")) {
                                userScore.solvePuzzle();
                                System.out.println("Well done! You can move away from the classroom.");
                            }
                        }
                        userMap.placePlayer(newPosition, 'C');
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }

                    if (newPosition.equals(hallway.getPosition())) {
                        
                        userScore.visitRoom();
                        System.out.println("You're in the hallway. " + hallway.getDescription());
                        System.out.println("You get a map. This will be helpful.");
                        userScore.itemAdded();
                        userInventory.addItem("School Map");
                        playerInsideRoom = true;
                        userMap.placePlayer(playerPosition, 'H'); // update map symbol after player leaves the room
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }
        
                    if (newPosition.equals(art.getPosition())) {
                        playerInsideRoom = true;
                        userScore.visitRoom();
                        System.out.println("You're in the art room. " + art.getDescription());
                        System.out.println("You can look at the drawings.");
                        command = playerInput.nextLine().trim().toLowerCase();
                        if (command.equals("look drawings")) {
                            userScore.itemAdded();
                            System.out.println("You obtained a magnificent drawing. It looks great.");
                            userInventory.addItem("Magnificent Drawing");
                        }
                        userMap.placePlayer(playerPosition, 'A');
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }
                
                    if (newPosition.equals(library.getPosition())) {
                        playerInsideRoom = true;
                        userScore.visitRoom();
                        System.out.println("You're in the library. " + library.getDescription());
                        System.out.println("You want to look at the bookshelves.");
                        command  = playerInput.nextLine().trim().toLowerCase();
                        if (command.equals("look bookshelves")) {
                            System.out.println("You find a plastic bag peeking in between two books. Search the bag.");
                            command = playerInput.nextLine().trim().toLowerCase();
                            if (command.equals("search bag")) {
                                userScore.itemAdded();
                                System.out.println("You find a key. You can get out of library now.");
                                userInventory.addItem("Key");
                            }
                        }
                        userMap.placePlayer(playerPosition, 'L');
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }
                
                    if (newPosition.equals(science.getPosition())) {
                        playerInsideRoom = true;
                        userScore.visitRoom();
                        System.out.println("You're in the science laboratory. " + science.getDescription());
                        System.out.println("You can have a look at the cabinet.");
                        command = playerInput.nextLine().trim().toLowerCase();
                        if (command.equals("look cabinet")) {
                            System.out.println("You get yourself a lighter in this dark place. You may exit the room.");
                            userScore.itemAdded();
                            userInventory.addItem("Lighter");
                        }
                        userMap.placePlayer(playerPosition, 'S');
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }
                
                    if (newPosition.equals(teachers.getPosition())) {
                        playerInsideRoom = true;
                        userScore.visitRoom();
                        System.out.println("You're in the teachers' room. " + teachers.getDescription());
                        System.out.println("Nothing to look at here. Boring");
                        userMap.placePlayer(playerPosition, 'T');
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }
                
                    if (newPosition.equals(cafeteria.getPosition())) {
                        playerInsideRoom = true;
                        userScore.visitRoom();
                        System.out.println("You're in the cafeteria. " + cafeteria.getDescription());
                        System.out.println("Nothing to look at...");
                        userMap.placePlayer(playerPosition, 'F');
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }
                
                    if (newPosition.equals(office.getPosition())) {
                        playerInsideRoom = true;
                        userScore.visitRoom();
                        System.out.println("You're in the principal's office. " + office.getDescription());
                        System.out.println("You find your expensive fountain pen that was confiscated. What is it doing in this place??");
                        userScore.itemAdded();
                        userInventory.addItem("Fountain pen");
                        userMap.placePlayer(playerPosition, 'O');
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }
                
                    if (newPosition.equals(music.getPosition())) {
                        playerInsideRoom = true;
                        userScore.visitRoom();
                        System.out.println("You're in the music. " + music.getDescription());
                        System.out.println("Other than that, not much to do.");
                        userMap.placePlayer(playerPosition, 'M');
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }
                
                    if (newPosition.equals(computer.getPosition())) {
                        playerInsideRoom = true;
                        userScore.visitRoom();
                        System.out.println("You're in the computer laboratory 9. " + computer.getDescription());
                        System.out.println("Small note is left near one of the monitors. It reads 'If there are three apples and you take two away, how many apples do you have?");
                        System.out.println("What would you use from your inventory to answer this question on paper");
                        command = playerInput.nextLine().trim().toLowerCase();
                        if (command.equals("use fountain pen")) {
                            System.out.println("You get the pen outside your inventory. Now attempt to answer the question");
                            userInventory.removeItem("Fountain pen");
                        }
                        command = playerInput.nextLine().trim().toLowerCase();
                        if (command.equals("three") || command.equals("3")) {
                            userScore.solvePuzzle();
                            System.out.println("You solved it!");
                            System.out.println("You notice a locker near the doors of the lab. You get a feeling what you're looking for might be there.");
                            System.out.println("You approach the locker.. you notice it's your friend's locker.");
                            System.out.println("Use an item from your inventory to open the locker.");
                            command = playerInput.nextLine().trim().toLowerCase();
                            if (command.equals("use key")) {
                                System.out.println("You use the key to open the locker, and find your missing homework. But what on earth is it doing here?");
                                System.out.println("You realize your 'friend' was going to submit your homework as his...");
                                System.out.println("But CONGRATULATIONS you found your homework! And found out who not to trust anymore..!");
                                System.out.println("Thanks for playing!");
                                gameOn = false;
                                break;
                            }
                        }
                        userMap.placePlayer(playerPosition, '9');
                        playerPosition = newPosition;
                        userMap.placePlayer(playerPosition, playerSymbol);
                    }
                
                    // if the player isn’t in any room, show where the player is heading
                    if (!playerInsideRoom) {
                        System.out.println(playerHeadingTowards(newPosition));
                    }
                    
                    // Update player's position and place the symbol on map accordingly.
                    playerPosition = newPosition;
                    userMap.placePlayer(playerPosition, playerSymbol);
            }
        }
    }
}