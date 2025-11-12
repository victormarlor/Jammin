package application;

import model.Machine.Machine;
import model.User.User;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.*;

public class JSONUtil {
	
	public static User[] getArray(File file){
		
		Gson gson = new Gson();
		FileReader fr = null;
			try {
				fr = new FileReader(file);
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		User userArray[] = gson.fromJson(fr, User[].class);
		
		return userArray;
	}
	
	public static User getCorrectUser(User[] userArray, User user) {
		for(int i = 0; i < userArray.length; i++) {
			if(userArray[i].getNombre().equals(user.getNombre())) {
				return userArray[i];
			}
		}
		return null;
	}
	
	public static User[] appendItem(User[] array, User newItem) {
        // Create a new array with a length one greater than the input array
        User[] newArray = new User[array.length + 1];

        // Copy the items from the input array to the new array
        System.arraycopy(array, 0, newArray, 0, array.length);

        // Add the new item to the end of the new array
        newArray[newArray.length - 1] = newItem;

        // Return the new array
        return newArray;
    }
	
	public static Machine[] getMachineArray(File file){
		
		Gson gson = new Gson();
		FileReader fr = null;
		try {
			fr = new FileReader(file);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Machine[] machineArray = gson.fromJson(fr, Machine[].class);
		return machineArray;
	}
	
	public static void updateMachineArrayFile(File file, Machine[] listaMachines) throws IOException{
		Gson gson = new Gson();
		FileWriter fw = new FileWriter(file);
		try {
			fw.write(gson.toJson(listaMachines));
		}catch(IOException e) {
			e.printStackTrace();
		}
		fw.close();
	}

	public static Machine[] appendItem(Machine[] array, Machine newItem) {
        // Create a new array with a length one greater than the input array
        Machine[] newArray = new Machine[array.length + 1];

        // Copy the items from the input array to the new array
        System.arraycopy(array, 0, newArray, 0, array.length);

        // Add the new item to the end of the new array
        newArray[newArray.length - 1] = newItem;

        // Return the new array
        return newArray;
    }
	
	public static void guardarJson(String ruta, Object[] objectArray) {
		Gson gson = new Gson();
		
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(ruta))) {
            writer.write(gson.toJson(objectArray));
        } catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}
}