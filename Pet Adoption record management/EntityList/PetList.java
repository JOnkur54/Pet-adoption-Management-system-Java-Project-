package EntityList;
import Entity.Pet;
import java.lang.*;

public class PetList {
    private Pet[] pets;

    public PetList() {
        pets = new Pet[100];
    }

    public PetList(int numberOfPets) {
        pets = new Pet[numberOfPets];
    }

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
            if (pets[i] != null && pets[i].getPetName().equals(petName)) {
                pets[i] = null;
                flag = true;
                break;
            }
        }
        if (flag) {
            System.out.println("Pet Removed");
        } else {
            System.out.println("Pet not found with this name");
        }
    }

    public Pet getByName(String petName) {
        Pet p = null;
        for (int i = 0; i < pets.length; i++) {
            if (pets[i] != null && pets[i].getPetName().equals(petName)) {
                p = pets[i];
                break;
            }
        }
        return p;
    }

    public void showAll() {
        for (int i = 0; i < pets.length; i++) {
            if (pets[i] != null) {
                System.out.println("-------------");
                pets[i].showInfo();
                System.out.println("-------------");
            }
        }
    }
	public String getAllAsString(){
		String s = "";
		for(int i=0;i<pets.length;i++){
			if(pets[i]!=null){
				s+=".........................\n";
				s+= pets[i].getAsString();
				s+=".........................\n";
			}
		}
		return s;
	}
	
}