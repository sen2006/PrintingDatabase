package PrinterDatabase.command.commands;

import PrinterDatabase.Data.Data;
import PrinterDatabase.Data.Filament;
import PrinterDatabase.PrinterDatabase;
import PrinterDatabase.command.Command;
import PrinterDatabase.command.CommandExceptions;

public class CreateFilamentCommand extends Command {
    public CreateFilamentCommand() {
        super("FilamentCreate");
    }

    @Override
    public void handle(String[] args) {
        if (args.length==4 || args.length==5 ) {
            Data data = PrinterDatabase.getData();
            int serial = Integer.parseInt(args[0]);
            if (serial == 0) throw new IllegalStateException("Serial can not be 0");
            if (data.filamentExists(serial)) throw new IllegalStateException("Serial already exists");
            data.addFilament(serial, new Filament(args[1],args[2],args[3],args.length==5?args[4]:null));
            System.out.println("Created filament");
        }
        else throw new CommandExceptions.InvalidArgumentCount();
    }

    @Override
    public String getDescriptionTitle() {
        return "FilamentCreate (Serial) (Brand) (Material) (Color) [Type]";
    }

    @Override
    public String[] getDescription() {
        return new String[0];
    }
}
