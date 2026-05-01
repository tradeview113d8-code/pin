package com.batterycare.utils;

import android.content.Context;
import android.media.MediaPlayer;

public class SoundPlayer {

    private MediaPlayer mediaPlayer;

    public SoundPlayer(Context context, int resId) {
        mediaPlayer = MediaPlayer.create(context, resId);
    }

    public void play() {
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    public void release() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    public void playFullChargeSound(Context context) {
        SoundPlayer player = new SoundPlayer(context, R.raw.full_charge_sound);
        player.play();
    }

    public void playAlertSound(Context context) {
        SoundPlayer player = new SoundPlayer(context, R.raw.alert_sound);
        player.play();
    }
}