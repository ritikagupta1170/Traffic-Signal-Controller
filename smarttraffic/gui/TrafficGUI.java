package smarttraffic.gui;

import controller.TrafficController;
import model.TrafficSignal;
import model.SignalLight;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TrafficGUI extends JFrame {

    private JPanel signalsPanel;
    private JPanel[] signalPanels;
    private JLabel[] directionLabels;
    private JPanel[] lightPanels;
    private JButton startBtn;
    private JButton stopBtn;
    private JLabel statusLabel;
    private TrafficController controller;
    private Timer updateTimer;
    private boolean running = false;

    public TrafficGUI() {
        setTitle("Smart Traffic Control System - Professional Edition");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(45, 45, 45));

        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("Smart Traffic Control System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Signals Panel
        signalsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        signalsPanel.setBackground(new Color(45, 45, 45));
        signalsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        signalPanels = new JPanel[4];
        directionLabels = new JLabel[4];
        lightPanels = new JPanel[4];

        String[] directions = {"North", "South", "East", "West"};
        Color[] dirColors = {new Color(255, 100, 100), new Color(100, 255, 100), new Color(100, 100, 255), new Color(255, 255, 100)};

        for (int i = 0; i < 4; i++) {
            signalPanels[i] = new JPanel(new BorderLayout());
            signalPanels[i].setBackground(dirColors[i]);
            signalPanels[i].setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));

            directionLabels[i] = new JLabel(directions[i], SwingConstants.CENTER);
            directionLabels[i].setFont(new Font("Segoe UI", Font.BOLD, 18));
            directionLabels[i].setForeground(Color.WHITE);

            lightPanels[i] = new JPanel();
            lightPanels[i].setPreferredSize(new Dimension(80, 80));
            lightPanels[i].setBackground(Color.GRAY);
            lightPanels[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

            signalPanels[i].add(directionLabels[i], BorderLayout.NORTH);
            signalPanels[i].add(lightPanels[i], BorderLayout.CENTER);

            signalsPanel.add(signalPanels[i]);
        }

        add(signalsPanel, BorderLayout.CENTER);

        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.setBackground(new Color(60, 60, 60));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        startBtn = new JButton("Start System");
        startBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        startBtn.setBackground(new Color(34, 139, 34));
        startBtn.setForeground(Color.WHITE);
        startBtn.setFocusPainted(false);
        startBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                startTraffic();
            }
        });

        stopBtn = new JButton("Stop System");
        stopBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        stopBtn.setBackground(new Color(220, 20, 60));
        stopBtn.setForeground(Color.WHITE);
        stopBtn.setFocusPainted(false);
        stopBtn.setEnabled(false);
        stopBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                stopTraffic();
            }
        });

        controlPanel.add(startBtn);
        controlPanel.add(stopBtn);

        // Status Panel
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(new Color(60, 60, 60));
        statusPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        statusLabel = new JLabel("System Status: Ready", SwingConstants.LEFT);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(Color.WHITE);
        statusPanel.add(statusLabel, BorderLayout.WEST);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(controlPanel, BorderLayout.CENTER);
        bottomPanel.add(statusPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null); // Center the window
        setVisible(true);
    }

    private void startTraffic() {
        if (!running) {
            running = true;
            startBtn.setEnabled(false);
            stopBtn.setEnabled(true);
            statusLabel.setText("System Status: Running");

            controller = new TrafficController();

            updateTimer = new Timer(4000, new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    updateSignals();
                }
            });
            updateTimer.start();
        }
    }

    private void stopTraffic() {
        if (running) {
            running = false;
            startBtn.setEnabled(true);
            stopBtn.setEnabled(false);
            statusLabel.setText("System Status: Stopped");

            if (updateTimer != null) {
                updateTimer.stop();
            }
        }
    }

    private void updateSignals() {
        if (controller != null && running) {
            controller.updateSignals();
            TrafficSignal[] signals = controller.getSignals();

            for (int i = 0; i < signals.length; i++) {
                Color color = getColorForLight(signals[i].getLight());
                lightPanels[i].setBackground(color);
            }

            repaint();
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrafficGUI());
    }
}
