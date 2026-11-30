package com.unity3d.player;

import android.content.DialogInterface;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class Y implements DialogInterface.OnDismissListener {
    final /* synthetic */ C0055c0 a;

    Y(C0055c0 c0055c0) {
        this.a = c0055c0;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.a.invokeOnClose();
    }
}
