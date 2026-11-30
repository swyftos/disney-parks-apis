package com.snap.camerakit.internal;

import android.media.AudioTrack;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mn extends AudioTrack.StreamEventCallback {
    public final /* synthetic */ ay a;

    public mn(ay ayVar) {
        this.a = ayVar;
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onDataRequest(AudioTrack audioTrack, int i) {
        g24 g24Var;
        l80 l80Var = this.a.c;
        if (audioTrack != l80Var.o) {
            throw new IllegalStateException();
        }
        ht2 ht2Var = l80Var.l;
        if (ht2Var == null || !l80Var.N || (g24Var = ht2Var.a.N0) == null) {
            return;
        }
        g24Var.a.h.a.sendEmptyMessage(2);
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onTearDown(AudioTrack audioTrack) {
        g24 g24Var;
        l80 l80Var = this.a.c;
        if (audioTrack != l80Var.o) {
            throw new IllegalStateException();
        }
        ht2 ht2Var = l80Var.l;
        if (ht2Var == null || !l80Var.N || (g24Var = ht2Var.a.N0) == null) {
            return;
        }
        g24Var.a.h.a.sendEmptyMessage(2);
    }
}
