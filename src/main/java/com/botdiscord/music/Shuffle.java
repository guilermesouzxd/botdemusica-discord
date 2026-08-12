package com.botdiscord;

import com.botdiscord.music.filamanager;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class Shuffle implements Botcommand {
    @Override
    public String getName() { return "shuffle"; }

    @Override
    public String getDescription() { return "Embaralha a fila."; }

    @Override
    public List<OptionData> getOptions() { return new ArrayList<>(); }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        filamanager.embaralhar(event.getGuild().getIdLong());
        event.reply("Fila embaralhada.").queue();
    }
}