package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class i extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Dialog f26591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DialogInterface.OnCancelListener f26592r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Dialog f26593s;

    public static i M(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        i iVar = new i();
        Dialog dialog2 = (Dialog) C2608m.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        iVar.f26591q = dialog2;
        if (onCancelListener != null) {
            iVar.f26592r = onCancelListener;
        }
        return iVar;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle bundle) {
        Dialog dialog = this.f26591q;
        if (dialog != null) {
            return dialog;
        }
        I(false);
        if (this.f26593s == null) {
            this.f26593s = new AlertDialog.Builder((Context) C2608m.l(getContext())).create();
        }
        return this.f26593s;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public void L(FragmentManager fragmentManager, String str) {
        super.L(fragmentManager, str);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f26592r;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
