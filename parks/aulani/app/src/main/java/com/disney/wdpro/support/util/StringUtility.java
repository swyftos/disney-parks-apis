package com.disney.wdpro.support.util;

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
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.R;
import com.google.common.base.Strings;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class StringUtility {
    private StringUtility() {
        throw new IllegalStateException("Utility class");
    }

    public static String getTodayOrTomorrowDate(Date date, Context context, Time time) {
        if (time.isToday(date.getTime())) {
            return context.getString(R.string.today_text);
        }
        Calendar calendar = time.getCalendar();
        calendar.add(5, 1);
        if (time.isSameDay(date, calendar.getTime())) {
            return context.getString(R.string.tomorrow_text);
        }
        return "";
    }

    public static String getTodayOrTomorrowDate(Date date, SimpleDateFormat simpleDateFormat, Context context, Time time) {
        String todayOrTomorrowDate = getTodayOrTomorrowDate(date, context, time);
        return "".equals(todayOrTomorrowDate) ? simpleDateFormat.format(date) : todayOrTomorrowDate;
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

    public static Spannable linkifyHtml(String description) {
        return linkifyHtml(description, 15);
    }

    public static void linkifyHtmlToTextView(TextView textView, String description, int linkifyMask) {
        textView.setText(linkifyHtml(description, linkifyMask));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void linkifyHtmlToTextViewWithColor(TextView textView, String description, int linkifyMask, int color) {
        Spannable spannableLinkifyHtml = linkifyHtml(description, linkifyMask);
        spannableLinkifyHtml.setSpan(new ForegroundColorSpan(color), 0, spannableLinkifyHtml.length(), 33);
        textView.setText(spannableLinkifyHtml);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void linkifyHtmlToTextViewWithColor(TextView textView, String description, int color) {
        linkifyHtmlToTextViewWithColor(textView, description, 15, color);
    }

    public static void linkifyHtmlToTextView(TextView textView, String description) {
        linkifyHtmlToTextView(textView, description, 15);
    }
}
