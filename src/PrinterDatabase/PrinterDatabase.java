package PrinterDatabase;

import PrinterDatabase.Data.Data;
import PrinterDatabase.command.CommandHandler;
import PrinterDatabase.command.Commands;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Scanner;

public class PrinterDatabase {
    private static Scanner in = new Scanner(System.in);
    public static Data data = null;

    public static void main(String[] args) {
        onStartup();
        while (true) update();
    }

    public static void onStartup() {
        System.out.println("Starting Setup...");
        System.out.println("Loading Database...");
        System.out.println("Finished Setup");
        System.out.println();
        System.out.println("Type Help for a list of commands");
        getData();
        if (data!=null) data.handleUpdate();
        Commands.CreateCommands();
    }

    public static void update() {
        if (in.hasNext()) {
            CommandHandler.constructAndHandleCommand(in);
            getData();
            if (data!=null)data.handleUpdate();
        }
    }

    public static Data getData() {
        if (data==null) {loadData();}
        return data;
    }

    private static void loadData() {
        data=null;
        try {
            FileInputStream fileIn = new FileInputStream(Data.fileName);
            ObjectInputStream in = new ObjectInputStream(fileIn);
            data = (Data) in.readObject();
            in.close();
            fileIn.close();
        } catch (IOException i) {
            System.out.println("There was an issue reading the database: "+i.getMessage());
            System.out.println("Do you want to create a new database? Y/N");
            while (true) {
                String input = in.nextLine().toLowerCase();
                switch (input) {
                    case "y" : {
                        System.out.println("Creating new database.");
                        data = new Data();
                        return;
                    }
                    case "n" : {
                        System.out.println("Will not create new database.");
                        return;
                    }
                    default: {
                        System.out.println("Please answer using Y/N.");
                    }
                }
            }
        } catch (ClassNotFoundException c) {
            System.out.println("PrinterDatabase.Data class not found");
        }
    }
}