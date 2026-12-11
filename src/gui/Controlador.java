package gui;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class Controlador implements ActionListener, ListSelectionListener, WindowListener {
    private Modelo modelo;
    private Vista vista;
    boolean refrescar;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo=modelo;
        this.vista=vista;
        modelo.conectar();
        setOptions();
        addActionListeners(this);
        addWindowSelectionListeners(this);
        refrescarTodo();
        iniciar();
    }

    private void addActionListeners(ActionListener listener) {
        vista.btnCamisetasAnadir.addActionListener(listener);
        vista.btnCamisetasModificar.addActionListener(listener);
        vista.btnCamisetasEliminar.addActionListener(listener);
        vista.btnPantalonesAnadir.addActionListener(listener);
        vista.btnPantalonesEliminar.addActionListener(listener);
        vista.btnPantalonesModificar.addActionListener(listener);
        vista.btnZapatosAnadir.addActionListener(listener);
        vista.btnZapatosEliminar.addActionListener(listener);
        vista.btnZapatosModificar.addActionListener(listener);
        vista.itemConectar.addActionListener(listener);
        vista.itemSalir.addActionListener(listener);
        vista.btnValidate.addActionListener(listener);
        vista.optionDialog.btnGuardarOpciones.add
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public void windowOpened(WindowEvent e) {

    }

    @Override
    public void windowClosing(WindowEvent e) {

    }

    @Override
    public void windowClosed(WindowEvent e) {

    }

    @Override
    public void windowIconified(WindowEvent e) {

    }

    @Override
    public void windowDeiconified(WindowEvent e) {

    }

    @Override
    public void windowActivated(WindowEvent e) {

    }

    @Override
    public void windowDeactivated(WindowEvent e) {

    }

    @Override
    public void valueChanged(ListSelectionEvent e) {

    }
}