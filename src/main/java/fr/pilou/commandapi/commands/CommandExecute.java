package fr.pilou.commandapi.commands;

import com.google.common.collect.Lists;
import fr.pilou.commandapi.CommandAPI;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class CommandExecute implements CommandExecutor, TabCompleter {
    private Object parseArgument(ArgsType expectedArg, String input) {
        try {
            return switch (expectedArg) {
                case STRING -> input;
                case INTEGER -> Integer.parseInt(input);
                case FLOAT -> Float.parseFloat(input);
                case PLAYER -> Bukkit.getPlayer(input);
            };
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        List<String> suggestions = Lists.newArrayList();
        if (!(sender instanceof Player)) {
            return suggestions;
        }

        for (MainCommand mainCommand : CommandAPI.getMainCommandList()) {
            if (mainCommand.getNames().contains(label)) {
                if (mainCommand.getSubCommands().isEmpty() || args.length == 0) {
                    return suggestions;
                }

                for (SubCommand subCommand : mainCommand.getSubCommands()) {
                    ArgsType type = subCommand.getType();
                    if (args.length == 1) {
                        if (!subCommand.getName().toLowerCase().startsWith(args[0].toLowerCase())) {
                            continue;
                        }

                        suggestions.add(subCommand.getName());
                    }

                    if(type == null){
                        continue;
                    }

                    if (args.length > 1 && subCommand.isMultipleArgs()) {
                        if (type == ArgsType.PLAYER) {
                            for (Player target : Bukkit.getOnlinePlayers()) {
                                if (target.getName().toLowerCase().startsWith(args[1].toLowerCase())) {
                                    suggestions.add(target.getName());
                                }
                            }
                        }
                        continue;
                    }


                    if (args.length == 2 && type == ArgsType.PLAYER && !subCommand.isMultipleArgs()) {
                        for (Player target : Bukkit.getOnlinePlayers()) {
                            if (target.getName().toLowerCase().startsWith(args[1].toLowerCase())) {
                                suggestions.add(target.getName());
                            }
                        }
                    }
                }
            }
        }
        return suggestions;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            return true;
        }

        for (MainCommand mainCommand : CommandAPI.getMainCommandList()) {
            if (mainCommand.getNames().contains(label)) {
                mainCommand.onMainCommand(player, args);
                if (mainCommand.getSubCommands().isEmpty()) {
                    return true;
                }

                if (args.length == 0) {
                    player.sendMessage("§r");
                    player.sendMessage("§e§l" + mainCommand.getCommandName().toUpperCase() + " §e- §e§lAIDE");
                    player.sendMessage("§r");
                    for (SubCommand subCommand : mainCommand.getSubCommands()) {
                        player.sendMessage("§e» §r/" + label +
                                " " + subCommand.getName() +
                                " " + (subCommand.getType() == null ? "" : subCommand.getType().getArgs())
                        );
                    }
                    return true;
                }

                for (SubCommand subCommand : mainCommand.getSubCommands()) {
                    ArgsType expectedArg = subCommand.getType();
                    if (subCommand.getName().equalsIgnoreCase(args[0])) {
                        ArgsType type = subCommand.getType();
                        if (type != null && args.length > 1) {
                            if (subCommand.isMultipleArgs()) {
                                subCommand.onSubCommandWithAllArgs(player, Arrays.copyOfRange(args, 1, args.length));
                                return true;
                            }

                            Object parsedArg = parseArgument(expectedArg, args[1]);
                            if (parsedArg == null) {
                                if (!subCommand.onSubCommand(player, null)) {
                                    player.sendMessage("§4§lCOMMAND §f» §e" + type.getError());
                                }
                                break;
                            }
                            subCommand.onSubCommand(player, parsedArg);
                        } else {
                            subCommand.onSubCommand(player, null);
                        }
                        break;
                    }
                }
            }
        }
        return true;
    }
}
