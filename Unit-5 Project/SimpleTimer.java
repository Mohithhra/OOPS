import javax.swing.*;
import java.awt.*;

public class SimpleTimer {

    static int seconds = 0;
    static boolean running = false;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Timer");
        frame.setSize(250, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("00:00");
        label.setFont(new Font("Arial", Font.BOLD, 30));

        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");
        JButton reset = new JButton("Reset");

        frame.add(label);
        frame.add(start);
        frame.add(stop);
        frame.add(reset);

        
        Thread t = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(1000);
                    if (running) {
                        seconds++;

                        int min = seconds / 60;
                        int sec = seconds % 60;

                        label.setText(String.format("%02d:%02d", min, sec));
                    }
                } catch (Exception e) {}
            }
        });
        t.start();

        
        start.addActionListener(e -> running = true);
        stop.addActionListener(e -> running = false);
        reset.addActionListener(e -> {
            running = false;
            seconds = 0;
            label.setText("00:00");
        });

        frame.setVisible(true);
    }
}