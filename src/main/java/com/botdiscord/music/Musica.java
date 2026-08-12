package com.botdiscord.music;

import com.botdiscord.Botcommand;
import com.botdiscord.Main;
import dev.arbjerg.lavalink.client.Link;
import dev.arbjerg.lavalink.client.player.Track;
import dev.arbjerg.lavalink.client.player.SearchResult;
import dev.arbjerg.lavalink.client.player.TrackLoaded;
import dev.arbjerg.lavalink.client.player.PlaylistLoaded;
import dev.arbjerg.lavalink.client.player.NoMatches;
import dev.arbjerg.lavalink.client.player.LoadFailed;
import net.dv8tion.jda.api.entities.GuildVoiceState;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class Musica implements Botcommand {

    @Override
    public String getName() { return "play"; }

    @Override
    public String getDescription() { return "Toca uma música no canal de voz"; }

    @Override
    public List<OptionData> getOptions() {
        List<OptionData> options = new ArrayList<>();
        options.add(new OptionData(OptionType.STRING, "busca", "URL da música ou nome para buscar", true));
        return options;
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        event.deferReply().queue();

        Member member = event.getMember();
        GuildVoiceState memberVoiceState = member != null ? member.getVoiceState() : null;

        if (memberVoiceState == null || !memberVoiceState.inAudioChannel()) {
            event.getHook().sendMessage("Você precisa estar em um canal de voz para tocar música!").queue();
            return;
        }

        Link link = Main.lavalinkClient.getOrCreateLink(event.getGuild().getIdLong());

        if (!event.getGuild().getSelfMember().getVoiceState().inAudioChannel()) {
            event.getJDA().getDirectAudioController().connect(memberVoiceState.getChannel());
        }

        String busca = event.getOption("busca").getAsString();
        if (!busca.startsWith("http://") && !busca.startsWith("https://")) {
            busca = "scsearch:" + busca;
        }

        String buscaFinal = busca;

        link.loadItem(buscaFinal).subscribe(item -> {
            System.out.println("[DEBUG] Tipo de resultado recebido: " + item.getClass().getName());

            if (item instanceof TrackLoaded loaded) {
                tocarOuEnfileirar(link, event, loaded.getTrack());
            } else if (item instanceof PlaylistLoaded playlistLoaded) {
                tocarOuEnfileirar(link, event, playlistLoaded.getTracks().get(0));
            } else if (item instanceof SearchResult searchResult) {
                if (searchResult.getTracks().isEmpty()) {
                    event.getHook().sendMessage("Nenhuma música encontrada.").queue();
                } else {
                    tocarOuEnfileirar(link, event, searchResult.getTracks().get(0));
                }
            } else if (item instanceof NoMatches) {
                event.getHook().sendMessage("Nenhuma música encontrada.").queue();
            } else if (item instanceof LoadFailed failed) {
                event.getHook().sendMessage("Falha ao carregar a música.").queue();
            } else {
                System.out.println("[DEBUG] Nenhum tipo bateu! Classe real: " + item.getClass().getName());
                event.getHook().sendMessage("Tipo de resultado não reconhecido.").queue();
            }
        }, error -> {
            error.printStackTrace();
            event.getHook().sendMessage("Erro interno: " + error.getMessage()).queue();
        });
    }

    private void tocarOuEnfileirar(Link link, SlashCommandInteractionEvent event, Track track) {
        link.getPlayer().subscribe(player -> {
            if (player.getTrack() == null) {
                link.createOrUpdatePlayer().setTrack(track).subscribe();
                event.getHook().sendMessage("Tocando: **" + track.getInfo().getTitle() + "**").queue();
            } else {
                boolean cabeu = filamanager.adicionar(event.getGuild().getIdLong(), track);
                if (cabeu) {
                    event.getHook().sendMessage("Adicionado à fila: **" + track.getInfo().getTitle() + "**").queue();
                } else {
                    event.getHook().sendMessage("Fila cheia.").queue();
                }
            }
        });
    }
}