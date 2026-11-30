package com.disney.wdpro.base_sales_ui_lib.utils;

import android.text.Spannable;
import android.text.TextPaint;
import android.text.style.URLSpan;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class URLSpanNoUnderline extends URLSpan {
    public URLSpanNoUnderline(String str) {
        super(str);
    }

    public static Spannable replaceURLSpans(Spannable spannable) {
        if (spannable != null) {
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                spannable.setSpan(new URLSpanNoUnderline(uRLSpan.getURL()), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 0);
                spannable.removeSpan(uRLSpan);
            }
        }
        return spannable;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
