package com.library.gui;

import javax.swing.*;
import java.awt.*;

public class BookPanel extends JPanel {
    public BookPanel() {
        setLayout(new BorderLayout());
        add(new JLabel("Book Management", SwingConstants.CENTER), BorderLayout.NORTH);
    }
}
