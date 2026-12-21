package com.disney.wdpro.support.util;

import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.widget.TextView;
import com.google.common.base.Strings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class StringUtility {
    private StringUtility() {
        throw new IllegalStateException("Utility class");
    }

    public static Spannable linkifyHtml(String description, int linkifyMask) {
        Spanned spannedFromHtml = Html.fromHtml(Strings.nullToEmpty(description).replaceAll("[.][—]", ". —").replace("<li>", "<br/>&#8226;&nbsp;&nbsp;").replace("</li>", ""), 0);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        SpannableString spannableString = new SpannableString(spannedFromHtml);
        Linkify.addLinks(spannableString, linkifyMask);
        for (URLSpan uRLSpan : uRLSpanArr) {
            spannableString.setSpan(uRLSpan, spannedFromHtml.getSpanStart(uRLSpan), spannedFromHtml.getSpanEnd(uRLSpan), 0);
        }
        return spannableString;
    }

    public static void linkifyHtmlToTextView(TextView textView, String description, int linkifyMask) {
        textView.setText(linkifyHtml(description, linkifyMask));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void linkifyHtmlToTextView(TextView textView, String description) {
        linkifyHtmlToTextView(textView, description, 15);
    }
}
