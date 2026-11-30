package com.snap.camerakit.internal;

import android.media.AudioTrack;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ay {
    public final Handler a = new Handler();
    public final mn b = new mn(this);
    public final /* synthetic */ l80 c;

    public ay(l80 l80Var) {
        this.c = l80Var;
    }

    public final void a(AudioTrack audioTrack) {
        Handler handler = this.a;
        Objects.requireNonNull(handler);
        audioTrack.registerStreamEventCallback(new n6.g0(handler), this.b);
    }

    public final void b(AudioTrack audioTrack) {
        audioTrack.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
