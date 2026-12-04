package com.google.android.material.textfield;

import android.widget.EditText;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
abstract class EditTextUtils {
    static boolean isEditable(EditText editText) {
        return editText.getInputType() != 0;
    }
}
