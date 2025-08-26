package fr.pilou.commandapi.commands;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;

@Getter
@RequiredArgsConstructor
public enum ArgsType {
    STRING(String.class, "<text>", ""),
    INTEGER(Integer.class, "<number>", ""),
    FLOAT(Float.class, "<float>", ""),
    PLAYER(Player.class, "<player>", ""),
    ;
    private final Class<?> clazz;
    private final String args;
    private final String error;
}
