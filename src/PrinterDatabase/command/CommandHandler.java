package PrinterDatabase.command;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CommandHandler {
    public static final Map<String, Command> commands = new LinkedHashMap<>();

    public static void constructAndHandleCommand(Scanner in) {
        try {
            constructAndHandle(in);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void constructAndHandle(Scanner in) {
        String input = in.nextLine().toLowerCase();
        if (input.isEmpty()) return;
        String[] allArgs = input.split(" ");
        if (allArgs.length==0) return;
        String commandName = allArgs[0];
        String[] args = new String[allArgs.length-1];
        if (allArgs.length>1) {
            System.arraycopy(allArgs, 1, args, 0, allArgs.length - 1);
        }
        Command command = commands.get(commandName);
        if (command==null) throw new CommandExceptions.CommandNotFound(commandName);
        command.handle(args);
    }
}
