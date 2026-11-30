package com.unity3d.player;

/* JADX INFO: renamed from: com.unity3d.player.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
final class RunnableC1541n0 implements Runnable {
    final /* synthetic */ UnityPlayer a;

    RunnableC1541n0(UnityPlayer unityPlayer) {
        this.a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1531i0 c1531i0 = this.a.mGlView;
        if (c1531i0 != null) {
            c1531i0.b();
        }
    }
}
