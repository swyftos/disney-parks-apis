package com.unity3d.player;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.unity3d.player.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class DialogInterfaceOnCancelListenerC0221a0 implements DialogInterface.OnCancelListener {
    final /* synthetic */ C0225c0 a;

    DialogInterfaceOnCancelListenerC0221a0(C0225c0 c0225c0) {
        this.a = c0225c0;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        F f = this.a.f;
        if (f != null) {
            ((C0243l0) f).a();
        }
    }
}
