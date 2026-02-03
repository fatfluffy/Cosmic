package scripting.command;

import client.Character;
import client.Client;
import scripting.AbstractScriptManager;
//import tools.FilePrinter;

import javax.script.Invocable;
import javax.script.ScriptEngine;
import javax.script.ScriptException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CommandScriptManager extends AbstractScriptManager {
    private static final CommandScriptManager instance = new CommandScriptManager();
    private static final String COMMAND_HEADING = "!@";

    private final Map<String, Invocable> scripts = new ConcurrentHashMap<>();

    public static CommandScriptManager getInstance() {
        return instance;
    }

    public boolean isCommandScript(String message) {
        return message != null && message.startsWith(COMMAND_HEADING);
    }

    public void handle(Client client, String message) {
        if (client.tryacquireClient()) {
            try {
                handleInternal(client, message);
            } finally {
                client.releaseClient();
            }
        } else {
            client.getPlayer().dropMessage(5, "Try again in a while... Latest commands are currently being processed.");
        }
    }

    private void handleInternal(Client client, String message) {
        String[] splitMessage = message.substring(COMMAND_HEADING.length()).split("[ ]", 2);
        if (splitMessage.length < 2) {
            splitMessage = new String[]{splitMessage[0], ""};
        }

        String scriptName = splitMessage[0].toLowerCase();
        String[] params = splitMessage[1].isEmpty() ? new String[]{} : splitMessage[1].split("[ ]");
        Invocable invocable = scripts.get(scriptName);
        if (invocable == null) {
            ScriptEngine engine = getInvocableScriptEngine("command/" + scriptName + ".js");
            if (engine == null) {
                client.getPlayer().yellowMessage("This command cannot be found.");
                return;
            }
            invocable = (Invocable) engine;
            scripts.put(scriptName, invocable);
        }

        try {
            invocable.invokeFunction("execute", new CommandPlayerInteraction(client, message), params);
        } catch (NoSuchMethodException e) {
            Character chr = client.getPlayer();
            if (chr.isGM()) {
                client.getPlayer().yellowMessage("Command script '" + scriptName + "' does not implement execute() function.");
            }
            scripts.remove(scriptName);
        } catch (ScriptException e) {
            scripts.remove(scriptName);
        }
    }

    public void reloadCommandScripts() {
        scripts.clear();
    }
}
