package smarttraffic;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import smarttraffic.model.SignalLight;

public class TrafficGUI extends JFrame {
    private JPanel[] signalPanels;
    private JLabel[] directionLabels;
    private JPanel[] lightPanels;
    private JTextField[] densityFields;
    private JTextArea logArea;
    private JButton startButton;
    private JButton stopButton;
    private JButton clearLogButton;
    private boolean running = true;
    public smarttraffic.controller.TrafficController controller;

    public TrafficGUI() {
        setTitle("Smart Traffic Control System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Main signals panel
        JPanel signalsPanel = new JPanel(new GridLayout(2, 2));
        signalPanels = new JPanel[4];
        directionLabels = new JLabel[4];
        lightPanels = new JPanel[4];
        densityFields = new JTextField[4];

        String[] directions = {"North", "South", "East", "West"};

        for (int i = 0; i < 4; i++) {
            signalPanels[i] = new JPanel();
            signalPanels[i].setLayout(new BorderLayout());
            signalPanels[i].setBorder(BorderFactory.createTitledBorder(directions[i]));

            directionLabels[i] = new JLabel(directions[i], SwingConstants.CENTER);
            lightPanels[i] = new JPanel();
            lightPanels[i].setPreferredSize(new Dimension(50, 50));
            lightPanels[i].setBackground(Color.RED); // Default to RED

            densityFields[i] = new JTextField("0", 5);
            densityFields[i].setHorizontalAlignment(JTextField.CENTER);

            signalPanels[i].add(directionLabels[i], BorderLayout.NORTH);
            signalPanels[i].add(lightPanels[i], BorderLayout.CENTER);
            signalPanels[i].add(densityFields[i], BorderLayout.SOUTH);

            signalsPanel.add(signalPanels[i]);
        }

        // Log panel
        JPanel logPanel = new JPanel(new BorderLayout());
        logPanel.setBorder(BorderFactory.createTitledBorder("System Log"));
        logArea = new JTextArea(10, 50);
        logArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(logArea);
        logPanel.add(scrollPane, BorderLayout.CENTER);

        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout());
        startButton = new JButton("Start");
        stopButton = new JButton("Stop");
        clearLogButton = new JButton("Clear Log");

        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                running = true;
                appendLog("System started");
            }
        });

        stopButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                running = false;
                appendLog("System stopped");
            }
        });

        clearLogButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logArea.setText("");
            }
        });

        JButton updateDensityButton = new JButton("Update Densities");

        updateDensityButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateDensitiesDialog();
            }
        });

        controlPanel.add(startButton);
        controlPanel.add(stopButton);
        controlPanel.add(updateDensityButton);
        controlPanel.add(clearLogButton);

        logPanel.add(controlPanel, BorderLayout.SOUTH);

        // Add to main frame
        add(signalsPanel, BorderLayout.CENTER);
        add(logPanel, BorderLayout.EAST);

        pack();
        setVisible(true);
    }

    public void updateSignal(String direction, SignalLight light) {
        SwingUtilities.invokeLater(() -> {
            int index = getDirectionIndex(direction);
            if (index != -1) {
                Color color = getColorForLight(light);
                lightPanels[index].setBackground(color);
                repaint();
            }
        });
    }

    public void updateDensity(String direction, int density) {
        SwingUtilities.invokeLater(() -> {
            int index = getDirectionIndex(direction);
            if (index != -1) {
                densityFields[index].setText(String.valueOf(density));
            }
        });
    }

    public int getDensity(String direction) {
        int index = getDirectionIndex(direction);
        if (index != -1) {
            try {
                return Integer.parseInt(densityFields[index].getText());
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        return 0;
    }

    public void appendLog(String message) {
        SwingUtilities.invokeLater(() -> {
            logArea.append(message + "\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }

    public boolean isRunning() {
        return running;
    }

    private int getDirectionIndex(String direction) {
        switch (direction) {
            case "North": return 0;
            case "South": return 1;
            case "East": return 2;
            case "West": return 3;
            default: return -1;
        }
    }

    private Color getColorForLight(SignalLight light) {
        switch (light) {
            case RED: return Color.RED;
            case YELLOW: return Color.YELLOW;
            case GREEN: return Color.GREEN;
            default: return Color.GRAY;
        }
    }

    private void updateDensitiesDialog() {
        JPanel panel = new JPanel(new GridLayout(4, 2));
        JTextField[] inputFields = new JTextField[4];
        String[] directions = {"North", "South", "East", "West"};

        for (int i = 0; i < 4; i++) {
            panel.add(new JLabel(directions[i] + " Density:"));
            inputFields[i] = new JTextField(densityFields[i].getText(), 5);
            panel.add(inputFields[i]);
        }

        int result = JOptionPane.showConfirmDialog(this, panel, "Enter Densities", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            for (int i = 0; i < 4; i++) {
                try {
                    int density = Integer.parseInt(inputFields[i].getText());
                    densityFields[i].setText(String.valueOf(density));
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid number for " + directions[i], "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            appendLog("Densities updated");
            if (controller != null) {
                controller.updateSignals();
            }
        }
    }
}
