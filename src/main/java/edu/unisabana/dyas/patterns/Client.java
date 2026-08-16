package edu.unisabana.dyas.patterns;

import edu.unisabana.dyas.patterns.utils.AudioPlayer;
import edu.unisabana.dyas.patterns.utils.AdvancedAudioPlayerAdapter;
import edu.unisabana.dyas.patterns.utils.PremiumAudioPlayerAdapter;

public class Client {
    public static void main(String[] args) {
        AudioPlayer mp4Player = new AdvancedAudioPlayerAdapter();
        mp4Player.play("mp4", "video.mp4");
        mp4Player.stop();

        AudioPlayer vlcPlayer = new AdvancedAudioPlayerAdapter();
        vlcPlayer.play("vlc", "pelicula.vlc");
        vlcPlayer.stop();

        AudioPlayer flacPlayer = new PremiumAudioPlayerAdapter();
        flacPlayer.play("flac", "album.flac");
        flacPlayer.stop();

        AudioPlayer aacPlayer = new PremiumAudioPlayerAdapter();
        aacPlayer.play("aac", "cancion.aac");
        aacPlayer.stop();
    }
}