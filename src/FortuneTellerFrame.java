import javax.swing.*;
import java.util.ArrayList;
import java.awt.*;
import java.util.Random;
//DarnellBaldwin
public class FortuneTellerFrame extends JFrame {
    public FortuneTellerFrame() {
        ImageIcon fortuneTellerIcon = new ImageIcon("src/Fortune.jpg");
        JLabel fortuneTellerLabel = new JLabel("Fortune Teller", fortuneTellerIcon, JLabel.CENTER);
        ArrayList<String> fortunes = new ArrayList<>();
        JPanel fortuneBottomPanel = new JPanel();
        JButton readFortuneButton = new JButton("Read My Fortune");
        JButton quitButton = new JButton("Quit");
        JTextArea fortuneTellerTextArea = new JTextArea();
        Random randomFortune = new Random();

        fortuneTellerTextArea.setEditable(false);
        fortuneTellerTextArea.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        fortuneTellerTextArea.setLineWrap(true);
        fortuneTellerTextArea.setWrapStyleWord(true);

        add(new JScrollPane(fortuneTellerTextArea),
                BorderLayout.CENTER);

        fortunes.add("Your dishes will be washed");
        fortunes.add("You will find a dollar outside after it rains");
        fortunes.add("You will recieve an A on this assignment");
        fortunes.add("It will be sunny outside tommorow");
        fortunes.add("You will win a million dollars");
        fortunes.add("Your cat will fly away tommorow");
        fortunes.add("An elephant will appear in your kitchen");
        fortunes.add("You will order pizza and get a balloon instead");
        fortunes.add("A dog will follow you and then give you a present");
        fortunes.add("You will find a smore laying on your car");
        fortunes.add("A fly will give you a brick of gold");
        fortunes.add("A turtle will swim to and give you a million dollars");

        add(fortuneTellerLabel, BorderLayout.NORTH);
        fortuneTellerLabel.setHorizontalTextPosition(JLabel.CENTER);
        fortuneTellerLabel.setFont(new Font("Times New Roman", Font.PLAIN, 36));
        fortuneTellerLabel.setVerticalTextPosition(JLabel.TOP);

        add(fortuneBottomPanel, BorderLayout.SOUTH);
        fortuneBottomPanel.add(readFortuneButton);
        fortuneBottomPanel.add(quitButton);

            Dimension dimensionFrame = Toolkit.getDefaultToolkit().getScreenSize();
            int width = (int)(dimensionFrame.width * .75);
            int height = (int)(dimensionFrame.height * .75);
                setLocationRelativeTo(null);
                setVisible(true);
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                setSize(width, height);


            final int[] lastFortune = {-1};
                readFortuneButton.addActionListener(e -> {
                    int futureFortune = randomFortune.nextInt(fortunes.size());
                    while (futureFortune == lastFortune[0]) {
                    futureFortune = randomFortune.nextInt(fortunes.size());
            }
            fortuneTellerTextArea.append(fortunes.get(futureFortune) + "\n");
            lastFortune[0] = futureFortune;
        });
            quitButton.addActionListener(e -> System.exit(0));
    }
}








