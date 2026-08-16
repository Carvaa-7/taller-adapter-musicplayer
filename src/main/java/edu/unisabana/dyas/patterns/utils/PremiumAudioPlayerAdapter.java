package edu.unisabana.dyas.patterns.utils;

public class PremiumAudioPlayerAdapter implements AudioPlayer {

    private static final int DEFAULT_VOLUME = 70; // Volumen por defecto cuando el cliente no especifica uno

    private PremiumAudioPlayer premiumPlayer;

    public PremiumAudioPlayerAdapter() {
        this.premiumPlayer = new PremiumAudioPlayer();
    }

    @Override
    public void play(String audioType, String fileName) {
        premiumPlayer.playAudio(audioType, fileName, DEFAULT_VOLUME);
    }

    @Override
    public void stop() {
        premiumPlayer.halt();
    }
}