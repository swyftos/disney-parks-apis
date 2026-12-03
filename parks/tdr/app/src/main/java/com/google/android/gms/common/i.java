package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class i extends androidx.fragment.app.o {
    private Dialog q;
    private DialogInterface.OnCancelListener r;
    private Dialog s;

    public static i O(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        i iVar = new i();
        Dialog dialog2 = (Dialog) C0819m.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        iVar.q = dialog2;
        if (onCancelListener != null) {
            iVar.r = onCancelListener;
        }
        return iVar;
    }

    public Dialog C(Bundle bundle) {
        Dialog dialog = this.q;
        if (dialog != null) {
            return dialog;
        }
        K(false);
        if (this.s == null) {
            this.s = new AlertDialog.Builder((Context) C0819m.l(getContext())).create();
        }
        return this.s;
    }

    public void N(FragmentManager fragmentManager, String str) {
        super.N(fragmentManager, str);
    }

    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.r;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
