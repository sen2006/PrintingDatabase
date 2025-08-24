package PrinterDatabase.command.commands;

import PrinterDatabase.Data.Data;
import PrinterDatabase.Data.Filament;
import PrinterDatabase.PrinterDatabase;
import PrinterDatabase.command.Command;
import PrinterDatabase.command.CommandExceptions;

import java.util.Map;

public class ReadFilamentCommand extends Command {
    public ReadFilamentCommand() {
        super("FilamentRead");
    }

    @Override
    public void handle(String[] args) {
        if (args.length == 0) {
            Data data = PrinterDatabase.getData();
            Map<Integer, Filament> filamentMap = data.getFilamentsCopy();
            filamentMap.forEach((serial, filament) -> System.out.println("# " + serial + " - " + filament));
        } else if (args.length == 1) {
            int serial = Integer.parseInt(args[0]);
            Data data = PrinterDatabase.getData();
            Filament filament = data.getFilamentsCopy().get(serial);
            if (filament == null) throw new IllegalStateException("Serial can not be found");
            System.out.println("# " + serial + " - " + filament);
        } else throw new CommandExceptions.InvalidArgumentCount();
    }

    @Override
    public String getDescriptionTitle() {
        return "FilamentRead [Serial]";
    }

    @Override
    public String[] getDescription() {
        return new String[0];
    }
}
