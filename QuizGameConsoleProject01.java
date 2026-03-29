package QuizGameConsoleProject01;

	import java.util.*;
	public class QuizGameConsoleProject01 {
	

	    // ANSI Colors
	    static final String RESET = "\u001B[0m";
	    static final String GREEN = "\u001B[32m";
	    static final String RED = "\u001B[31m";
	    static final String YELLOW = "\u001B[33m";
	    static final String BLUE = "\u001B[34m";
	    static final String CYAN = "\u001B[36m";

	    static Scanner sc = new Scanner(System.in);

	    // Arrays for storing data
	    static String[] questions = {
	            "Java is developed by?",
	            "Which keyword is used for inheritance?",
	            "Which is not a primitive type?",
	            "JVM stands for?",
	            "Which method is entry point?",
	            "Which collection is ordered?",
	            "Which package for GUI?",
	            "Which keyword for exception?",
	            "Which loop executes at least once?",
	            "Which is not OOP concept?"
	    };

	    static String[][] options = {
	            {"James Gosling", "Dennis Ritchie", "Bjarne Stroustrup", "Guido"},
	            {"extends", "implement", "inherits", "super"},
	            {"int", "float", "String", "double"},
	            {"Java Virtual Machine", "Java Variable Machine", "Just VM", "None"},
	            {"start()", "run()", "main()", "init()"},
	            {"Set", "List", "Map", "Queue"},
	            {"java.io", "java.sql", "javax.swing", "java.net"},
	            {"try", "catch", "throw", "all"},
	            {"for", "while", "do-while", "none"},
	            {"Encapsulation", "Polymorphism", "Compilation", "Inheritance"}
	    };

	    static char[] answers = {'A','A','C','A','C','B','C','D','C','C'};

	    static int[] rewards = {100,200,300,400,500,1000,2000,5000,10000,25000};

	    static boolean lifeline5050 = true;
	    static boolean audiencePoll = true;
	    static boolean skip = true;

	    static int totalReward = 0;

	    public static void main(String[] args) {

	        System.out.println(BLUE + "===== JAVA QUIZ GAME =====" + RESET);

	        // LOOP for questions
	        for(int i=0; i<questions.length; i++) {

	            displayQuestion(i);

	            char choice = sc.next().toUpperCase().charAt(0);

	            // SWITCH CASE for user input
	            switch(choice) {
	                case 'A': case 'B': case 'C': case 'D':
	                    if(checkAnswer(choice, i)) {
	                        System.out.println(GREEN + "Correct Answer!" + RESET);
	                        updateReward(i);
	                    } else {
	                        System.out.println(RED + "Wrong Answer!" + RESET);
	                        endGame(i);
	                        return;
	                    }
	                    break;

	                case 'E':
	                    useLifeline(i);
	                    i--; // repeat same question
	                    break;

	                case 'F':
	                    endGame(i);
	                    return;

	                default:
	                    System.out.println(RED + "Invalid Input!" + RESET);
	                    i--; // repeat question
	            }
	        }

	        endGame(10);
	    }

	    // Display Question
	    static void displayQuestion(int i) {
	        System.out.println(BLUE + "\nQuestion " + (i+1) + RESET);
	        System.out.println("Reward: " + rewards[i]);

	        System.out.println(questions[i]);

	        // Loop for options
	        for(int j=0; j<4; j++) {
	            System.out.println(YELLOW + (char)('A'+j) + ") " + options[i][j] + RESET);
	        }

	        System.out.println(CYAN + "E) Lifeline  F) Quit" + RESET);
	    }

	    // Check Answer
	    static boolean checkAnswer(char choice, int i) {
	        return choice == answers[i];
	    }

	    // Update reward
	    static void updateReward(int i) {
	        totalReward = rewards[i];
	    }

	    // Lifeline
	    static void useLifeline(int i) {

	        if(i >= 8) {
	            System.out.println(RED + "Lifelines disabled after Q8" + RESET);
	            return;
	        }

	        System.out.println("1) 50:50  2) Audience Poll  3) Skip");
	        int ch = sc.nextInt();

	        switch(ch) {
	            case 1:
	                if(lifeline5050) {
	                    System.out.println("Correct Answer is: " + answers[i]);
	                    lifeline5050 = false;
	                } else System.out.println("Already used!");
	                break;

	            case 2:
	                if(audiencePoll) {
	                    System.out.println("Audience Poll: A-40% B-20% C-30% D-10%");
	                    audiencePoll = false;
	                } else System.out.println("Already used!");
	                break;

	            case 3:
	                if(skip) {
	                    System.out.println("Question Skipped!");
	                    skip = false;
	                    updateReward(i);
	                } else System.out.println("Already used!");
	                break;
	        }
	    }

	    // End Game
	    static void endGame(int i) {

	        if(i < 5) totalReward = 0;
	        else if(i < 8) totalReward = 500;
	        else totalReward = 5000;

	        System.out.println(BLUE + "\nGame Over!" + RESET);
	        System.out.println("Final Reward: " + totalReward);
	    }
	}

