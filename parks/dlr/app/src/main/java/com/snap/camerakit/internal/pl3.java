package com.snap.camerakit.internal;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pl3 {
    public final AudioManager a;

    public pl3(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            throw new IllegalStateException();
        }
        this.a = audioManager;
    }

    public final int a(int i) {
        if (up3.a >= 28) {
            return this.a.getStreamMinVolume(i);
        }
        return 0;
    }

    public final boolean b(int i) {
        if (up3.a >= 23) {
            return this.a.isStreamMute(i);
        }
        return this.a.getStreamVolume(i) == 0;
    }
}
