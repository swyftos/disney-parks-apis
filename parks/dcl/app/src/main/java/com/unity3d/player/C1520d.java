package com.unity3d.player;

import android.window.OnBackInvokedCallback;

/* JADX INFO: renamed from: com.unity3d.player.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
final class C1520d implements OnBackInvokedCallback {
    final /* synthetic */ com.unity3d.player.a.c a;

    C1520d(com.unity3d.player.a.c cVar) {
        this.a = cVar;
    }

    public final void onBackInvoked() {
        Runnable runnable = ((B) this.a).a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
