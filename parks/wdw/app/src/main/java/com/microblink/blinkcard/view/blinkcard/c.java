package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements a {
    public a.InterfaceC0165a a;

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final String a(String str) {
        return str;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        oh0.b bVarValidate = validate(editable.toString());
        if (bVarValidate == oh0.b.VALID) {
            this.a.a(bVarValidate);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final void d(a.InterfaceC0165a interfaceC0165a) {
        this.a = interfaceC0165a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final oh0.b validate(String str) {
        int length = str.length();
        if (length == 0) {
            return oh0.b.REQUIRED_FIELD_MISSING;
        }
        return length < 3 ? oh0.b.INVALID_SECURITY_CODE : oh0.b.VALID;
    }
}
