package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c implements a {
    public a.InterfaceC0058a a;

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final String a(String str) {
        return str;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ah0.b bVarValidate = validate(editable.toString());
        if (bVarValidate == ah0.b.VALID) {
            this.a.a(bVarValidate);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final void c(a.InterfaceC0058a interfaceC0058a) {
        this.a = interfaceC0058a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final ah0.b validate(String str) {
        int length = str.length();
        if (length == 0) {
            return ah0.b.REQUIRED_FIELD_MISSING;
        }
        return length < 3 ? ah0.b.INVALID_SECURITY_CODE : ah0.b.VALID;
    }
}
