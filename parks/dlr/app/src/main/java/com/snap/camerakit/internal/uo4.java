package com.snap.camerakit.internal;

import com.looksery.sdk.audio.AudioTrackStateCallback;
import com.looksery.sdk.audio.ScenariumAudioPlaybackService;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uo4 implements ScenariumAudioPlaybackService {
    public static final uo4 a = new uo4();

    public final void close(int i) {
    }

    public final void closeAll() {
    }

    public final float getDuration(int i) {
        return 0.0f;
    }

    public final float getPan(int i) {
        return 0.0f;
    }

    public final float getPosition(int i) {
        return 0.0f;
    }

    public final float getVolume(int i) {
        return 0.0f;
    }

    public final boolean isPlaying(int i) {
        return false;
    }

    public final int open(String str, AudioTrackStateCallback audioTrackStateCallback) {
        return 0;
    }

    public final boolean pause(int i) {
        return false;
    }

    public final boolean play(int i, int i2) {
        return false;
    }

    public final boolean resume(int i) {
        return false;
    }

    public final void setMainVolume(float f, boolean z) {
    }

    public final void setPan(int i, float f) {
    }

    public final boolean setPosition(int i, float f) {
        return false;
    }

    public final void setVolume(int i, float f) {
    }

    public final void shutdownService() {
    }

    public final void startService() {
    }

    public final boolean stop(int i) {
        return false;
    }
}
