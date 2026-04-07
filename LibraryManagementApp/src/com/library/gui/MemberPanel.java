package com.library.gui;

import javax.swing.*;
import java.awt.*;

public class MemberPanel extends JPanel {
    public MemberPanel() {
        setLayout(new BorderLayout());
        add(new JLabel("Member Management", SwingConstants.CENTER), BorderLayout.NORTH);
    }
}
