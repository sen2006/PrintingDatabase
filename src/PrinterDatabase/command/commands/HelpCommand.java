package PrinterDatabase.command.commands;

import PrinterDatabase.command.Command;
import PrinterDatabase.command.CommandExceptions;
import PrinterDatabase.command.CommandHandler;

public class HelpCommand extends Command {
    String descriptionLineSuffix = " - ";

    public HelpCommand() {
        super("Help");
    }

    @Override
    public void handle(String[] args) {
        System.out.println();
        System.out.println("(): Mandatory Argument");
        System.out.println("[]: Optional Argument");
        System.out.println();
        if (args.length == 0) {
            for (Command command : CommandHandler.commands.values()) {
                if (!command.isHiddenFromHelp()) {
                    System.out.println(command.getDescriptionTitle());
                    String[] description = command.getDescription();
                    for (String line : description) {
                        System.out.println(descriptionLineSuffix + line);
                    }
                }
            }
        } else if (args.length == 1) {
            Command command = CommandHandler.commands.get(args[0]);
            if (command==null) throw new CommandExceptions.CommandNotFound(args[0]);
            System.out.println(command.getDescriptionTitle());
            String[] description = command.getDescription();
            for (String line : description) {
                System.out.println(descriptionLineSuffix + line);
            }

        } else throw new CommandExceptions.InvalidArgumentCount();
    }

    @Override
    public String getDescriptionTitle() {
        return "Help [command]";
    }

    @Override
    public String[] getDescription() {
        return new String[]{"Returns all commands and a small description"};
    }
}
