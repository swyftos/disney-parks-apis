package com.microblink.blinkcard.view.blinkcard;

import android.text.TextWatcher;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
interface FieldValidator extends TextWatcher {

    /* JADX INFO: compiled from: line */
    public interface ValidationStateListener {
        void onValidationStateUpdate(FieldValidationState fieldValidationState);
    }

    String reformatValue(String str);

    void registerListener(ValidationStateListener validationStateListener);

    FieldValidationState validate(String str);
}
