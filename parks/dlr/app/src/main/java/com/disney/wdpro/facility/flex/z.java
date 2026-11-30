package com.disney.wdpro.facility.flex;

import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.widget.TextView;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class z {
    public static Spannable a(String str) {
        return b(str, 15);
    }

    public static Spannable b(String str, int i) {
        Spanned spannedFromHtml = Html.fromHtml(y.e(str).replaceAll("[.][—]", ". —").replace("<li>", "<br/>&#8226;&nbsp;&nbsp;").replace("</li>", ""), 0);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        SpannableString spannableString = new SpannableString(spannedFromHtml);
        Linkify.addLinks(spannableString, i);
        for (URLSpan uRLSpan : uRLSpanArr) {
            spannableString.setSpan(uRLSpan, spannedFromHtml.getSpanStart(uRLSpan), spannedFromHtml.getSpanEnd(uRLSpan), 0);
        }
        return spannableString;
    }

    public static void c(TextView textView, String str) {
        d(textView, str, 15);
    }

    public static void d(TextView textView, String str, int i) {
        textView.setText(b(str, i));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void e(TextView textView, String str, int i) {
        f(textView, str, 15, i);
    }

    public static void f(TextView textView, String str, int i, int i2) {
        Spannable spannableB = b(str, i);
        spannableB.setSpan(new ForegroundColorSpan(i2), 0, spannableB.length(), 33);
        textView.setText(spannableB);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void g(TextView textView, String str, int i, URLSpanNotifier.a aVar) {
        textView.setText(i(str, i, aVar));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void h(TextView textView, String str, URLSpanNotifier.a aVar) {
        g(textView, str, 15, aVar);
    }

    public static Spannable i(String str, int i, URLSpanNotifier.a aVar) {
        Spanned spannedFromHtml = Html.fromHtml(y.e(str).replaceAll("[.][—]", ". —").replace("<li>", "<br/>&#8226;&nbsp;&nbsp;").replace("</li>", ""), 0);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        SpannableString spannableString = new SpannableString(spannedFromHtml);
        Linkify.addLinks(spannableString, i);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanEnd = spannedFromHtml.getSpanEnd(uRLSpan);
            int spanStart = spannedFromHtml.getSpanStart(uRLSpan);
            URLSpanNotifier uRLSpanNotifier = new URLSpanNotifier(uRLSpan.getURL());
            uRLSpanNotifier.a(aVar);
            spannableString.setSpan(uRLSpanNotifier, spanStart, spanEnd, 0);
        }
        return spannableString;
    }
}
