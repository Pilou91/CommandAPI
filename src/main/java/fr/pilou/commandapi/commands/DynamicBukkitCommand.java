package fr.pilou.commandapi.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.TabCompleter;

import java.util.List;

public class DynamicBukkitCommand extends Command {

    private final CommandExecutor executor;
    private final TabCompleter completer;

    public DynamicBukkitCommand(String name, List<String> aliases, CommandExecutor executor) {
        super(name);
        if (aliases != null) this.setAliases(aliases);
        this.executor = executor;
        this.completer = (executor instanceof TabCompleter) ? (TabCompleter) executor : null;
    }

    @Override
    public boolean execute(CommandSender sender, String commandLabel, String[] args) {
        if (executor != null) {
            return executor.onCommand(sender, this, commandLabel, args);
        }
        return false;
    }

    @Override
    public List<String> tabComplete(CommandSender sender, String alias, String[] args) {
        if (completer != null) {
            return completer.onTabComplete(sender, this, alias, args);
        }
        return super.tabComplete(sender, alias, args);
    }
}
