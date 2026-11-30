package com.disney.wdpro.media_player_lib.controller.base;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface MediaPlayerControl {
    int getBufferedPercentage();

    long getCurrentPosition();

    long getDuration();

    float getSpeed();

    boolean isFullScreen();

    boolean isMute();

    boolean isPlaying();

    void pause();

    void replay(boolean z);

    void seekTo(long j);

    void setMute(boolean z);

    void start();

    void startFullScreen();

    void stopFullScreen();
}
