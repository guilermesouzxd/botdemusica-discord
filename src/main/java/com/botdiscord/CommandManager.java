package com.botdiscord;
import com.botdiscord.music.Musica;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.channel.middleman.AudioChannel;
import net.dv8tion.jda.api.events.guild.GuildReadyEvent;
import net.dv8tion.jda.api.events.guild.voice.GuildVoiceUpdateEvent;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class CommandManager extends ListenerAdapter {
    private static final Logger semerro = LoggerFactory.getLogger(CommandManager.class);

    private final List<Botcommand> commands = new ArrayList<>();

    public CommandManager() {
        addCommand(new pingpong());
        addCommand(new Musica());
        addCommand(new Skip());
        addCommand(new Pause());
        addCommand(new Resume());
        addCommand(new Stop());
        addCommand(new Volume());
        addCommand(new Queue());
        addCommand(new Remove());
        addCommand(new Shuffle());
    }

    private void addCommand(Botcommand command) {
        commands.add(command);
    }

    @Override
    public void onGuildReady(GuildReadyEvent event) {
        List<SlashCommandData> commandData = new ArrayList<>();
        for (Botcommand command : commands) {
            SlashCommandData slashCommand = Commands.slash(command.getName(), command.getDescription());
            if (!command.getOptions().isEmpty()) {
                slashCommand.addOptions(command.getOptions());
            }
            commandData.add(slashCommand);
        }
        event.getGuild().updateCommands().addCommands(commandData).queue();
    }

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        for (Botcommand command : commands) {
            if (command.getName().equalsIgnoreCase(event.getName())) {
                try {
                    command.execute(event);
                } catch (Exception e) {
                    semerro.error("o comando /{} n deu certo n pae", command.getName(), e);
                    String error = "deu algum pau aq no bot";
                    if (event.isAcknowledged()) {
                        event.getHook().sendMessage(error).setEphemeral(true).queue();
                    } else {
                        event.reply(error).setEphemeral(true).queue();
                    }
                }
                return;
            }
        }
    }
}