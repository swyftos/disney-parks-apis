package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o;

/* JADX INFO: compiled from: AppCompatDialogFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class p extends DialogInterfaceOnCancelListenerC0843o {
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o
    public Dialog C(Bundle bundle) {
        return new o(getContext(), B());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o
    public void M(Dialog dialog, int i5) {
        if (!(dialog instanceof o)) {
            super.M(dialog, i5);
            return;
        }
        o oVar = (o) dialog;
        if (i5 != 1 && i5 != 2) {
            if (i5 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        oVar.h(1);
    }
}
