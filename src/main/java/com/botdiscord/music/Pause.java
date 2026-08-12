package com.botdiscord;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class Pause implements Botcommand {
    @Override
    public String getName() { return "pause"; }

    @Override
    public String getDescription() { return "Pausa a música atual."; }

    @Override
    public List<OptionData> getOptions() { return new ArrayList<>(); }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        Main.lavalinkClient.getOrCreateLink(event.getGuild().getIdLong())
                .createOrUpdatePlayer().setPaused(true).subscribe();
        event.reply("Pausado.").queue();
    }
}