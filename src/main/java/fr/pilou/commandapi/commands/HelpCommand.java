package fr.pilou.commandapi.commands;

import fr.pilou.commandapi.CommandAPI;
import org.bukkit.entity.Player;

import java.util.List;

public class HelpCommand extends MainCommand{
    @Override
    public String getCommandName() {
        return "Help";
    }

    @Override
    public List<String> getNames() {
        return List.of("help");
    }

    @Override
    public String getLore() {
        return "";
    }

    @Override
    public void onMainCommand(Player player, String[] args) {
        List<MainCommand> mainCommandList = CommandAPI.getMainCommandList();
        player.sendMessage("");
        player.sendMessage("§e§lAIDES :");
        player.sendMessage("");
        for (MainCommand mainCommand : mainCommandList) {
            String name = mainCommand.getNames().get(0);
            player.sendMessage("§8» §f/" + name);
        }
    }
}
