
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class Main implements Serializable { // serialised
    static void readTopTenFromFile(HashMap<String, Integer> scoreMap) {
        try {
            FileInputStream fileIn = new FileInputStream("scoreMap.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            HashMap<String, Integer> tempMap = (HashMap<String, Integer>) in.readObject();
            scoreMap.clear();
            scoreMap.putAll(tempMap);
            in.close();
            fileIn.close();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private static void showLeadersDialog(JFrame parent, HashMap<String, Integer> scoreMap) {
        String[] columnNames = {"Rank", "Player", "Score"}; // form header of table
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        scoreMap.entrySet().stream() // this line get all notes from map
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(10)
                .forEach(entry -> tableModel.addRow(new Object[]{tableModel.getRowCount() + 1, entry.getKey(), entry.getValue()}));

        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(300, 200));

        JDialog dialog = new JDialog(parent, "Top 10 Leaders", true);
        dialog.getContentPane().add(scrollPane);
        dialog.pack();
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        HashMap<String, Integer> scoreMap = new HashMap<>();
        readTopTenFromFile(scoreMap);

        JFrame frame = new JFrame("Pacman"); // create main Frame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(620, 750);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout());

        // Create a panel to hold the game area and the level information
        JPanel gamePanel = new JPanel();
        gamePanel.setLayout(new BorderLayout());

        // Create the game text model and add it to the center of the game panel
        AtomicInteger iGameLevel = new AtomicInteger(0); // Default level to 0

        // Create and setup the start dialog
        JDialog dlgStart = new JDialog(frame, "Start Game", true);
        dlgStart.setLayout(new GridLayout(4, 1));

        JButton leaders = new JButton("Top 10 Leaders");
        dlgStart.add(leaders);

        leaders.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showLeadersDialog(frame, scoreMap);
            }
        });

        JButton bTestLevel = new JButton("Choose the level and start the game");
        dlgStart.add(bTestLevel);

        bTestLevel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { // chose level /////////////////////////////////
                JDialog dlgSelectLevel = new JDialog(dlgStart, "Select Level", true);
                dlgSelectLevel.setLayout(new GridLayout(1, 2));
                JButton bLev1 = new JButton("Level 1");
                dlgSelectLevel.add(bLev1);
                bLev1.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {

                    }
                });

                JButton bLev2 = new JButton("Level 2");
                dlgSelectLevel.add(bLev2);
                bLev2.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {

                    }
                });



                dlgSelectLevel.setLocationRelativeTo(dlgStart);
                dlgSelectLevel.setSize(200, 100);
                dlgSelectLevel.setVisible(true);
            }
        });

        dlgStart.setLocationRelativeTo(frame);
        dlgStart.setSize(300, 300);
        dlgStart.setVisible(true);

        if ((short) iGameLevel.get() == 0) { // check level by default
            frame.dispose(); // clean frame from memory
            return;//exit because no level is selected
        }

        // Create a JLabel to display the game level
        JLabel levelLabel = new JLabel("Level: " + iGameLevel.get(), SwingConstants.CENTER);
        Model model = new Model((short) iGameLevel.get());
        gamePanel.add(model, BorderLayout.CENTER);
        frame.add(gamePanel, BorderLayout.CENTER);
        gamePanel.add(levelLabel, BorderLayout.SOUTH);
        levelLabel.setText("Level: " + iGameLevel.get());  // show number of level

        frame.setVisible(true);
        frame.setTitle("Pacman");
        frame.setLocationRelativeTo(null);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int response = JOptionPane.showConfirmDialog(frame, "Are you sure you want to finish the game?", "Confirm Exit", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                if (response == JOptionPane.YES_OPTION) {
                    String strMess = "You have accumulated the next score: " + model.score + ". Would you like to store the result?";
                    int intRes = JOptionPane.showConfirmDialog(frame, strMess, "Storing players with top results", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                    if (intRes == JOptionPane.YES_OPTION) {
                        JTextField nameField = new JTextField(20);
                        JTextField scoreField = new JTextField(String.valueOf(model.score), 20);
                        scoreField.setEditable(false);

                        JLabel nameLabel = new JLabel("Name:");
                        JLabel scoreLabel = new JLabel("Score:");

                        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
                        inputPanel.add(nameLabel);
                        inputPanel.add(nameField);
                        inputPanel.add(scoreLabel);
                        inputPanel.add(scoreField);

                        int result = JOptionPane.showConfirmDialog(frame, inputPanel, "Enter your name", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                        if (result == JOptionPane.OK_OPTION) {
                            String playerName = nameField.getText();
                            if (playerName != null && !playerName.isEmpty()) {
                                scoreMap.put(playerName, model.score);
                                System.out.println("Player Name: " + playerName); // debag
                                System.out.println("Player Score: " + model.score); // debag

                                // Serialize the scoreMap
                                try {
                                    FileOutputStream fileOut = new FileOutputStream("scoreMap.ser");
                                    ObjectOutputStream out = new ObjectOutputStream(fileOut);
                                    out.writeObject(scoreMap);
                                    out.close();
                                    fileOut.close();
                                    System.out.println("Serialized data is saved in scoreMap.ser"); // debag
                                    System.out.println(scoreMap); // debag
                                } catch (IOException i) {
                                    i.printStackTrace();
                                }
                            }
                        }
                    }
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                } else {
                    frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
                }
            }
        });
    }
}