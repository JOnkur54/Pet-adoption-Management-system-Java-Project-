package EntityList;
import Entity.Adopter;
import java.lang.*;

public class AdopterList {
    private Adopter[] adopters;

    public AdopterList() {
        adopters = new Adopter[100];
    }

    public AdopterList(int size) {
        adopters = new Adopter[size];
    }

    public void addAdopter(Adopter a) {
        boolean flag = false;
        for (int i = 0; i < adopters.length; i++) {
            if (adopters[i] == null) {
                adopters[i] = a;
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

    public void removeById(String id) {
        boolean flag = false;
        for (int i = 0; i < adopters.length; i++) {
            if (adopters[i] != null && adopters[i].getAdopterId().equals(id)) {
                adopters[i] = null;
                flag = true;
                break;
            }
        }
        if (flag) {
            System.out.println("Adopter Removed");
        } else {
            System.out.println("Adopter not found with this id");
        }
    }

    public Adopter getById(String id) {
        Adopter a = null;
        for (int i = 0; i < adopters.length; i++) {
            if (adopters[i] != null && adopters[i].getAdopterId().equals(id)) {
                a = adopters[i];
                break;
            }
        }
        return a;
    }

    public void showAll() {
        for (int i = 0; i < adopters.length; i++) {
            if (adopters[i] != null) {
                System.out.println("-------------");
                adopters[i].showInfo();
                System.out.println("-------------");
            }
        }
    }
}