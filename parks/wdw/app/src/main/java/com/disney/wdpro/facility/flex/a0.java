package com.disney.wdpro.facility.flex;

import android.content.Context;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.commons.x;
import com.google.common.base.y;
import h80.l;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes12.dex */
public class a0 {
    public static String a(Date date, Context context, x xVar) {
        if (xVar.L(date.getTime())) {
            return m.a(context.getString(l.today_text));
        }
        Calendar calendarI = xVar.i();
        calendarI.add(5, 1);
        return xVar.K(date, calendarI.getTime()) ? m.a(context.getString(l.tomorrow_text)) : "";
    }

    public static String b(Date date, SimpleDateFormat simpleDateFormat, Context context, x xVar) {
        String strA = a(date, context, xVar);
        return "".equals(strA) ? simpleDateFormat.format(date) : strA;
    }

    public static Spannable c(String str) {
        return d(str, 15);
    }

    public static Spannable d(String str, int i) {
        Spanned spannedFromHtml = Html.fromHtml(y.e(str).replaceAll("[.][—]", ". —").replace("<li>", "<br/>&#8226;&nbsp;&nbsp;").replace("</li>", ""), 0);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        SpannableString spannableString = new SpannableString(spannedFromHtml);
        Linkify.addLinks(spannableString, i);
        for (URLSpan uRLSpan : uRLSpanArr) {
            spannableString.setSpan(uRLSpan, spannedFromHtml.getSpanStart(uRLSpan), spannedFromHtml.getSpanEnd(uRLSpan), 0);
        }
        return spannableString;
    }

    public static void e(TextView textView, String str) {
        f(textView, str, 15);
    }

    public static void f(TextView textView, String str, int i) {
        textView.setText(d(str, i));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void g(TextView textView, String str, int i) {
        h(textView, str, 15, i);
    }

    public static void h(TextView textView, String str, int i, int i2) {
        Spannable spannableD = d(str, i);
        spannableD.setSpan(new ForegroundColorSpan(i2), 0, spannableD.length(), 33);
        textView.setText(spannableD);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void i(TextView textView, String str, int i, URLSpanNotifier.a aVar) {
        textView.setText(k(str, i, aVar));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void j(TextView textView, String str, URLSpanNotifier.a aVar) {
        i(textView, str, 15, aVar);
    }

    public static Spannable k(String str, int i, URLSpanNotifier.a aVar) {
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
