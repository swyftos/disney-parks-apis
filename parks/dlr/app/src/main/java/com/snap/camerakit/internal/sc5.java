package com.snap.camerakit.internal;

import android.media.AudioTrack;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sc5 extends Thread {
    public final /* synthetic */ AudioTrack a;
    public final /* synthetic */ l80 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc5(l80 l80Var, AudioTrack audioTrack) {
        super("ExoPlayer:AudioTrackReleaseThread");
        this.b = l80Var;
        this.a = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            this.a.flush();
            this.a.release();
        } finally {
            this.b.f.open();
        }
    }
}
