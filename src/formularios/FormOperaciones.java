package formularios;

import javax.swing.*;
import java.awt.event.ActionListener;

public class FormOperaciones extends JFrame {
    private JPanel panel1;
    private JTextField textValor1;
    private JTextField textValor2;
    private JTextField textResultado;
    private JButton sumarButton;
    private JButton restarButton;
    private JButton multiplicarButton;
    private JButton dividirButton;
    private JButton salirButton;

    public FormOperaciones() {
        setTitle("Operaciones Matemáticas");
        setContentPane(panel1);
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ActionListener listener = e -> calcular(e.getSource());
        sumarButton.addActionListener(listener);
        restarButton.addActionListener(listener);
        multiplicarButton.addActionListener(listener);
        dividirButton.addActionListener(listener);

        salirButton.addActionListener(e -> {
            dispose(); // cierra este formulario
            new FormEncuesta().setVisible(true); // abre el siguiente
        });

    }

    private void calcular (Object source){
        try {
            double v1 = Double.parseDouble(textValor1.getText());
            double v2 = Double.parseDouble(textValor2.getText());
            double res = 0;

            if (source == sumarButton) res = v1 + v2;
            if (source == restarButton) res = v1 - v2;
            if (source == multiplicarButton) res = v1 * v2;
            if (source == dividirButton){
                if (v2 == 0){
                    JOptionPane.showMessageDialog(this, "No se puede dividir para cero");
                    return;
                }
                res = v1 / v2;
            }

            textResultado.setText(String.valueOf(res));
            textResultado.setEditable(false);


        }catch (Exception ex){
            JOptionPane.showMessageDialog(this,"Ingrese numeros validos");
        }
    }

}
