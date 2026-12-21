package com.microblink.blinkcard.view.blinkcard;

import android.text.TextWatcher;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
interface FieldValidator extends TextWatcher {

    /* JADX INFO: compiled from: line */
    public interface ValidationStateListener {
        void onValidationStateUpdate(FieldValidationState fieldValidationState);
    }

    String reformatValue(String str);

    void registerListener(ValidationStateListener validationStateListener);

    FieldValidationState validate(String str);
}
