package client.command.commands.gm3;

import client.Character;
import client.Client;
import client.command.Command;
import scripting.command.CommandScriptManager;

public class ReloadCommandsCommand extends Command {
    {
        setDescription("Reload all command scripts.");
    }

    @Override
    public void execute(Client c, String[] params) {
        Character player = c.getPlayer();
        CommandScriptManager.getInstance().reloadCommandScripts();
        player.dropMessage(5, "Reloaded command scripts!");
    }
}
