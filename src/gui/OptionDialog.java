package gui;

import javax.swing.*;
import java.awt.*;

public class OptionDialog {

    private JPanel panel1;
    private JTextPane txtIP;
    private JTextPane txtAdmin;
    private JTextPane txtPass;
    private JButton btnGuardar;

    public OptionDialog(Frame owner) {
        super(owner, "Opciones", true);
        this.owner = owner;
        initDialog();
    }

    private void initDialog() {
        this.setContentPanel(panel1);
        this.panel1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.pack();
        this.setSize(this.getWidth() + 200, this.getHeight());
        this.setLocationRelativeTo(owner);
    }
}
