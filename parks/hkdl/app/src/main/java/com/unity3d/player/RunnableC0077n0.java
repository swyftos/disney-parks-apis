package com.unity3d.player;

/* JADX INFO: renamed from: com.unity3d.player.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class RunnableC0077n0 implements Runnable {
    final /* synthetic */ UnityPlayer a;

    RunnableC0077n0(UnityPlayer unityPlayer) {
        this.a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0067i0 c0067i0 = this.a.mGlView;
        if (c0067i0 != null) {
            c0067i0.b();
        }
    }
}
