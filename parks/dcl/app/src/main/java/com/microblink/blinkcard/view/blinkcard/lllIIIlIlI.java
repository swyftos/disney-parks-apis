package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class lllIIIlIlI implements FieldValidator {
    public boolean IlIllIlIIl = false;
    public FieldValidator.ValidationStateListener llIIlIlIIl;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (this.IlIllIlIIl) {
            this.llIIlIlIIl.onValidationStateUpdate(validate(editable.toString()));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.IlIllIlIIl = (i + i2) + i3 > 0;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.FieldValidator
    public final String reformatValue(String str) {
        return str;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.FieldValidator
    public final void registerListener(FieldValidator.ValidationStateListener validationStateListener) {
        this.llIIlIlIIl = validationStateListener;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.FieldValidator
    public final FieldValidationState validate(String str) {
        return (str == null || str.isEmpty()) ? FieldValidationState.REQUIRED_FIELD_MISSING : FieldValidationState.VALID;
    }
}
