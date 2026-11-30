package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class n extends androidx.fragment.app.l {
    public n() {
    }

    @Override // androidx.fragment.app.l
    public Dialog onCreateDialog(Bundle bundle) {
        return new m(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.l
    public void setupDialog(Dialog dialog, int i6) {
        if (!(dialog instanceof m)) {
            super.setupDialog(dialog, i6);
            return;
        }
        m mVar = (m) dialog;
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        mVar.m(1);
    }

    public n(int i6) {
        super(i6);
    }
}
