package com.botdiscord;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class Resume implements Botcommand {
    @Override
    public String getName() { return "resume"; }

    @Override
    public String getDescription() { return "Retoma a música pausada."; }

    @Override
    public List<OptionData> getOptions() { return new ArrayList<>(); }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        Main.lavalinkClient.getOrCreateLink(event.getGuild().getIdLong())
                .createOrUpdatePlayer().setPaused(false).subscribe();
        event.reply("ta tocando").queue();
    }
}