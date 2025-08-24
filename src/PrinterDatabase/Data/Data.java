package PrinterDatabase.Data;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Data implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    public final static String fileName = "data.ser";

    private transient Boolean dirty = false;

    Map<Integer, Filament> filaments = new HashMap<>();

    public Data() {
        setDirty();
    }

    private void setDirty() {
        dirty=true;
    }

    private void save() {
        try {
            FileOutputStream fileOut = new FileOutputStream(fileName);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(this);
            out.close();
            fileOut.close();
            //System.out.println("Serialized data is saved in /tmp/employee.ser");
        } catch (IOException i) {
            System.out.println(i.getMessage());
        }
    }

    public void handleUpdate() {
        if (dirty==null) dirty=false;
        if (dirty) {
            save();
        }
    }

    public void addFilament(int serialNumber, PrinterDatabase.Data.Filament filament) {
        filaments.put(serialNumber, filament);
        setDirty();
    }

    public Map<Integer, Filament> getFilamentsCopy() {
        return new HashMap<>(filaments);
    }

    public boolean filamentExists(int serial) {
        return filaments.containsKey(serial);
    }

    public void editFilament(int serial, String brand, String material, String type, String color) {
        Filament temp = filaments.get(serial);
        temp.edit(brand, material, type, color);
        filaments.put(serial, temp);
        // making sure to reassign in case Hash codes change
    }
}
