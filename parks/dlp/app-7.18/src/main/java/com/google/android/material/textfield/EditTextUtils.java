package com.google.android.material.textfield;

import android.widget.EditText;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
abstract class EditTextUtils {
    static boolean isEditable(EditText editText) {
        return editText.getInputType() != 0;
    }
}
