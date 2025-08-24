package command.commands;


import PrinterDatabase.command.Command;
import PrinterDatabase.command.CommandExceptions;

public class SimpleReturnMessageCommand extends Command {
    final String message;
    final String[] description;
    final Boolean isHiddenFromHelp;
    public SimpleReturnMessageCommand(String commandName, String message, String[] description, Boolean hiddenFromHelp) {
        super(commandName);
        this.message=message;
        this.description=description;
        this.isHiddenFromHelp = hiddenFromHelp;
    }

    public SimpleReturnMessageCommand(String commandName, String message,String[] description) {
        this(commandName, message, description, false);
    }

    @Override
    public void handle(String[] args) {
        if (args.length>0)
            throw new CommandExceptions.InvalidArgumentCount();
        System.out.println(message);
    }

    @Override
    public String getDescriptionTitle() {
        return getCommandName();
    }

    @Override
    public String[] getDescription() {
        return description;
    }

    @Override
    public boolean isHiddenFromHelp() {
        return isHiddenFromHelp;
    }
}
