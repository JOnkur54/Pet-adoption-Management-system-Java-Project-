package Files;
import java.io.*;
import java.util.Scanner;
import Entity.*;
import EntityList.*;


public class PetAdoptionManagementIO {
	public static boolean checkUser(String userName,String userPass){
		boolean flag = false;
		try{
			Scanner fsc = new Scanner(new File("./Files/users.txt"));
			while(fsc.hasNextLine()){
				String line = fsc.nextLine();
				String data[] = line.split(";");
				if(userName.equals(data[1]) && userPass.equals(data[2])){
					flag = true;
					break;
				}
			}
			fsc.close();
		}
		catch(Exception ex){
			System.out.println("Cannot Read File");
		}
		return flag;
	}
	
public static void loadPetsFromFile(PetList petList){
		try{
			Scanner fsc = new Scanner(new File("./Files/adopters.txt"));
			while(fsc.hasNextLine()){
				String line = fsc.nextLine();
				String data[] = line.split(";");
				
				Pet p = new Pet(data[0],data[1],
								data[2],
								Integer.parseInt(data[3]));
				petList.addPet(p);
			}
			fsc.close();
		}
		catch(Exception ex){
			System.out.println("Missing pets File");
		} 
	}
	
	
	public static void writePetInFile(Pet p){
		try{
			FileWriter fw = new FileWriter(new File("./Files/adopters.txt"),true);
			String line = p.getPetName()+";"+p.getPetColor()+";"+p.getSpecies()+";"+p.getAge()+"\n";
			fw.write(line);
			fw.flush();
			fw.close();
		}
		catch(Exception ex){
			System.out.println("File Not Found");
		}
	}
}