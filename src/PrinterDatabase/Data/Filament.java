package PrinterDatabase.Data;

import java.io.Serial;
import java.io.Serializable;

public class Filament implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    String brand;
    String material;
    String type;
    String color;
    materialPrinterType printerType = materialPrinterType.FDM;

    public Filament(String brand, String material, String type, String color) {
        this.brand = brand;
        this.material = material;
        this.type = type;
        this.color = color;
    }

    public void edit(String brand, String material, String type, String color) {
        this.brand = brand;
        this.material = material;
        this.type = type;
        this.color = color;
    }

    public void setPrinterType(materialPrinterType printerType) {
        this.printerType = printerType;
    }

    @Override
    public String toString() {
        return type!=null ?
                brand+" "+material+" "+type+" "+color :
                brand+" "+material+" "+color;
    }

    public enum materialPrinterType {
        FDM,
        SLA;
    }
}
