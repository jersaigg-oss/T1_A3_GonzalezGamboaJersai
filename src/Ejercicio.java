import java.awt.*;
import javax.swing.*;

class VentanaInicio extends JFrame{
	
	public VentanaInicio() {
		
		GridBagLayout gbl = new GridBagLayout();
		GridBagConstraints gbc = new GridBagConstraints();
		
		getContentPane().setLayout(gbl);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Actividad 03");
		setSize(450, 550);
		setLocationRelativeTo(null);
		setVisible(true);
		
	    gbc.insets = new Insets(3,0,3,3); 
		
		JLabel txtDescripcion = new JLabel("The Classics Form includes all visible fields for this list");
		gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        add(txtDescripcion, gbc);

		
		JLabel txtTitulo = new JLabel("Form options");
		gbc.gridx = 0;
        gbc.gridy = 1; 
        gbc.gridwidth = 2;
        add(txtTitulo, gbc);
        
        JCheckBox chkTitulo = new JCheckBox("a title for your form", true);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(chkTitulo, gbc);
        
        
        JTextField cajaSB = new JTextField(15);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        add(cajaSB, gbc);
        
        ButtonGroup bg = new ButtonGroup();
        
        JRadioButton radio1 = new JRadioButton("Only required fields");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        add(radio1, gbc);
        bg.add(radio1);
        radio1.setSelected(true);

        JRadioButton radio2 = new JRadioButton("All fields");
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        add(radio2, gbc);
        bg.add(radio2);

        setVisible(true);
        
        JCheckBox checkBox2 = new JCheckBox("interest group fields");
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        add(checkBox2, gbc);
        
        JCheckBox checkBox3 = new JCheckBox("requiredd field indicators");
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        add(checkBox3, gbc);
        
        JLabel txt3 = new JLabel("Set form width");
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 1;
        add(txt3, gbc);
        JTextField cajatxt2 = new JTextField(15);
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 1;
        add(cajatxt2, gbc);
		
        JLabel txt4 = new JLabel("Enhance your form");
        gbc.gridx = 0;
        gbc.gridy = 10;
        gbc.gridwidth = 1;
        add(txt4, gbc);
        
        JCheckBox checkBox4 = new JCheckBox("enable evil popup mode");
        gbc.gridx = 0;
        gbc.gridy = 11;
        gbc.gridwidth = 1;
        add(checkBox4, gbc);
		JCheckBox checkBox5 = new JCheckBox("disable all JavaScript");
		gbc.gridx = 0;
        gbc.gridy = 12;
        gbc.gridwidth = 1;
        add(checkBox5, gbc);
		JCheckBox checkBox6 = new JCheckBox("include archive link");
		gbc.gridx = 0;
        gbc.gridy = 13;
        gbc.gridwidth = 1;
        add(checkBox6, gbc);
		JCheckBox checkBox7 = new JCheckBox("include MonkeyRewards");
		gbc.gridx = 0;
        gbc.gridy = 14;
        gbc.gridwidth = 1;
        add(checkBox7, gbc);
        
        JButton btnEnviar = new JButton("Enviar");
		btnEnviar.setIcon(new ImageIcon("./iconos/among2.png"));
		gbc.gridx = 0;
        gbc.gridy = 15;
        gbc.gridwidth = 1;
		add(btnEnviar, gbc);
        
	}// Ventana inicio
	
}// clase ventana inicio
public class Ejercicio {
	
public static void main(String[] args) {
		
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				// TODO Auto-generated method stub
				new  VentanaInicio();
			}
		});
		
	}// main

}
