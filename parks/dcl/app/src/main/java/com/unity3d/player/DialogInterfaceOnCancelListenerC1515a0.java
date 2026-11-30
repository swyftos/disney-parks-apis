package com.unity3d.player;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.unity3d.player.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
final class DialogInterfaceOnCancelListenerC1515a0 implements DialogInterface.OnCancelListener {
    final /* synthetic */ C1519c0 a;

    DialogInterfaceOnCancelListenerC1515a0(C1519c0 c1519c0) {
        this.a = c1519c0;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        F f = this.a.f;
        if (f != null) {
            ((C1537l0) f).a();
        }
    }
}
