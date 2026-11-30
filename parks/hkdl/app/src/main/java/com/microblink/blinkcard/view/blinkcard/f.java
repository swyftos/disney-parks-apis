package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class f implements TextWatcher {
    public final /* synthetic */ LabeledEditText a;

    public f(LabeledEditText labeledEditText) {
        this.a = labeledEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        LabeledEditText labeledEditText = this.a;
        LabeledEditText.n(labeledEditText, labeledEditText.getCardIssuer());
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
