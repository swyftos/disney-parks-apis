package com.microblink.blinkcard.secured;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public abstract class IlllIIlIIl {
    public static void llIIlIlIIl(Context context) {
        ((InputMethodManager) context.getSystemService("input_method")).toggleSoftInput(2, 1);
    }

    public static void llIIlIlIIl(AppCompatEditText appCompatEditText) {
        ((InputMethodManager) appCompatEditText.getContext().getSystemService("input_method")).hideSoftInputFromWindow(appCompatEditText.getWindowToken(), 0);
    }
}
