package fr.pilou.commandapi;

import com.google.common.collect.Lists;
import fr.pilou.commandapi.commands.*;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandMap;
import org.bukkit.command.Command;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Field;
import java.util.List;

public class CommandAPI {
    @Getter
    private static final List<MainCommand> mainCommandList = Lists.newArrayList();

    @Getter
    private static final List<SubCommand> subCommandList = Lists.newArrayList();

    private static JavaPlugin plugin;

    public static void init(JavaPlugin javaPlugin){
        plugin = javaPlugin;
        registerMainCommands(new HelpCommand());
    }

    public static void registerMainCommands(MainCommand... mainCommands) {
        for (MainCommand mainCommand : mainCommands) {
            mainCommandList.add(mainCommand);
            if(subCommandList != null && !subCommandList.isEmpty()){


            for (SubCommand subCommand : mainCommand.getSubCommands()) {
                registerSubCommands(subCommand);
            }

            }


            registerCommandDynamically(mainCommand, new CommandExecute());
        }
    }

    public static void registerSubCommands(SubCommand... subCommands) {
        subCommandList.addAll(List.of(subCommands));
    }

    private static void registerCommandDynamically(MainCommand mainCommand, CommandExecute executor) {
        try {
            List<String> names = mainCommand.getNames();
            String name = names.get(0);
            List<String> aliases = names.size() > 1 ? names.subList(1, names.size()) : List.of();

            Command command = new DynamicBukkitCommand(name, aliases, executor);

            Field commandMapField = Bukkit.getServer().getClass().getDeclaredField("commandMap");
            commandMapField.setAccessible(true);
            CommandMap commandMap = (CommandMap) commandMapField.get(Bukkit.getServer());

            commandMap.register(plugin.getName(), command);
        } catch (Exception e) {
            plugin.getLogger().severe("Erreur lors de l’enregistrement de la commande : " + mainCommand.getNames().get(0));
            e.printStackTrace();
        }
    }
}
