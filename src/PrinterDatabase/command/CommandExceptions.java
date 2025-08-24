package PrinterDatabase.command;

public class CommandExceptions {
    public static class InvalidArgumentCount extends IllegalStateException {
        public InvalidArgumentCount() {super("Invalid amount of arguments");}
    }

    public static class CommandNotFound extends IllegalStateException {
        public CommandNotFound(String commandName) {super("Command "+commandName+" not recognized");}
    }
}
