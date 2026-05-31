package com.yurii.pavlenko.app;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Custom frame architecture isolating mouse boundary entry and exit tracking routines.
 */
public class HoverEffect extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HoverEffect app = new HoverEffect();
            app.setVisible(true);
        });
    }

    /**
     * Constructs the application frame and wires hover feedback pipelines.
     */
    public HoverEffect() {
        super("Mouse Hover Effect Demo");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null);

        // Core target presentation panel initialized with the default exit color
        JPanel targetPanel = new JPanel(new BorderLayout());
        targetPanel.setBackground(Color.WHITE);
        add(targetPanel);

        // Add a clean informative feedback label to guide the user
        JLabel statusLabel = new JLabel("Hover mouse here", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        targetPanel.add(statusLabel, BorderLayout.CENTER);

        // Attach a custom boundary listener selectively overriding state transition events
        targetPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Trigger visual modification when the cursor slips inside component boundaries
                targetPanel.setBackground(Color.YELLOW);
                statusLabel.setText("Mouse Entered!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Restore baseline visual parameters when the cursor exits component boundaries
                targetPanel.setBackground(Color.WHITE);
                statusLabel.setText("Mouse Left!");
            }
        });
    }
}
