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
import h70.f;
import java.util.List;
import l4.h;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class a {
    public static SpannableStringBuilder a(Context context, List<s70.a> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (s70.a aVar : list) {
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
        return h(context, f.twdc_font_black_900);
    }

    public static Typeface d(Context context) {
        return h(context, f.twdc_font_heavy);
    }

    public static Typeface e(Context context) {
        return h(context, f.twdc_font_light);
    }

    public static Typeface f(Context context) {
        return h(context, f.twdc_font_medium);
    }

    public static Typeface g(Context context) {
        return h(context, f.twdc_font_roman);
    }

    public static Typeface h(Context context, int i) {
        return h.h(context, i);
    }

    public static Spannable i(CharSequence charSequence) {
        return j(charSequence, null, null);
    }

    public static Spannable j(CharSequence charSequence, List<String> list, URLSpanNoUnderline.a aVar) {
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

    public static void k(TextView textView) {
        textView.setText(i(textView.getText()));
    }
}
