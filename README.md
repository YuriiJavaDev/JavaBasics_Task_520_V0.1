# Component Event Interaction: Mouse Hover Detection (JavaBasics_Task_520_V0.1)

## 📖 Description
In advanced graphical user experiences, providing instant visual feedback when a cursor intersects component boundaries significantly increases application intuitiveness. This project demonstrates how to implement a clean hover state pipeline utilizing Java Swing's **`MouseAdapter`** abstraction layer. By mapping structural callbacks directly onto a target **`JPanel`**, the application tracks mouse entry and exit transition phases. When the user positions the pointing device inside the geometric bounds of the panel, the **`mouseEntered`** event intercepts the dispatch and shifts the background properties to yellow. Conversely, when the pointer moves outside the component's coordinates, **`mouseExited`** fires to restore a clean, neutral white background.

## 📋 Requirements Compliance
- **Boundary Interaction Capturing**: Monitored geometric entry and exit transitions on a raw `JPanel` surface.
- **Selective Routine Overriding**: Utilized a streamlined `MouseAdapter` to implement only the required hover callbacks.
- **Dynamic Color State Mutations**: Triggered real-time background switches between `Color.YELLOW` and `Color.WHITE`.
- **Clean Event Flow**: Avoided unnecessary state variables by routing layout changes directly inside the listener threads.

## 🚀 Architectural Stack
- Java 17+ (Java AWT Event Delegation Model, Java Swing)

## 🏗️ Implementation Details
- **HoverEffect**: The primary orchestration frame setting up visual frame components and wiring mouse-tracking matrices.

## 📋 Expected result
- Moving the mouse cursor inside the panel area transforms the background color to **yellow**.
- Moving the mouse cursor outside the panel area restores the background color back to **white**.

## 💻 Code Example

Project Structure:

    JavaBasics_Task_520/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── HoverEffect.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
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

public class HoverEffect extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HoverEffect app = new HoverEffect();
            app.setVisible(true);
        });
    }

    public HoverEffect() {
        super("Mouse Hover Effect Demo");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null);

        JPanel targetPanel = new JPanel(new BorderLayout());
        targetPanel.setBackground(Color.WHITE);
        add(targetPanel);

        JLabel statusLabel = new JLabel("Hover mouse here", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        targetPanel.add(statusLabel, BorderLayout.CENTER);

        targetPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                targetPanel.setBackground(Color.YELLOW);
                statusLabel.setText("Mouse Entered!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                targetPanel.setBackground(Color.WHITE);
                statusLabel.setText("Mouse Left!");
            }
        });
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
