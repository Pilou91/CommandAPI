package fr.pilou.commandapi.commands;

import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public abstract class MainCommand {
    public abstract String getCommandName();

    public abstract List<String> getNames();

    public abstract String getLore();

    public List<SubCommand> getSubCommands(){
        return new ArrayList<>();
    }

    public void onMainCommand(Player player, String[] args){

    }
}
