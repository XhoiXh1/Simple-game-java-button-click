import javax.swing.*;
import java.awt.*;
import javax.swing.Timer;


public class Main{
    public static Timer gameTimer;
    private static int time = 20;
    static int score = 0;
    public static void main(String[] args){
        JButton button = new JButton("Click here!!!!");
        JFrame frame = new JFrame();
        JLabel label = new JLabel("Button press game");
        JLabel labelScore = new JLabel();
        JPanel panel = new JPanel();
        panel.setLayout(null);
        JLabel timeLabel = new JLabel();
        label.setBounds(10, 10, 200, 30);
        labelScore.setBounds(10, 40, 100, 30);
        timeLabel.setBounds(10, 70, 200, 30);
        button.setBounds(200, 200, 120, 50);
        labelScore.setText("Score: " + score);

        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        panel.setSize(500, 500);
        button.setSize(20, 20);
        gameTimer = new Timer(1000 ,e -> {
            time--;
            timeLabel.setText("Time left: " + time);
            if(time <= 0){
                gameTimer.stop();
                button.setEnabled(false);
                JOptionPane.showMessageDialog(frame, "Time’s up! Final score: " + score);
            }
        });
        button.addActionListener(e -> {
            score++;

            int x = (int) (Math.random() * 500);
            int y = (int) (Math.random() * 500);

            button.setLocation(x, y);

        });
        panel.add(label);
        panel.add(timeLabel);
        panel.add(button);
        frame.add(panel);
        gameTimer.start();

        frame.setVisible(true);
    }
}