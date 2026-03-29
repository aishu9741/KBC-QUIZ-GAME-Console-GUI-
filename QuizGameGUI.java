package corejava;

	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;

	public class QuizGameGUI extends JFrame implements ActionListener {

	    JLabel questionLabel, scoreLabel, qnoLabel;
	    JButton[] optionButtons = new JButton[4];
	    JButton lifelineBtn, quitBtn;

	    int qIndex = 0;
	    int totalReward = 0;

	    String[] questions = {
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

	    String[][] options = {
	            {"James Gosling", "Dennis Ritchie", "Bjarne", "Guido"},
	            {"extends", "implement", "inherits", "super"},
	            {"int", "float", "String", "double"},
	            {"Java Virtual Machine", "Wrong", "Wrong", "Wrong"},
	            {"start()", "run()", "main()", "init()"},
	            {"Set", "List", "Map", "Queue"},
	            {"java.io", "java.sql", "javax.swing", "java.net"},
	            {"try", "catch", "throw", "all"},
	            {"for", "while", "do-while", "none"},
	            {"Encapsulation", "Polymorphism", "Compilation", "Inheritance"}
	    };

	    char[] answers = {'A','A','C','A','C','B','C','D','C','C'};
	    int[] rewards = {100,200,300,400,500,1000,2000,5000,10000,25000};

	    boolean lifelineUsed = false;

	    QuizGameGUI() {
	        setTitle("Quiz Game");
	        setSize(500,400);
	        setLayout(new FlowLayout());

	        qnoLabel = new JLabel();
	        questionLabel = new JLabel();
	        scoreLabel = new JLabel();

	        add(qnoLabel);
	        add(questionLabel);
	        add(scoreLabel);

	        // Buttons
	        for(int i=0;i<4;i++){
	            optionButtons[i] = new JButton();
	            optionButtons[i].addActionListener(this);
	            add(optionButtons[i]);
	        }

	        lifelineBtn = new JButton("Lifeline");
	        quitBtn = new JButton("Quit");

	        lifelineBtn.addActionListener(this);
	        quitBtn.addActionListener(this);

	        add(lifelineBtn);
	        add(quitBtn);

	        displayQuestion();

	        setVisible(true);
	    }

	    // Display Question
	    void displayQuestion() {
	        qnoLabel.setText("Question " + (qIndex+1));
	        questionLabel.setText(questions[qIndex]);
	        scoreLabel.setText("Reward: " + rewards[qIndex]);

	        for(int i=0;i<4;i++) {
	            optionButtons[i].setText((char)('A'+i) + ") " + options[qIndex][i]);
	        }
	    }

	    // Check Answer
	    void checkAnswer(char ch) {
	        if(ch == answers[qIndex]) {
	            totalReward = rewards[qIndex];
	            qIndex++;
	            if(qIndex < questions.length) displayQuestion();
	            else endGame();
	        } else {
	            endGame();
	        }
	    }

	    // Lifeline
	    void useLifeline() {
	        if(!lifelineUsed) {
	            JOptionPane.showMessageDialog(this,
	                    "Correct Answer is: " + answers[qIndex]);
	            lifelineUsed = true;
	        } else {
	            JOptionPane.showMessageDialog(this,"Already used!");
	        }
	    }

	    // End Game
	    void endGame() {
	        JOptionPane.showMessageDialog(this,
	                "Game Over!\nFinal Reward: " + totalReward);
	        System.exit(0);
	    }

	    // Action Listener with SWITCH
	    public void actionPerformed(ActionEvent e) {

	        String cmd = e.getActionCommand().charAt(0) + "";

	        switch(cmd) {
	            case "A": checkAnswer('A'); break;
	            case "B": checkAnswer('B'); break;
	            case "C": checkAnswer('C'); break;
	            case "D": checkAnswer('D'); break;
	            default:
	                if(e.getSource() == lifelineBtn) useLifeline();
	                else if(e.getSource() == quitBtn) endGame();
	        }
	    }

	    public static void main(String[] args) {
	        new QuizGameGUI();
	    }
	}

