
package GUI;
import Entity.Adopter;
import EntityList.PetList;
import javax.swing.*;
import java.awt.*;
import java.awt.Cursor;
import java.awt.event.*;
import javax.swing.border.*;
public class HomePage extends JFrame implements ActionListener{

	JButton adoptNow,aboutus,login,home;
	JLabel l1,l2;
	public HomePage (){
		super (" pet Adoption  record management project  " );
		//setUndecorated(true);
		
		// label
		l1 = new JLabel("|");
		l1.setBounds(805,19,100,30);
		l1.setFont(new Font ("Agency FB",Font.BOLD,20));
		l1.setCursor(new Cursor(Cursor.HAND_CURSOR));
		l1.setForeground(Color.white);
		this.add(l1);
		
		l2 = new JLabel("|");
		l2.setBounds(890,19,100,30);
		l2.setFont(new Font ("Agency FB",Font.BOLD,20));
		l2.setCursor(new Cursor(Cursor.HAND_CURSOR));
		l2.setForeground(Color.white);
		this.add(l2);
		
		// buttons 
		adoptNow = new JButton("Adopt Now!");
		adoptNow.setBounds(70,425,250,70);
		adoptNow.setFont(new Font ("Showcard Gothic",Font.BOLD,20));
		adoptNow.setFocusPainted(false);
		adoptNow.setBorder(new EmptyBorder(5, 5, 5, 5));
		adoptNow.setCursor(new Cursor(Cursor.HAND_CURSOR));
		adoptNow.setBackground(new Color(136,55,253));
		adoptNow.setForeground(Color.white);
		adoptNow.addActionListener(this);
		this.add(adoptNow);
		
		// about us 
		aboutus = new JButton("About us");
		aboutus.setBounds(700,10,100,50);
		aboutus.setFont(new Font ("Agency FB",Font.BOLD,20));
		aboutus.setFocusPainted(false);
        aboutus.setContentAreaFilled(false);
		aboutus.setCursor(new Cursor(Cursor.HAND_CURSOR));
		aboutus.setBorder(new EmptyBorder(5, 5, 5, 5));
		aboutus.setForeground(Color.white);
		aboutus.addActionListener(this);
		this.add(aboutus);
		
		//Login
		login = new JButton("Login");
		login.setBounds(800,10,100,50);
		login.setFont(new Font ("Agency FB",Font.BOLD,20));
		login.setFocusPainted(false);
        login.setContentAreaFilled(false);
		login.setCursor(new Cursor(Cursor.HAND_CURSOR));
		login.setBorder(new EmptyBorder(5, 5, 5, 5));
		login.setForeground(Color.white);
		login.addActionListener(this);
		this.add(login);
		
		//home
		home = new JButton("Home");
		home.setBounds(890,10,100,50);
		home.setFont(new Font ("Agency FB",Font.BOLD,20));
		home.setFocusPainted(false);
        home.setContentAreaFilled(false);
		home.setCursor(new Cursor(Cursor.HAND_CURSOR));
		home.setBorder(new EmptyBorder(5, 5, 5, 5));
		home.setForeground(Color.white);
		home.addActionListener(this);
		this.add(home);
		
		// back button
		/*
		aboutus = new JButton("back);
		aboutus.setBounds(750,10,100,50);
		aboutus.setFont(new Font ("Agency FB",Font.BOLD,20));
		aboutus.setFocusPainted(false);
		//aboutus.setOpaque(false);
        aboutus.setContentAreaFilled(false);
        //aboutus.setBorderPainted(false);
		//aboutus.setCursor(Cursor.HAND);
		aboutus.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		aboutus.setBorder(new EmptyBorder(5, 5, 5, 5));
		aboutus.setBackground(new Color(65,20,121));
		aboutus.setForeground(Color.black);
		aboutus.addActionListener(this);*/
		
		// background 
		
		ImageIcon image2 = new ImageIcon("./images/HomepageM.jpg");
		JLabel background2 = new JLabel();
		background2.setBounds(0,0,1000,557);
		background2.setIcon(image2);
		this.add(background2);
		/*
		//Window Icon
			ImageIcon icon = new ImageIcon("images/cat_icon3.jpg"); 
			Image catIcon = icon.getImage();
			this.setIconImage(catIcon);
		
		// background 
			ImageIcon image2 = new ImageIcon("images/bg5.png");
		JLabel background = new JLabel(image2);
		background.setBounds(0,0,940,600);
		background.setIcon(image2);
		this.add(background);*/
		
		setSize(1000,590);
		setLocation(250, 110);
		this.setIconImage(new ImageIcon("./images/catIcon.png").getImage());
        //getContentPannew PetAdoptionManagement();e().setBackground(new Color(200, 255, 255));
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
		
		
	}
	public void actionPerformed(ActionEvent e){
		if (e.getSource()==adoptNow){
			JOptionPane.showMessageDialog(null, "You need to Login First!", "Error" ,JOptionPane.WARNING_MESSAGE );
			LoginPage p1 =new LoginPage();
			this.setVisible(false);
			//p1.setVisible(true);
		}
		else if (e.getSource()==aboutus){
			this.setVisible(false);
			AboutUs a1 = new AboutUs();

	         }
		else if (e.getSource()==login){
			this.setVisible(false);
			new LoginPage();
		}	 
			 
	}
	public static void main (String [] args ){
		new HomePage();
	}
	
}