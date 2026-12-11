package gui;

import base.enums.TallasCamiseta;
import base.enums.TallasPantalon;
import base.enums.TipoPantalon;
import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.ObjectOutputStream;

public class Vista {
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private final static String TITULO_FRAME = "Outlet Ropa";

    // Camisetas
    JPanel JPanelCamiseta;

    JTextField txtNombreCamiseta;
    JComboBox comboTallaCamiseta;
    JTextField txtDescuentoCamiseta;
    DatePicker fechaEntrada;
    JButton btnCamisetasAnadir;
    JButton btnCamisetasModificar;
    JButton btnCamisetasEliminar;
    JTable camisetasTabla;

    // Pantalones
    JPanel JPanelPantalon;

    JTextField txtNombrePantalon;
    JComboBox comboTallaPantalon;
    JTextField txtDescuentoPantalon;
    JComboBox comboTipoPantalon;
    JButton btnPantalonesAnadir;
    JButton btnPantalonesModificar;
    JButton btnPantalonesEliminar;
    JTable pantalonesTabla;

    // Zapatos
    JPanel JPanelZapato;

    JTextField txtNombreZapato;
    JTextField txtTallaZapato;
    JTextField txtDescuentoZapato;
    JButton btnZapatosAnadir;
    JButton btnZapatosModificar;
    JButton btnZapatosEliminar;
    JTable zapatosTabla;

    // Creados por mi
    JFrame frame;
    JMenuItem itemConectar;
    JMenuItem itemSalir;

    DefaultTableModel dtmCamisetas;
    DefaultTableModel dtmPantalones;
    DefaultTableModel dtmZapatos;

    JDialog adminPasswordDialog;
    JButton btnValidate;
    JPasswordField adminPassword;

    public Vista() {
        super(TITULO_FRAME);
        initFrame();
    }

    public void initFrame() {
        frame.setContentPane(panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setMenu();
        setAdminDialogs();
        setEnumComboBox();
        setTableModels();

        frame.pack();
        frame.setSize(new Dimension(frame.getWidth() + 100, frame.getHeight() + 50));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void setMenu() {
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Archivo");

        itemConectar = new JMenuItem("Conectar");
        itemConectar.setActionCommand("Conectar");
        itemSalir = new JMenuItem("Salir");
        itemSalir.setActionCommand("Salir");

        menu.add(itemConectar);
        menu.add(itemSalir);
        barra.add(menu);
        frame.setJMenuBar(barra);
    }

    private void setAdminDialogs() {
        btnValidate = new JButton("Validar");
        btnValidate.setActionCommand("abrirOpciones");

        adminPassword = new JPasswordField();
        adminPassword.setPreferredSize(new Dimension(100,26));

        Object[] options = new Object[] {adminPassword, btnValidate};
        JOptionPane jop = new JOptionPane("Introduce la contraseña",
                JOptionPane.WARNING_MESSAGE, JOptionPane.YES_NO_OPTION, null, options);

        adminPasswordDialog = new JDialog(this, "Opciones", true);
        adminPasswordDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        adminPasswordDialog.setContentPane(jop);
        adminPasswordDialog.pack();
        adminPasswordDialog.setLocationRelativeTo(this);
    }

    private void setEnumComboBox() {
        for (TallasCamiseta constant: TallasCamiseta.values()) {
            comboTallaCamiseta.addItem(constant.getValor());
        }
        comboTallaCamiseta.setSelectedIndex(-1);
        for (TallasPantalon constant: TallasPantalon.values()) {
            comboTallaPantalon.addItem(constant.getValor());
        }
        comboTallaPantalon.setSelectedIndex(-1);
        for (TipoPantalon constant: TipoPantalon.values()) {
            comboTipoPantalon.addItem(constant.getValor());
        }
        comboTipoPantalon.setSelectedIndex(-1);
    }

    private void setTableModels() {
        dtmCamisetas = new DefaultTableModel();
        camisetasTabla.setModel(dtmCamisetas);

        dtmPantalones = new DefaultTableModel();
        pantalonesTabla.setModel(dtmPantalones);

        dtmZapatos = new DefaultTableModel();
        zapatosTabla.setModel(dtmZapatos);
    }
}