package Entity;
import java.lang.*;
import EntityList.*;
public class Adopter {
    private String name;
    private String address;
    private String phoneNumber;
    private String email;
    private String adopterId;
    //private Pet[] pets;
	public PetList pets;

    public Adopter() {}

    public Adopter(String name, String address, String phoneNumber, String email, String adopterId, int numberOfPets) {
        setName(name);
        setAddress(address);
        setPhoneNumber(phoneNumber);
        setEmail(email);
        this.adopterId = adopterId;
       // pets = new Pet[numberOfPets];
		
		pets = new PetList(numberOfPets);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return this.name;
    }

    public String getAddress() {
        return this.address;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String getEmail() {
        return this.email;
    }

    public void setAdopterId(String adopterId) {
        this.adopterId = adopterId;
    }

    public String getAdopterId() {
        return this.adopterId;
    }
/*
    public void addPet(Pet p) {
        boolean flag = false;
        for (int i = 0; i < pets.length; i++) {
            if (pets[i] == null) {
                pets[i] = p;
                flag = true;
                break;
            }
        }
        if (flag) {
            System.out.println("Successfully added");
        } else {
            System.out.println("Failed to add");
        }
    }

    public void removePetByName(String petName) {
        boolean flag = false;
        for (int i = 0; i < pets.length; i++) {
            if (pets[i] != null) {
				if(pets[i].getPetName().equals(petName)) {
                pets[i] = null;
                flag = true;
                break;
            }
          }
		}
        if (flag) {
            System.out.println("Pet Removed");
        } else {
            System.out.println("Pet not found with this name");
        }
    }

    public Pet getByName(String petName) {
        boolean flag = false;
        Pet p = null;
        for (int i = 0; i < pets.length; i++) {
            if (pets[i] != null && pets[i].getPetName().equals(petName)) {
                p = pets[i];
                flag = true;
                break;
            }
        }
        if (flag) {
            System.out.println("Pet found");
        } else {
            System.out.println("Pet not found");
        }
        return p;
    }
	*/
    public void showInfo() {
		
		System.out.println("------------------------");
        System.out.println("Adopter id : " + this.adopterId);
        System.out.println("Adopter Name : " + getName());
        System.out.println("Address : " + getAddress());
        System.out.println("Email : " + getEmail());
		pets.showAll();
		System.out.println("------------------------");
    }
}