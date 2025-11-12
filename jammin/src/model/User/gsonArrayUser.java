package model.User;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import model.Machine.Machine;

public class gsonArrayUser {
	public static void main(String[] args) {
		gsonArrayUser json = new gsonArrayUser();
		
		json.serializarArrayAJson();
		
		Vector<User> vector = new Vector<User>();
		vector = json.desserializarJsonAArray();
		
		User Director1 = vector.get(0);
		User Director2 = vector.get(1);
		User Director3 = vector.get(2);
		
		User Manager1 = vector.get(3);
		User Manager2 = vector.get(4);
		User Manager3 = vector.get(5);
		User Manager4 = vector.get(6);
		User Manager5 = vector.get(7);
		User Manager6 = vector.get(8);
		User Manager7 = vector.get(9);
		User Manager8 = vector.get(10);
		User Manager9 = vector.get(11);
		
		User Empleado1 = vector.get(12);
		User Empleado2 = vector.get(13);
		User Empleado3 = vector.get(14);
		User Empleado4 = vector.get(15);
		User Empleado5 = vector.get(16);
		
		User Vigilante1 = vector.get(17);
		User Vigilante2 = vector.get(18);
		User Vigilante3 = vector.get(19);
		User Vigilante4 = vector.get(20);
		User Vigilante5 = vector.get(21);
		User Vigilante6 = vector.get(22);
		User Vigilante7 = vector.get(23);
		User Vigilante8 = vector.get(24);
		User Vigilante9 = vector.get(25);
		
		System.out.println(Director1.toStringDirector());
		System.out.println(Director2.toStringDirector());
		System.out.println(Director3.toStringDirector());

		System.out.println(Manager1);
		System.out.println(Manager2);
		System.out.println(Manager3);
		System.out.println(Manager4);
		System.out.println(Manager5);
		System.out.println(Manager6);
		System.out.println(Manager7);
		System.out.println(Manager8);
		System.out.println(Manager9);
		
		System.out.println(Empleado1);
		System.out.println(Empleado2);
		System.out.println(Empleado3);
		System.out.println(Empleado4);
		System.out.println(Empleado5);
		
		System.out.println(Vigilante1);
		System.out.println(Vigilante2);
		System.out.println(Vigilante3);
		System.out.println(Vigilante4);
		System.out.println(Vigilante5);
		System.out.println(Vigilante6);
		System.out.println(Vigilante7);
		System.out.println(Vigilante8);
		System.out.println(Vigilante9);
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
		
		Vector<Machine> MachineDirector1= new Vector<Machine>();
		
		MachineDirector1.add(machine1);
		MachineDirector1.add(machine2);
		MachineDirector1.add(machine3);
		
		Vector<Machine> MachineDirector2= new Vector<Machine>();
		
		MachineDirector2.add(machine4);
		MachineDirector2.add(machine5);
		MachineDirector2.add(machine6);
		
		Vector<Machine> MachineDirector3= new Vector<Machine>();
		
		MachineDirector3.add(machine7);
		MachineDirector3.add(machine8);
		MachineDirector3.add(machine9);
		
		/*
		User director1 = new User(00, "Javier", "javito123", MachineDirector1);
		User director2 = new User(01, "Mario", "mariete123", MachineDirector2);
		User director3 = new User(02, "Nacho", "nacholoco123", MachineDirector3);
		
		User Manager1 = new User("Manager", 10, "Carlos", "carlos123", machine1);
		User Manager2 = new User("Manager", 11, "Ariana", "ariana123", machine2);
		User Manager3 = new User("Manager", 12, "Martin", "martin123", machine3);
		User Manager4 = new User("Manager", 13, "Jose", "jose123", machine4);
		User Manager5 = new User("Manager", 14, "Vero", "vero123", machine5);
		User Manager6 = new User("Manager", 15, "Alba", "alba123", machine6);
		User Manager7 = new User("Manager", 16, "Juan", "juan123", machine7);
		User Manager8 = new User("Manager", 17, "Alberto", "alberto123", machine8);
		User Manager9 = new User("Manager", 18, "Lucia", "lucia123", machine9);
		
		User empleado1 = new User("Empleado", 20, "Adrian", "adri123", machine1);
		User empleado2 = new User("Empleado", 21, "Daniela", "daniela123", machine2);
		User empleado3 = new User("Empleado", 22, "Luis", "lusito123", machine4);
		User empleado4 = new User("Empleado", 23, "Daniel", "dani123", machine6);
		User empleado5 = new User("Empleado", 24, "Ivan", "ivan123", machine9);
		
		User vigilante1 = new User("Vigilante", 31, "Maria", "maria123", machine1);
		User vigilante2 = new User("Vigilante", 32, "Piere", "piere123", machine2);
		User vigilante3 = new User("Vigilante", 33, "Sara", "sara123", machine3);
		User vigilante4 = new User("Vigilante", 34, "Yolanda", "yoli123", machine4);
		User vigilante5 = new User("Vigilante", 35, "Gema", "gemu123", machine5);
		User vigilante6 = new User("Vigilante", 36, "Pedro", "pedro123", machine6);
		User vigilante7 = new User("Vigilante", 37, "Mercedes", "merce123", machine7);
		User vigilante8 = new User("Vigilante", 38, "Mateo", "mati123", machine8);
		User vigilante9 = new User("Vigilante", 39, "John", "john123", machine9);
		*/
		
		Vector<User> Users = new Vector<User>();
		/*
		Users.add(director1);
		Users.add(director2);
		Users.add(director3);
		
		Users.add(Manager1);
		Users.add(Manager2);
		Users.add(Manager3);
		Users.add(Manager4);
		Users.add(Manager5);
		Users.add(Manager6);
		Users.add(Manager7);
		Users.add(Manager8);
		Users.add(Manager9);
		
		Users.add(empleado1);
		Users.add(empleado2);
		Users.add(empleado3);
		Users.add(empleado4);
		Users.add(empleado5);
		
		Users.add(vigilante1);
		Users.add(vigilante2);
		Users.add(vigilante3);
		Users.add(vigilante4);
		Users.add(vigilante5);
		Users.add(vigilante6);
		Users.add(vigilante7);
		Users.add(vigilante8);
		Users.add(vigilante9);
		*/
		Gson prettyGsonUser = new GsonBuilder().setPrettyPrinting().create();
		String representacionBonita = prettyGsonUser.toJson(Users);
		System.out.println(representacionBonita);
		
		try(FileWriter writer = new FileWriter("Jammin.json")){
			prettyGsonUser.toJson(Users, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
	}
	
	public Vector<User> desserializarJsonAArray() {
		Vector<User> Users = new Vector<User>();
		
		try (Reader reader = new FileReader("Jammin.json")) {
			Gson gson = new Gson();
			Type tipoLista = new TypeToken<Vector<User>>(){}.getType();
			Users = gson.fromJson(reader, tipoLista);
        } catch (IOException e) {
        	System.out.println("Error\n" + e);
            e.printStackTrace();
        }
		
		return Users;
	}
}
