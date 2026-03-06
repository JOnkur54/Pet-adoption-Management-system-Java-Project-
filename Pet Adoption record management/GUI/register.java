package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.Cursor;
import java.awt.event.*;
import java.io.*;
import Files.RegisterIO;

public class register extends JFrame implements ActionListener {
    JLabel firstName, lastName, userName,  title6, email, cp1, cp2;
    JButton backToHome, create1;
    JTextField f1, f2, f3, f4;
    JPasswordField f5, f6;
    JCheckBox c1;
    public register() {
        super(" ");

        setSize(1000, 700);
        setLocation(300, 50);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(new Color(78, 28, 141));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        title6 = new JLabel("Create An Account");
        title6.setBounds(450, 90, 400, 50);
        title6.setFont(new Font("Showcard Gothic", Font.BOLD, 30));
        title6.setForeground(new Color(6, 18, 70)); // blue
        add(title6);

        firstName = new JLabel("First Name ");
        firstName.setBounds(454, 150, 130, 30);//1.5
        firstName.setForeground(new Color(6, 18, 70)); // blue;
        firstName.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(firstName);

        lastName = new JLabel("Last Name ");
        lastName.setBounds(700, 150, 130, 30);//1.5
        lastName.setForeground(new Color(6, 18, 70)); // blue;
        lastName.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(lastName);

        userName = new JLabel("User Name ");
        userName.setBounds(454, 223, 130, 30);
        userName.setForeground(new Color(6, 18, 70));
        userName.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(userName);

        cp1 = new JLabel("Create Password ");
        cp1.setBounds(454, 303, 130, 30);
        cp1.setForeground(new Color(6, 18, 70));
        cp1.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(cp1);

        cp2 = new JLabel("Confirm Password ");
        cp2.setBounds(700, 303, 140, 30);
        cp2.setForeground(new Color(6, 18, 70));
        cp2.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(cp2);

        email = new JLabel("Email ");
        email.setBounds(700, 223, 130, 30);
        email.setForeground(new Color(6, 18, 70));
        email.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(email);

        f1 = new JTextField();
        f1.setBounds(454, 183, 220, 30);
        f1.setBackground(Color.white);
        f1.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(f1);

        f3 = new JTextField();
        f3.setBounds(454, 253, 220, 30);
        f3.setBackground(Color.white);
        f3.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(f3);

        f5 = new JPasswordField();
        f5.setBounds(454, 333, 220, 30);
        f5.setBackground(Color.white);
        f5.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(f5);

        f2 = new JTextField();
        f2.setBounds(700, 183, 220, 30);
        f2.setBackground(Color.white);
        f2.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(f2);

        f4 = new JTextField();
        f4.setBounds(700, 253, 220, 30);
        f4.setBackground(Color.white);
        f4.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(f4);

        f6 = new JPasswordField();
        f6.setBounds(700, 333, 220, 30);
        f6.setBackground(Color.white);
        f6.setFont(new Font("Segoe UI", Font.BOLD, 15));
        add(f6);

        // Create account button
        create1 = new JButton("Create Account");
        create1.setBounds(454, 450, 200, 40);
        create1.setFont(new Font("Segoe UI", Font.BOLD, 16));
        create1.setFocusPainted(false);
        create1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        create1.setBackground(new Color(136, 55, 253));
        create1.setForeground(Color.white);
        create1.addActionListener(this); // Adding ActionListener
        add(create1);
        // back to home
        backToHome = new JButton("Back To Home");
        backToHome.setBounds(674, 450, 200, 40);
        backToHome.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backToHome.setFocusPainted(false);
        backToHome.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backToHome.setBackground(new Color(136, 55, 253));
        backToHome.setForeground(Color.white);
        backToHome.addActionListener(this); // Adding ActionListener
        add(backToHome);

        //main box
        ImageIcon image = new ImageIcon("./images/yellow.png");
        JLabel background = new JLabel();
        background.setBounds(420,17,780,630);
        background.setIcon(image);
        this.add(background);
        // additional
        ImageIcon image2 = new ImageIcon("./images/yellow.png");
        JLabel background2 = new JLabel();
        background2.setBounds(0,17,30,630);
        background2.setIcon(image2);
        this.add(background2);

        //


        this.setIconImage(new ImageIcon("./images/catIcon.png").getImage());

        // frame
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == create1) {
            // Retrieve form data
            String firstName = f1.getText();
            String lastName = f2.getText();
            String userName = f3.getText();
            String email = f4.getText();
            String password = new String(f5.getPassword()); // Convert password to string

            // Call the method to save user info to the file
            RegisterIO.writeUserInfoToFile(firstName, lastName, userName, email, password);

            // Confirmation message
            JOptionPane.showMessageDialog(this, "Account created successfully!");
            this.setVisible(false);
            new HomePage();
        }
        else if (e.getSource()==backToHome){
            this.setVisible(false);
            new HomePage();
        }


    }

    public static void main(String[] args) {
        new register();
    }
}
