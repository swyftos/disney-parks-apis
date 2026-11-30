package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class k implements a {
    public a.InterfaceC0058a a;
    public boolean b = false;

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final String a(String str) {
        return str;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (this.b) {
            this.a.a(validate(editable.toString()));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.b = (i + i2) + i3 > 0;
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
        return (str == null || str.isEmpty()) ? ah0.b.REQUIRED_FIELD_MISSING : ah0.b.VALID;
    }
}
