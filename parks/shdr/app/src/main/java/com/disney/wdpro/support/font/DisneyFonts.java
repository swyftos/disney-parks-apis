package com.disney.wdpro.support.font;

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
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyFonts {
    private DisneyFonts() {
    }

    public static SpannableStringBuilder createSpannableStringBuilder(Context context, List<DisneyFontCustomString> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (DisneyFontCustomString disneyFontCustomString : list) {
            spannableStringBuilder.append((CharSequence) getStyledSpannableString(context, disneyFontCustomString.getText(), disneyFontCustomString.getFontStyle(), disneyFontCustomString.getFontTypeface()));
        }
        return spannableStringBuilder;
    }

    public static Typeface getAvenirBlackTypeface(Context context) {
        return getTypeface(context, R.font.avenir_black);
    }

    public static Typeface getAvenirHeavyTypeface(Context context) {
        return getTypeface(context, R.font.avenir_heavy);
    }

    public static Typeface getAvenirLightTypeface(Context context) {
        return getTypeface(context, R.font.avenir_light);
    }

    public static Typeface getAvenirRomanTypeface(Context context) {
        return getTypeface(context, R.font.avenir_roman);
    }

    public static SpannableString getStyledSpannableString(Context context, String str, int i, Typeface typeface) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{android.R.attr.textSize, android.R.attr.textColor});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new DisneyTypefaceSpan("", typeface), 0, str.length(), 34);
        spannableString.setSpan(new ForegroundColorSpan(color), 0, str.length(), 33);
        spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize), 0, str.length(), 34);
        return spannableString;
    }

    public static Typeface getTypeface(Context context, int i) {
        return ResourcesCompat.getFont(context, i);
    }

    @Deprecated
    public static Typeface getTypeface(Context context, String str) {
        return ResourcesCompat.getFont(context, R.font.avenir_roman);
    }

    public static Spannable removeLinkUnderlines(CharSequence charSequence) {
        return removeLinkUnderlines(charSequence, null, null);
    }

    public static Spannable removeLinkUnderlines(CharSequence charSequence, List<String> list, URLSpanNoUnderline.OnCustomUrlClickListener onCustomUrlClickListener) {
        SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringValueOf.getSpans(0, spannableStringValueOf.length(), URLSpan.class)) {
            int spanStart = spannableStringValueOf.getSpanStart(uRLSpan);
            int spanEnd = spannableStringValueOf.getSpanEnd(uRLSpan);
            spannableStringValueOf.removeSpan(uRLSpan);
            if (list == null || !list.contains(uRLSpan.getURL())) {
                spannableStringValueOf.setSpan(new URLSpanNoUnderline(uRLSpan.getURL()), spanStart, spanEnd, 0);
            } else {
                spannableStringValueOf.setSpan(new URLSpanNoUnderline(uRLSpan.getURL(), onCustomUrlClickListener), spanStart, spanEnd, 0);
            }
        }
        return spannableStringValueOf;
    }

    public static void removeUnderlines(TextView textView) {
        textView.setText(removeLinkUnderlines(textView.getText()));
    }

    public static void removeUnderlines(TextView textView, List<String> list, URLSpanNoUnderline.OnCustomUrlClickListener onCustomUrlClickListener) {
        textView.setText(removeLinkUnderlines(textView.getText(), list, onCustomUrlClickListener));
    }
}
