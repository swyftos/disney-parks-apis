package com.disney.wdpro.support.font;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.widget.TextView;
import h4.h;
import j70.f;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class a {
    public static SpannableStringBuilder a(Context context, List<f80.a> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (f80.a aVar : list) {
            spannableStringBuilder.append((CharSequence) b(context, aVar.c(), aVar.a(), aVar.b()));
        }
        return spannableStringBuilder;
    }

    public static SpannableString b(Context context, String str, int i, Typeface typeface) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{R.attr.textSize, R.attr.textColor});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new DisneyTypefaceSpan("", typeface), 0, str.length(), 34);
        spannableString.setSpan(new ForegroundColorSpan(color), 0, str.length(), 33);
        spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize), 0, str.length(), 34);
        return spannableString;
    }

    public static Typeface c(Context context) {
        return f(context, f.twdc_font_heavy);
    }

    public static Typeface d(Context context) {
        return f(context, f.twdc_font_light);
    }

    public static Typeface e(Context context) {
        return f(context, f.twdc_font_roman);
    }

    public static Typeface f(Context context, int i) {
        return h.h(context, i);
    }

    public static Spannable g(CharSequence charSequence) {
        return h(charSequence, null, null);
    }

    public static Spannable h(CharSequence charSequence, List<String> list, URLSpanNoUnderline.a aVar) {
        SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringValueOf.getSpans(0, spannableStringValueOf.length(), URLSpan.class)) {
            int spanStart = spannableStringValueOf.getSpanStart(uRLSpan);
            int spanEnd = spannableStringValueOf.getSpanEnd(uRLSpan);
            spannableStringValueOf.removeSpan(uRLSpan);
            if (list == null || !list.contains(uRLSpan.getURL())) {
                spannableStringValueOf.setSpan(new URLSpanNoUnderline(uRLSpan.getURL()), spanStart, spanEnd, 0);
            } else {
                spannableStringValueOf.setSpan(new URLSpanNoUnderline(uRLSpan.getURL(), aVar), spanStart, spanEnd, 0);
            }
        }
        return spannableStringValueOf;
    }

    public static void i(TextView textView) {
        textView.setText(g(textView.getText()));
    }
}
