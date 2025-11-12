package model.Machine;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;


public class gsonArrayMachine {
	public static void main(String[] args) {
		gsonArrayMachine json = new gsonArrayMachine();
		
		json.serializarArrayAJson();
		
		Vector<Machine> machMach = new Vector<Machine>();
		machMach = json.desserializarJsonAArrayMachine();
		Machine Machine1 = machMach.get(0);
		Machine Machine2 = machMach.get(1);
		Machine Machine3 = machMach.get(2);
		Machine Machine4 = machMach.get(3);
		Machine Machine5 = machMach.get(4);
		Machine Machine6 = machMach.get(5);
		Machine Machine7 = machMach.get(6);
		Machine Machine8 = machMach.get(7);
		Machine Machine9 = machMach.get(8);
		
		System.out.println(Machine1);
		System.out.println(Machine2);
		System.out.println(Machine3);
		System.out.println(Machine4);
		System.out.println(Machine5);
		System.out.println(Machine6);
		System.out.println(Machine7);
		System.out.println(Machine8);
		System.out.println(Machine9);
	}
	
	public void serializarArrayAJson() {	
		Machine machine1 = new Machine(0, "Avd. Machupichu 14 Madrid", false, 0, 0);
		Machine machine2 = new Machine(1, "C/ Silvano 23 Madrid", false, 0, 0);
		Machine machine3 = new Machine(2, "C/ Gran Via 5 Madrid", false, 0, 0);
		Machine machine4 = new Machine(3, "C/ Huertas 8 Madrid", false, 0, 0);
		Machine machine5 = new Machine(4, "C/ Preciados 45 Madrid", false, 0, 0);
		Machine machine6 = new Machine(5, "C/ Mayor 7 Madrid", false, 0, 0);
		Machine machine7 = new Machine(6, "Paseo de la Castellano 125 Madrid", false, 0, 0);
		Machine machine8 = new Machine(7, "C/ Cava Baja  37 Madrid", false, 0, 0);
		Machine machine9 = new Machine(8, "Puerta del Sol 2 Madrid", false, 0, 0);
		
		Vector<Machine> Machines = new Vector<Machine>();
		Machines.add(machine1);
		Machines.add(machine2);
		Machines.add(machine3);
		Machines.add(machine4);
		Machines.add(machine5);
		Machines.add(machine6);
		Machines.add(machine7);
		Machines.add(machine8);
		Machines.add(machine9);
		
		Gson prettyGsonMachine = new GsonBuilder().setPrettyPrinting().create();
		String representacionBonitaMachine = prettyGsonMachine.toJson(Machines);
		System.out.println(representacionBonitaMachine);
		
		try(FileWriter writer = new FileWriter("JamminMachine.json")){
			prettyGsonMachine.toJson(Machines, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
	}
	
	public Vector<Machine> desserializarJsonAArrayMachine() {
		Vector<Machine> Machines = new Vector<Machine>();
		try (Reader reader = new FileReader("JamminMachine.json")) {
			Gson gson = new Gson();
			Type tipoListaMachines = new TypeToken<Vector<Machine>>(){}.getType();
			Machines = gson.fromJson(reader, tipoListaMachines);
        } catch (IOException e) {
        	System.out.println("Error de máquina");
            e.printStackTrace();
        }
		
		return Machines;
	}
}
