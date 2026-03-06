package Entity;
import java.lang.*;

public class Pet {
    private String petName;
    private String species;
    private int age;
    
	private String petColor;

    public Pet() {}

    public Pet(String petName, String petColor,String species, int age) {
        this.petName = petName;
        this.petColor = petColor;
        this.species = species;
        setAge(age);
        
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }
	public void setPetColor(String petColor) {
        this.petColor = petColor;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    

    public String getPetName() {
        return petName;
		
    } 
	public String getPetColor() {
        return petColor;
    }

    public String getSpecies() {
        return species;
    }

    public int getAge() {
        return age;
    }

    

    public void showInfo() {
        System.out.println(" Pet Name : " + petName);
        System.out.println(" Pet Color: " + petColor);
        System.out.println(" Pet Species : " + species);
        System.out.println(" Age : " + age + " year");
		
		
    }
	
	public String getAsString(){
		String s = "Pet Name: "+petName+"\n"+
			"Pet Color : "+petColor+"\n"+
			"Pet Species : "+species+"\n"+
			"Age : "+age+"\n";

		
		return s;
	}
}
