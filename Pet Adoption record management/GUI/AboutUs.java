package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.Cursor;
import java.awt.event.*;
import javax.swing.border.*;


public class AboutUs extends JFrame implements ActionListener{
	
	JButton goBack;
	public AboutUs  (){
		
		
		super("ABout us Page");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1013,590);
		this.setLocation(400,100);
        this.setLayout(null);
		
		// image 
		ImageIcon image = new ImageIcon("./images/conti.png");
		JLabel background = new JLabel();
		background.setBounds(0,0,1050,562);
		background.setIcon(image);
		this.add(background);
		
		// button
		goBack = new JButton(" Go Back ");
		goBack.setBounds(380,500,250,30);
		goBack.setFont(new Font ("Showcard Gothic",Font.BOLD,20));
		goBack.setFocusPainted(false);
		goBack.setBorder(new EmptyBorder(5, 5, 5, 5));
		goBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
		goBack.setBackground(new Color(136,55,253));
		goBack.setForeground(Color.white);
		goBack.addActionListener(this);
		this.add(goBack);
		this.setIconImage(new ImageIcon("./images/catIcon.png").getImage());

		this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource()==goBack){
			this.setVisible(false);
			HomePage p1 = new HomePage();
		}
	}
	
	public static void main (String [] args){
		AboutUs a1 = new AboutUs();
	}
}