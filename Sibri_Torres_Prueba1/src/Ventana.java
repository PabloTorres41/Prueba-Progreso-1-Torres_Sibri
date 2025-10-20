import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel principal;
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JComboBox<String> cboFaccion;
    private JSpinner spnPoder;
    private JTextField txtFuncion;
    private JButton btnEncolar;
    private JButton btnAtaque;
    private JButton btnCopiar;
    private JButton btnListar;
    private JTextArea txtOriginal;
    private JButton btnLimpiar;
    private JTextArea txtCopiar;
    private JComboBox<String> cboFuncionFiltro;

    private ColaRobot cola= new ColaRobot();

    public Ventana(){

        cboFaccion.setModel(new DefaultComboBoxModel<>(new String[]{
                "Autobot", "Decepticon"}));

        cboFuncionFiltro.setModel(new DefaultComboBoxModel<>(new String[]{
                "Volar", "Velocidad", "Evolucion", "Ataque"}));

        spnPoder.setModel(new SpinnerNumberModel(100, 50, 500, 10));
        txtOriginal.setEditable(false);
        txtCopiar.setEditable(false);


        btnEncolar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cola.encolarRobot();
                JOptionPane.showMessageDialog(null,"Se generaron los 5 transformers");
                txtOriginal.setText(cola.mostrarCola());

            }
        });


        btnAtaque.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int codigo= Integer.parseInt(txtCodigo.getText());
                String nombre= txtNombre.getText();
                String faccion= cboFaccion.getSelectedItem().toString();
                int poder= Integer.parseInt(spnPoder.getValue().toString());
                String funcion= txtFuncion.getText();

                Robot r= new Robot(codigo, nombre, faccion, poder, funcion);
                double ataque = cola.calcularAtaque(r);
                JOptionPane.showMessageDialog(null, "Valor de ataque"+ ataque);

            }
        });


        btnCopiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String funcion= cboFuncionFiltro.getSelectedItem().toString();
                cola.copiarPorFuncion(funcion, txtOriginal, txtCopiar);
            }
        });


        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtCodigo.setText("");
                txtNombre.setText("");
                txtFuncion.setText("");
                spnPoder.setValue(100);
                cboFaccion.setSelectedIndex(0);
                cboFuncionFiltro.setSelectedIndex(0);
                txtOriginal.setText("");
                txtCopiar.setText("");
                txtCodigo.requestFocus();
            }
        });


    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
