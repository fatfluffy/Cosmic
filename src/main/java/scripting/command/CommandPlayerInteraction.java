package scripting.command;

import client.Client;
import client.command.Command;
import client.command.CommandsExecutor;
import scripting.AbstractPlayerInteraction;

public class CommandPlayerInteraction extends AbstractPlayerInteraction {
    private final String message; // the raw message sent in chat

    public CommandPlayerInteraction(Client c, String message) {
        super(c);
        this.message = message;
    }

    public String getFullMessage() {
        return message;
    }

    public void executeInternalCommand(final String commandName) {
        String[] params = {};
        executeInternalCommand(commandName, params);
    }

    public void executeInternalCommand(final String commandName, String param) {
        String[] params = {param};
        executeInternalCommand(commandName, params);
    }

    public void executeInternalCommand(final String commandName, String[] params) {
        final Command command = CommandsExecutor.getInstance().getRegisteredCommands().get(commandName);
        if (command == null) {
            c.getPlayer().yellowMessage("Command name '" + commandName + "' was not found.");
        } else {
            command.execute(c, params);
        }
    }
}
