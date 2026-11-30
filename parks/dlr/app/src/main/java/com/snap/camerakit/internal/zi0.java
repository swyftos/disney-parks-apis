package com.snap.camerakit.internal;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zi0 implements TextWatcher {
    public final /* synthetic */ hi1 a;

    public zi0(hi1 hi1Var) {
        this.a = hi1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        no noVar;
        hi1 hi1Var = this.a;
        String strValueOf = String.valueOf(editable);
        int selectionStart = this.a.b.getSelectionStart();
        int selectionEnd = this.a.b.getSelectionEnd();
        if (hi1Var.d && (noVar = hi1Var.e) != null) {
            noVar.b(new w35(strValueOf, selectionStart, selectionEnd, false, true));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
