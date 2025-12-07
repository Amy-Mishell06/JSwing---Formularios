package formularios;

import javax.swing.*;

public class FormIntereses extends JFrame {
    private JCheckBox programaciónCheckBox;
    private JCheckBox redesCheckBox;
    private JCheckBox baseDeDatosCheckBox;
    private JCheckBox diseñoCheckBox;
    private JCheckBox seguridadInformaticaCheckBox;
    private JButton salirButton;
    private JButton procesarEleccciónButton;
    private JPanel panel1;

    public FormIntereses() {
        setTitle("Intereses");
        setContentPane(panel1);
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        procesarEleccciónButton.addActionListener(e -> procesar());

        salirButton.addActionListener(e -> {
            dispose();
            System.exit(0);
        });

    }

    private void procesar(){
        StringBuilder sb = new StringBuilder("Seleccionaste:\n");

        if(programaciónCheckBox.isSelected()) sb.append("- Programación\n");
        if(redesCheckBox.isSelected()) sb.append("- Redes\n");
        if(baseDeDatosCheckBox.isSelected()) sb.append("- Base de Datos\n");
        if(diseñoCheckBox.isSelected()) sb.append("- Diseño\n");
        if(seguridadInformaticaCheckBox.isSelected()) sb.append("- Seguridad Informática\n");

        JOptionPane.showMessageDialog(this, sb.toString());
    }
}
