package com.unity3d.player;

/* JADX INFO: renamed from: com.unity3d.player.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
final class C1545p0 implements G {
    final /* synthetic */ RunnableC1547q0 a;

    C1545p0(RunnableC1547q0 runnableC1547q0) {
        this.a = runnableC1547q0;
    }

    public final void a() {
        RunnableC1547q0 runnableC1547q0 = this.a;
        runnableC1547q0.a = true;
        if (runnableC1547q0.b) {
            runnableC1547q0.c.release();
        }
    }
}
