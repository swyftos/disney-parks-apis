package com.unity3d.player;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes6.dex */
final class Y implements DialogInterface.OnDismissListener {
    final /* synthetic */ C1519c0 a;

    Y(C1519c0 c1519c0) {
        this.a = c1519c0;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.a.invokeOnClose();
    }
}
