package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k64 extends Exception {
    public final boolean a;
    public final th4 b;

    public k64(int i, th4 th4Var, boolean z) {
        super(ue5.a(i, "AudioTrack write failed: "));
        this.a = z;
        this.b = th4Var;
    }
}
