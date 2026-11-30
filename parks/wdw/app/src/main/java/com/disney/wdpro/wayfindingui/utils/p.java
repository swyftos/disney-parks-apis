package com.disney.wdpro.wayfindingui.utils;

import android.text.Html;
import android.text.Spanned;
import android.widget.EditText;

/* JADX INFO: loaded from: classes30.dex */
public class p {
    public static Spanned a(String str, int i) {
        return Html.fromHtml("<font color='" + i + "'>" + str + "</font>");
    }

    public static String b(EditText editText) {
        return (editText == null || editText.getText() == null) ? "" : editText.getText().toString().trim();
    }
}
