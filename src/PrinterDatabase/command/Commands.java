package PrinterDatabase.command;


import PrinterDatabase.command.commands.CreateFilamentCommand;
import PrinterDatabase.command.commands.EditFilamentCommand;
import PrinterDatabase.command.commands.HelpCommand;
import PrinterDatabase.command.commands.ReadFilamentCommand;

public class Commands {
    public static void CreateCommands() {
        new HelpCommand();
        new CreateFilamentCommand();
        new EditFilamentCommand();
        new ReadFilamentCommand();
        new command.commands.SimpleReturnMessageCommand(
                "Hey",
                "Hello",
                new String[]{"Says Hello."},
                true);
    }
}
