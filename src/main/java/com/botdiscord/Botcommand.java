package com.botdiscord;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import java.util.List;
public interface Botcommand {
    String getName(); // Nome do comando (ex: /ping)
    String getDescription(); // Descrição que aparece no Discord
    List<OptionData> getOptions(); // Opções/argumentos do comando
    void execute(SlashCommandInteractionEvent event); // O que o comando faz
}
