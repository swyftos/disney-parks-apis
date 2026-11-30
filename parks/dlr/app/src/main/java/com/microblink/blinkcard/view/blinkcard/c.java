package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class c implements a {
    public a.InterfaceC0076a a;

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final String a(String str) {
        return str;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        gg0.b bVarValidate = validate(editable.toString());
        if (bVarValidate == gg0.b.VALID) {
            this.a.a(bVarValidate);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final void d(a.InterfaceC0076a interfaceC0076a) {
        this.a = interfaceC0076a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final gg0.b validate(String str) {
        int length = str.length();
        if (length == 0) {
            return gg0.b.REQUIRED_FIELD_MISSING;
        }
        return length < 3 ? gg0.b.INVALID_SECURITY_CODE : gg0.b.VALID;
    }
}
