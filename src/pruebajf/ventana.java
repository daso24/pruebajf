package pruebajf;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class ventana  extends JFrame{
	public ventana() {
		this.setVisible(true);
		this.setSize(1100,535);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setMinimumSize(new Dimension(200,200));
		this.setMaximumSize(new Dimension(800,800));
		this.setTitle("hola");
		this.setLocation(200, 200);
		this.setLayout(null);
		
		JPanel contenedor = new JPanel();
		contenedor.setOpaque(true);
		contenedor.setBackground(Color.black);
		contenedor.setSize(500,500);
		contenedor.setLayout(null);
		contenedor.setLocation(0, 0);
		
		
		this.add(contenedor);
		
		JLabel title_login = new JLabel();
		title_login.setText("Bienvenido");
		title_login.setSize(200,30);
		title_login.setOpaque(true);
		title_login.setLocation(150, 10);
		title_login.setBackground(Color.white);
		title_login.setFont(new Font("Arial",Font.BOLD,22));
		title_login.setHorizontalAlignment(JLabel.CENTER);
		contenedor.add(title_login);
		
		JTextField username = new JTextField();
		username.setSize(300,30);
		username.setLocation(30, 150);
		username.setFont(new Font("Arial",Font.BOLD,22));
		contenedor.add(username);
		
		JButton acceder = new JButton();
		acceder.setText("Acceder");
		acceder.setLocation(160, 400);
		acceder.setSize(180,50);
		acceder.setFont(new Font("Arial",Font.BOLD,22));
		contenedor.add(acceder);
		
		contenedor.repaint();
		contenedor.revalidate();
		
		JPanel register_container = new JPanel();
		register_container.setSize(500,500);
		register_container.setLocation(550, 0);
		register_container.setOpaque(true);
		register_container.setBackground(Color.black);
		register_container.setLayout(null);
		this.add(register_container);
		
		JLabel bio_tag = new JLabel("biografia");
		bio_tag.setBounds(100,100,250,40);
		bio_tag.setBackground(Color.white);
		bio_tag.setHorizontalAlignment(JLabel.CENTER);
		bio_tag.setOpaque(true);
		bio_tag.setFont(new Font("Arial",Font.BOLD,22));
		register_container.add(bio_tag);
		
		JTextArea bio_text = new JTextArea();
		bio_text.setBounds(120,160,250,120);
		register_container.add(bio_text);
		
		JCheckBox sweet_opcion = new JCheckBox("dulce");
		sweet_opcion.setBounds(120,330,100,50);
		register_container.add(sweet_opcion);
		sweet_opcion.setBackground(Color.white);
		sweet_opcion.setOpaque(true);
		
		JCheckBox salty_option = new JCheckBox("salado");
		salty_option.setBounds(220,330,100,50);
		register_container.add(salty_option);
		
		JCheckBox healthy = new 	JCheckBox("saludable");
		healthy.setBounds(320,330,100,50);
		healthy.setBorderPainted(true);
		healthy.setBorder(BorderFactory.createLineBorder(Color.red,3));
		register_container.add(healthy);
		
		JRadioButton accept_terms = new JRadioButton("acepto los terminos");
		accept_terms.setBounds(120,400,150,50);
		register_container.add(accept_terms);
		
		JRadioButton reject_terms = new JRadioButton("rechazo los terminos");
		reject_terms.setBounds(290,400,150,50);
		register_container.add(reject_terms);
		
		ButtonGroup terms = new ButtonGroup();
		terms.add(reject_terms);
		terms.add(accept_terms);
		
		String [] colonias = {"Camino Real","La Funte", "Villas Del Encanto"};
		JComboBox list = new JComboBox(colonias);
		list.setBounds(50,50,200,40);
		register_container.add(list);
		
		register_container.repaint();
		
		
		
		
		
	}

}
