package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.*;
import Entity.*;
import EntityList.*;
import Files.PetAdoptionManagementIO;
public class PetAdoptionManagement extends JFrame implements ActionListener{
	
	
	//blue color
	Color blue = new Color (9,21,88);
	
	// font 
    Font titleFont = new Font("cambria",Font.BOLD,30);
    Font font15 = new Font("Agency FB",Font.BOLD,23);
    Font font20 = new Font("Agency FB",Font.BOLD,20);
    
	// componets
	
    JTextField idTextField, nameTextField, colorTextField, speciesTextField, ageTextField;
    JTextField searchTextField, deleteTextField;
    JTextArea display;
    
    JButton addButton, updateButton, searchButton, deleteButton, clearButton, showAllButton;
	
	 JLabel l1,l2,l3;
    PetList petList = new PetList(10);
    
    public PetAdoptionManagement(){
        super("Pet Adoption Management GUI");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(1200,700); 
        this.setLocation(200,80);
        this.getContentPane().setBackground(new Color(218,232,252));
        this.setLayout(null);
		this.setResizable(false);
		
		/*JPanel p1= new JPanel();
		p1.setBounds(350,17,815,630);
		p1.setBackground(Color.orange);
		this.add(p1);*/
		
		// label
		// Find a new 
		l1 = new JLabel("F");
		l1.setBounds(35,50,300,250);
		l1.setFont(new Font ("Harlow Solid Italic",Font.BOLD,100));
		l1.setCursor(new Cursor(Cursor.HAND_CURSOR));
		l1.setForeground(new Color (254,177,3));
		this.add(l1);
		
		l2 = new JLabel("ind a new");
		l2.setBounds(90,150,300,100);
		l2.setFont(new Font ("Harlow Solid Italic",Font.BOLD,50));
		l2.setCursor(new Cursor(Cursor.HAND_CURSOR));
		l2.setForeground(new Color (254,177,3));
		this.add(l2);
		// Pet for you
		l3 = new JLabel("Pet for you");
		l3.setBounds(90,200,300,100);
		l3.setFont(new Font ("Harlow Solid Italic",Font.BOLD,50));
		l3.setCursor(new Cursor(Cursor.HAND_CURSOR));
		l3.setForeground(new Color (254,177,3));
		this.add(l3);

        //DEMO DATA
        PetAdoptionManagementIO.loadPetsFromFile(petList);
		

        //Title 
        JLabel title = new JLabel("Pet Adoption Management System");
        title.setBounds(550,35,500,30); 
		title.setFont(new Font ("Showcard Gothic",Font.BOLD,25));
		title.setForeground (Color.white); 
       

        //Sub Title 
        JLabel subTitle = new JLabel("PET INFORMATIONS");
        subTitle.setBounds(670,60,320,50);
		subTitle.setFont(new Font ("Showcard Gothic",Font.BOLD,25));
		subTitle.setForeground (new Color (9,21,88)); 

        int top = 135;
        int gap = 40;

        // Pet name Entry
        JLabel nameLabel = new JLabel("Pet Name");
        nameLabel.setBounds(370,top,200,30);
		
        nameLabel.setFont(font15);
		nameLabel.setForeground(blue);
		
        
        nameTextField = new JTextField();
        nameTextField.setBounds(370,top+=gap,200,30); 
        nameTextField.setFont(font15);
       // idTextField.setBackground(blue);

        // Pet color Entry
        JLabel colorLabel = new JLabel("Pet Color");
        colorLabel.setBounds(370,top+=gap,200,30); 
        colorLabel.setFont(font15);
        colorLabel.setForeground(blue);
        
        colorTextField = new JTextField();
        colorTextField.setBounds(370,top+=gap,200,30); 
        colorTextField.setFont(font15);

        // Pet Species Entry
        JLabel speciesLabel = new JLabel("Pet Species");
        speciesLabel.setBounds(370,top+=gap,200,30); 
        speciesLabel.setFont(font15);
        speciesLabel.setForeground(blue);
		
        speciesTextField = new JTextField();
        speciesTextField.setBounds(370,top+=gap,200,30); 
        speciesTextField.setFont(font15);

        // Pet Age Entry
        JLabel ageLabel = new JLabel("Pet Age");
        ageLabel.setBounds(370,top+=gap,200,30); 
        ageLabel.setFont(font15);
		ageLabel.setForeground(blue);
        
        ageTextField = new JTextField();
        ageTextField.setBounds(370,top+=gap,200,30); 
        ageTextField.setFont(font15);

        // Pet Entry Buttons
        addButton = new JButton("ADD");
        addButton.setBounds(370,top+=gap+30,200,30); 
        addButton.setBackground(new Color(147, 112, 219));
        addButton.setForeground( Color .white);
        addButton.setFont(font15);
        addButton.addActionListener(this);
        
        updateButton = new JButton("UPDATE");
        updateButton.setBounds(370,top+=gap,200,30); 
        updateButton.setBackground(new Color(147, 112, 219));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFont(font15);
        updateButton.addActionListener(this);

        // Search and Delete section
        top = 135;
        gap = 40;

        JLabel searchLabel = new JLabel("Search By Pet Name");
        searchLabel.setBounds(950,top,200,30); 
        searchLabel.setFont(font15);

        searchTextField = new JTextField();
        searchTextField.setBounds(950,top+=gap,200,30); 
        searchTextField.setFont(font15);

        searchButton = new JButton("SEARCH");
        searchButton.setBounds(950,top+=gap,200,30); 
        searchButton.setBackground(new Color(147, 112, 219));
		searchButton.setForeground(Color.WHITE);
        searchButton.setFont(font15);
        searchButton.addActionListener(this);

        JLabel deleteLabel = new JLabel("Delete By Pet Name");
        deleteLabel.setBounds(950,top+=gap,200,30); 
        deleteLabel.setFont(font15);

        deleteTextField = new JTextField();
        deleteTextField.setBounds(950,top+=gap,200,30); 
        deleteTextField.setFont(font15);

        deleteButton = new JButton("DELETE");
        deleteButton.setBounds(950,top+=gap,200,30); 
        deleteButton.setBackground(new Color(147, 112, 219));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFont(font15);
        deleteButton.addActionListener(this);

        // Show All and Clear buttons
        showAllButton = new JButton("SHOW ALL");
        showAllButton.setBounds(950,500,200,30);
        showAllButton.setBackground(new Color (126,132,247));
        showAllButton.setForeground(Color.WHITE);
        showAllButton.setFont(font15);
        showAllButton.addActionListener(this);

        clearButton = new JButton("CLEAR SCREEN");
        clearButton.setBounds(950,550,200,30); 
        clearButton.setBackground(Color.DARK_GRAY);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(font15);
        clearButton.addActionListener(this);

        // Data Display Area
        display = new JTextArea();
        display.setFont(font20);
        display.setBackground(new Color (78,28,141));
        display.setForeground(Color.white);
		
        JScrollPane scroll= new JScrollPane(display);
        scroll.setBounds(582,135,350,450);
		scroll.setBackground(blue);
		scroll.setForeground(blue);
        this.add(scroll);

        reloadData();

        this.add(title);
        this.add(subTitle);
        this.add(nameLabel);
        this.add(nameTextField);
        this.add(colorLabel);
        this.add(colorTextField);
        this.add(speciesLabel);
        this.add(speciesTextField);
        this.add(ageLabel);
        this.add(ageTextField);
        this.add(addButton);
        this.add(updateButton);
        this.add(searchLabel);
        this.add(searchTextField);
        this.add(searchButton);
        this.add(deleteLabel);
        this.add(deleteTextField);
        this.add(deleteButton);
        this.add(clearButton);
        this.add(showAllButton);
		
		// main box
		
		ImageIcon image = new ImageIcon("./images/yellow.png");
		JLabel background = new JLabel();
		background.setBounds(350,17,815,630);
		background.setIcon(image);
		this.add(background);
		
		// cat png
		ImageIcon image4 = new ImageIcon("./images/cat2.png");
		JLabel background4 = new JLabel();
		background4.setBounds(50,300,250,250);
		background4.setIcon(image4);
		this.add(background4);
		
		//
		/*ImageIcon image5 = new ImageIcon("./images/meow.png");
		JLabel background5 = new JLabel();
		background5.setBounds(50,150,250,250);
		background5.setIcon(image5);
		this.add(background5);*/
		
		  // sub box
		  
		 ImageIcon image2 = new ImageIcon("./images/yellow.png");
		JLabel background2 = new JLabel();
		background2.setBounds(0,17,30,630);
		background2.setIcon(image2);
		this.add(background2);
		  // background


		ImageIcon image1 = new ImageIcon("./images/blue.png");
		JLabel background1 = new JLabel();
		background1.setBounds(0,0,1200,700);
		background1.setIcon(image1);
		this.add(background1);

		
	
		// cat icon
		
		  this.setIconImage(new ImageIcon("./images/catIcon.png").getImage());
		  
		
		  
		// display all information
		  this.setVisible(true);
    }
	
    
    public void actionPerformed(ActionEvent e){
        if(addButton == e.getSource()){
            System.out.println("ADD CLICKED");
            
            if(petList.getByName(nameTextField.getText()) == null ){
                if(!colorTextField.getText().isEmpty() &&
                   !speciesTextField.getText().isEmpty() &&
                   !ageTextField.getText().isEmpty()){
                    Pet p = new Pet(nameTextField.getText(),
                                    colorTextField.getText(),
                                    speciesTextField.getText(),
                                 Integer.parseInt(ageTextField.getText())
                                    );
                    petList.addPet(p);
					PetAdoptionManagementIO.writePetInFile(p);
                    reloadData();
                } else {
                    JOptionPane.showMessageDialog(null, "Please provide valid input");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Pet Already Exists");
            }
                JOptionPane.showMessageDialog(null, "Pet Added");
			
        } 
		
		else if (updateButton==e.getSource()){
			 if(petList.getByName(nameTextField.getText()) != null ){
				    if(!colorTextField.getText().isEmpty() &&
				    !speciesTextField.getText().isEmpty() &&
                    !ageTextField.getText().isEmpty()){
					petList.getByName(nameTextField.getText()).setPetColor(colorTextField.getText());
                    petList.getByName(nameTextField.getText()).setSpecies(speciesTextField.getText());
                    petList.getByName(nameTextField.getText()).setAge(Integer.parseInt(ageTextField.getText()));
                    //petList.updatePet(p);
					PetAdoptionManagementIO.writePetInFile(petList.getByName(nameTextField.getText()));
                    reloadData();
				   }
			 }
		}
		
		
		
		else if(searchButton == e.getSource()){
            Pet pet = petList.getByName(searchTextField.getText());
            if(pet != null){
                display.setText("Pet Name : "+pet.getPetName() + "\n" +"Pet Species : "+ pet.getSpecies() +
				"\n" + "Pet Color : "+ pet.getPetColor() + "\n" + "Age :"+ pet.getAge());
            } else {
                display.setText("Pet not found!");
				JOptionPane.showMessageDialog(null, "Pet Not found !", "Error" ,JOptionPane.WARNING_MESSAGE );
            }
			
        } else if(showAllButton == e.getSource()){
            reloadData();
        } else if(deleteButton == e.getSource()){
            petList.removePetByName(deleteTextField.getText());
               // JOptionPane.showMessageDialog(null, "Pet Deleted");
                reloadData();
             
        } else if(clearButton == e.getSource()){
            display.setText("");
        }
    }

    public void reloadData(){
        display.setText(petList.getAllAsString());
    }

   /* public static void main(String[] args){
        new PetAdoptionManagement();
    }*/
}
