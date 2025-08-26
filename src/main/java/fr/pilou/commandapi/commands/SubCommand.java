package fr.pilou.commandapi.commands;

import org.bukkit.entity.Player;

public abstract class SubCommand {
    public abstract String getName();

    public abstract String getLore();

    public boolean isMultipleArgs(){
        return false;
    }

    public ArgsType getType(){
        return null;
    }

    public boolean onSubCommand(Player player, Object args){
        return true;
    }

    public void onSubCommandWithAllArgs(Player player, String[] args){

    }
}
