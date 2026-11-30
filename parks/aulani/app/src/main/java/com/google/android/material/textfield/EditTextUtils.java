package com.google.android.material.textfield;

import android.widget.EditText;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
class EditTextUtils {
    private EditTextUtils() {
    }

    static boolean isEditable(EditText editText) {
        return editText.getInputType() != 0;
    }
}
