package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;

/* JADX INFO: compiled from: AppCompatDialogFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class p extends DialogInterfaceOnCancelListenerC2316o {
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle bundle) {
        return new o(getContext(), A());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public void K(Dialog dialog, int i10) {
        if (!(dialog instanceof o)) {
            super.K(dialog, i10);
            return;
        }
        o oVar = (o) dialog;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        oVar.h(1);
    }
}
