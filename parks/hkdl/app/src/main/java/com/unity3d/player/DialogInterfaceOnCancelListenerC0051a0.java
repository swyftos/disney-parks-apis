package com.unity3d.player;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.unity3d.player.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class DialogInterfaceOnCancelListenerC0051a0 implements DialogInterface.OnCancelListener {
    final /* synthetic */ C0055c0 a;

    DialogInterfaceOnCancelListenerC0051a0(C0055c0 c0055c0) {
        this.a = c0055c0;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        F f = this.a.f;
        if (f != null) {
            ((C0073l0) f).a();
        }
    }
}
