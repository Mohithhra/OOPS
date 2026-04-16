
import javax.swing.*;
import java.awt.*;

public class SimpleQuiz {

    static int index = 0;
    static int score = 0;

    static String[] questions = {
            "Java is a ?",
            "2 + 2 = ?",
            "Sun rises in ?"
    };

    static String[][] options = {
            {"Language", "Animal", "Car", "Phone"},
            {"3", "4", "5", "6"},
            {"West", "East", "North", "South"}
    };

    static int[] answers = {0, 1, 1};

    public static void main(String[] args) {

        JFrame frame = new JFrame("Quiz App");
        frame.setSize(350, 200);
        frame.setLayout(new GridLayout(6,1));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel question = new JLabel();
        JRadioButton[] opt = new JRadioButton[4];
        ButtonGroup group = new ButtonGroup();
        JButton next = new JButton("Next");

        frame.add(question);

        for(int i=0;i<4;i++){
            opt[i] = new JRadioButton();
            group.add(opt[i]);
            frame.add(opt[i]);
        }

        frame.add(next);

        // Load question
        Runnable load = () -> {
            question.setText(questions[index]);
            for(int i=0;i<4;i++){
                opt[i].setText(options[index][i]);
            }
            group.clearSelection();
        };

        load.run();

        // Simple thread (background)
        new Thread(() -> {
            while(true){
                try {
                    Thread.sleep(2000);
                    System.out.println("Running...");
                } catch(Exception e){}
            }
        }).start();

        // Button click
        next.addActionListener(e -> {
            for(int i=0;i<4;i++){
                if(opt[i].isSelected() && i == answers[index]){
                    score++;
                }
            }
            index++;

            if(index < questions.length){
                load.run();
            } else {
                JOptionPane.showMessageDialog(frame, "Score: " + score);
            }
        });

        frame.setVisible(true);
    }
}
