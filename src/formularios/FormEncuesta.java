package formularios;

import javax.swing.*;

public class FormEncuesta extends JFrame{
    private JPanel panel1;
    private JRadioButton rbSi1;
    private JRadioButton rbAveces1;
    private JRadioButton rbNo1;
    private JRadioButton rbSi2;
    private JRadioButton rbAveces2;
    private JRadioButton rbNo2;
    private JRadioButton rbSi3;
    private JRadioButton rbAveces3;
    private JRadioButton rbNo3;
    private JButton buttonEnviar;
    private JButton salirButton;

    public FormEncuesta() {
        setTitle("Encuesta");
        setContentPane(panel1);
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        buttonEnviar.addActionListener(e -> mostrar());

        ButtonGroup grupo1 = new ButtonGroup();
        grupo1.add(rbSi1);
        grupo1.add(rbAveces1);
        grupo1.add(rbNo1);

        ButtonGroup grupo2 = new ButtonGroup();
        grupo2.add(rbSi2);
        grupo2.add(rbAveces2);
        grupo2.add(rbNo2);

        ButtonGroup grupo3 = new ButtonGroup();
        grupo3.add(rbSi3);
        grupo3.add(rbAveces3);
        grupo3.add(rbNo3);

        salirButton.addActionListener(e -> {
            dispose();
            new FormIntereses().setVisible(true);
        });
    }


        private void mostrar(){
        String r1 = obtener(rbSi1, rbAveces1, rbNo1);
        String r2 = obtener(rbSi2, rbAveces2, rbNo2);
        String r3 = obtener(rbSi3, rbAveces3, rbNo3);

        JOptionPane.showMessageDialog(this,
                "RESULTADOS:\n" +
                        "Pregunta 1: " + r1 + "\n" +
                        "Pregunta 2: " + r2 + "\n" +
                        "Pregunta 3: " + r3
        );
    }
    private String obtener(JRadioButton si, JRadioButton aveces, JRadioButton no){
        if(si.isSelected()) return "Sí";
        if(aveces.isSelected()) return "A veces";
        if(no.isSelected()) return "No";
        return "(Sin responder)";
    }
}

