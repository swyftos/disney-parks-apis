package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardUtils;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIIlllll implements FieldValidator {
    public FieldValidator.ValidationStateListener llIIlIlIIl;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        FieldValidationState fieldValidationStateValidate = validate(editable.toString());
        if (fieldValidationStateValidate == FieldValidationState.VALID) {
            this.llIIlIlIIl.onValidationStateUpdate(fieldValidationStateValidate);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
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
        return BlinkCardUtils.isValidIban(str) ? FieldValidationState.VALID : FieldValidationState.INVALID_IBAN;
    }
}
