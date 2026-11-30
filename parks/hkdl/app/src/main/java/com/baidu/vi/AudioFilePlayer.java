package com.baidu.vi;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class AudioFilePlayer {
    private MediaPlayer a = new MediaPlayer();

    private AudioFilePlayer() {
    }

    private native boolean onErrorOccured(long j, int i);

    private native void onPlayCompleted(long j);
}
