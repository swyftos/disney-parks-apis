package com.unity3d.player;

/* JADX INFO: renamed from: com.unity3d.player.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class C0251p0 implements G {
    final /* synthetic */ RunnableC0253q0 a;

    C0251p0(RunnableC0253q0 runnableC0253q0) {
        this.a = runnableC0253q0;
    }

    public final void a() {
        RunnableC0253q0 runnableC0253q0 = this.a;
        runnableC0253q0.a = true;
        if (runnableC0253q0.b) {
            runnableC0253q0.c.release();
        }
    }
}
