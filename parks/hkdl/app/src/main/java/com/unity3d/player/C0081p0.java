package com.unity3d.player;

/* JADX INFO: renamed from: com.unity3d.player.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class C0081p0 implements G {
    final /* synthetic */ RunnableC0083q0 a;

    C0081p0(RunnableC0083q0 runnableC0083q0) {
        this.a = runnableC0083q0;
    }

    public final void a() {
        RunnableC0083q0 runnableC0083q0 = this.a;
        runnableC0083q0.a = true;
        if (runnableC0083q0.b) {
            runnableC0083q0.c.release();
        }
    }
}
