package PrinterDatabase.command;

public abstract class Command {
    final String commandName;
    public Command(String commandName) {
        this.commandName = commandName.toLowerCase();
        CommandHandler.commands.put(this.commandName, this);
    }

    public abstract void handle(String[] args);

    /**
     * returns an array of lines for descriptions
     */
    public abstract String getDescriptionTitle();
    public abstract String[] getDescription();
    public boolean isHiddenFromHelp() {return false;}

    public final String getCommandName() {return commandName;}
}
