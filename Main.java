import java.io.FileWriter;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        System.out.println(" --- Section 1: Working with ArrayList ---");

        ArrayList<String> developerStack = new ArrayList<>();

        developerStack.add("Node.js");
        developerStack.add("React");
        developerStack.add("Java");

        System.out.println("Initial Stack Size: " + developerStack.size());
        System.out.println("Item at index 2: " + developerStack.get(2));

        System.out.println("\n ---Section 2: Writing Data to a File ---");

        String fileName = "output.txt";

        try{
            FileWriter writer = new FileWriter(fileName);
            writer.write("Core Java 7-Days Bootcamp Completed Successfully! \n ");
            writer.write("We learned terminal execution, OOP architecture, and File IO");
            writer.close();
            System.out.println("Success: Data saved safely to " + fileName);
        } catch (Exception e){
            System.out.println("An error occured while writing the file.");
        }

        System.out.println("\n --- Section 3: Reading Data from the File ---");

        try{
            File myFile = new File(fileName);
            Scanner reader = new Scanner(myFile);
            
            while(reader.hasNextLine()) {
                String lineData = reader.nextLine();
                System.out.println("File Content: " + lineData);
            }
            reader.close();
        } catch(Exception e){
            System.out.println("An error occured while reading the file.");
        }
    }
}