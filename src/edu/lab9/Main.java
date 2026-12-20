package edu.lab9;

import javax.swing.*;

public class Main {

    static void main(String[] args) {
        SwingUtilities.invokeLater(
                ()->new MainForm("Kształtowniki").setVisible(true)
        );
    }
}
