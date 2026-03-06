package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;
import Files.PetAdoptionManagementIO;

public class LoginPage extends JFrame implements ActionListener {
	Font font18 = new Font("ADLaM Display",Font.BOLD,18);
	Font font20 = new Font("cambria",Font.PLAIN,18);
	
	Font font25 = new Font("Times New Roman",Font.PLAIN,25);
	Font font30 = new Font("Times New Roman",Font.PLAIN,30);
	//Theme activeTheme=Theme.greenMode;
    JLabel userLabel,passLabel,background,l1;
	JTextField userTextField;
	JPasswordField userPassField;
	JButton loginBtn,registerBtn,back;
 


    public LoginPage() {
        super("Login Page");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000,550);
		this.setLocation(400,100);
        this.setLayout(null);
        
       //user name
	   userLabel = new JLabel("User Name");
	   userLabel.setBounds(180,280,150,35);
	   userLabel.setFont(font18);
	   userLabel.setForeground(new Color (255,222,33));
	   this.add(userLabel);
	   
	   
		userTextField = new JTextField();
		userTextField.setBounds(180,310,150,25);
		userTextField.setFont(font18);
		userTextField.setBackground(new Color(255,192,203));
		userTextField.setForeground(Color.BLACK);
		this.add(userTextField);
	   //Password 
		passLabel = new JLabel("User Password");
		passLabel.setBounds(180,340,150,35);
		passLabel.setFont(font18);
		passLabel.setForeground(new Color (255,222,33));
		this.add(passLabel);
		
		
		userPassField = new JPasswordField();
		userPassField.setBounds(180,370,150,25);
		userPassField.setFont(font20);
		userPassField.setEchoChar('●');
		userPassField.setBackground(new Color(255,192,203));
		userPassField.setForeground(Color.BLACK);
		this.add(userPassField);
		
	   
	   
	   //Login Btn
		loginBtn = new JButton("Login");
		loginBtn.setBounds(180,410,150,25);
		loginBtn.setFont(font18);
		loginBtn.setBackground(new Color(255,192,203));
		loginBtn.setForeground(new Color(120,81,169));
		loginBtn.addActionListener(this);
	    //loginBtn.addMouseListener(this);
		this.add(loginBtn);
		
		
		//Don't have an accout?
		l1 = new JLabel("Don't have an accout?");
		l1.setBounds(180,450,150,25);
		l1.setFont(new Font ("cambria",Font.BOLD,15));
		l1.setCursor(new Cursor(Cursor.HAND_CURSOR));
		l1.setForeground(new Color (254,177,3));
		this.add(l1);
		
		// Register button
		
		registerBtn = new JButton("Register Now");
		registerBtn.setBounds(305,450,150,25);
		registerBtn.setFont(new Font ("cambria",Font.BOLD,15));
		registerBtn.setFocusPainted(false);
        registerBtn.setContentAreaFilled(false);
		registerBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		registerBtn.setBorder(new EmptyBorder(5, 5, 5, 5));
		registerBtn.setForeground(Color.WHITE);
		registerBtn.addActionListener(this);
		this.add(registerBtn);
		
		
	   // back button
		
	    back = new JButton("back");
		back.setBounds(50,30,80,30);
		back.setFont(new Font ("cambria",Font.BOLD,12));
		back.setFocusPainted(false);
		//aboutus.setOpaque(false);
       // back.setContentAreaFilled(false);
        //aboutus.setBorderPainted(false);
		//aboutus.setCursor(Cursor.HAND);
		back.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		//back.setBorder(new EmptyBorder(5, 5, 5, 5));
		back.setBackground(new Color(120,81,169));
		back.setForeground(Color.white);
		back.addActionListener(this);
		this.add(back);
		
	     
	   /*ImageIcon i1 = new ImageIcon("./Image/pet.jpg");  
        background = new JLabel(i1);
        background.setBounds(0, 0, 800,400);
        this.add(background);*/
		
		ImageIcon image = new ImageIcon("./images/kitten.jpg");
		JLabel background = new JLabel();
		background.setBounds(0,0,1000,545);
		background.setIcon(image);
		this.add(background);



		this.setIconImage(new ImageIcon("./images/catIcon.png").getImage());


		this.setVisible(true);
	   
	}
    		public void actionPerformed(ActionEvent e){
		if(e.getSource() == loginBtn){
		
			String userName = userTextField.getText();
			String userPass = String.valueOf(userPassField.getPassword());
			
			if(PetAdoptionManagementIO.checkUser(userName,userPass)){
				JOptionPane.showMessageDialog(this,"Welcome "+userTextField.getText());
				PetAdoptionManagement pmg = new PetAdoptionManagement();
				this.setVisible(false);
			} 
			else{
				JOptionPane.showMessageDialog(this,"Invalid User Name or Password","Error",JOptionPane.ERROR_MESSAGE);
			}
		}
		     else if (e.getSource()==back){
			new HomePage();
			this.setVisible(false);
		}
		else if (e.getSource()==registerBtn){
			new register();
			this.setVisible(false);
		}
			}

    
}
