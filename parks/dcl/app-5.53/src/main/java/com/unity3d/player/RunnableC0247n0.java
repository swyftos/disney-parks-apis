package com.unity3d.player;

/* JADX INFO: renamed from: com.unity3d.player.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class RunnableC0247n0 implements Runnable {
    final /* synthetic */ UnityPlayer a;

    RunnableC0247n0(UnityPlayer unityPlayer) {
        this.a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0237i0 c0237i0 = this.a.mGlView;
        if (c0237i0 != null) {
            c0237i0.b();
        }
    }
}
