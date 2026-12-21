package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIIIIllll implements TextWatcher {
    public final /* synthetic */ LabeledEditText llIIlIlIIl;

    public lIIIIIllll(LabeledEditText labeledEditText) {
        this.llIIlIlIIl = labeledEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        LabeledEditText labeledEditText = this.llIIlIlIIl;
        LabeledEditText.llIIlIlIIl(labeledEditText, labeledEditText.getCardIssuer());
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
