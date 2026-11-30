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

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DisneyFonts {
    private DisneyFonts() {
    }

    @Deprecated
    public static Typeface getTypeface(Context context, String path) {
        return ResourcesCompat.getFont(context, R.font.avenir_roman);
    }

    public static Typeface getTypeface(Context context, int font) {
        return ResourcesCompat.getFont(context, font);
    }

    public static Typeface getAvenirLightTypeface(Context context) {
        return getTypeface(context, R.font.avenir_light);
    }

    public static Typeface getAvenirHeavyTypeface(Context context) {
        return getTypeface(context, R.font.avenir_heavy);
    }

    public static Typeface getAvenirRomanTypeface(Context context) {
        return getTypeface(context, R.font.avenir_roman);
    }

    public static Typeface getAvenirBlackTypeface(Context context) {
        return getTypeface(context, R.font.avenir_black);
    }

    public static Typeface getAvenirMediumTypeface(Context context) {
        return getTypeface(context, R.font.avenir_medium);
    }

    public static Typeface getAvenirNextHeavyTypeface(Context context) {
        return getTypeface(context, R.font.avenir_next_heavy);
    }

    public static Typeface getGermaniaOneTypeface(Context context) {
        return getTypeface(context, R.font.germania_one);
    }

    public static SpannableString getStyledSpannableString(Context context, String text, int styleResId, Typeface typeface) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(styleResId, new int[]{android.R.attr.textSize, android.R.attr.textColor});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new DisneyTypefaceSpan("", typeface), 0, text.length(), 34);
        spannableString.setSpan(new ForegroundColorSpan(color), 0, text.length(), 33);
        spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize), 0, text.length(), 34);
        return spannableString;
    }

    public static SpannableStringBuilder createSpannableStringBuilder(Context context, List<DisneyFontCustomString> disneyFontCustomStringList) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (DisneyFontCustomString disneyFontCustomString : disneyFontCustomStringList) {
            spannableStringBuilder.append((CharSequence) getStyledSpannableString(context, disneyFontCustomString.getText(), disneyFontCustomString.getFontStyle(), disneyFontCustomString.getFontTypeface()));
        }
        return spannableStringBuilder;
    }

    public static void removeUnderlines(TextView textView) {
        textView.setText(removeLinkUnderlines(textView.getText()));
    }

    public static void removeUnderlines(TextView textView, List<String> urls, URLSpanNoUnderline.OnCustomUrlClickListener urlClickListener) {
        textView.setText(removeLinkUnderlines(textView.getText(), urls, urlClickListener));
    }

    public static Spannable removeLinkUnderlines(CharSequence toRemoveUnderlines) {
        return removeLinkUnderlines(toRemoveUnderlines, null, null);
    }

    public static Spannable removeLinkUnderlines(CharSequence toRemoveUnderlines, List<String> urls, URLSpanNoUnderline.OnCustomUrlClickListener urlClickListener) {
        SpannableString spannableStringValueOf = SpannableString.valueOf(toRemoveUnderlines);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringValueOf.getSpans(0, spannableStringValueOf.length(), URLSpan.class)) {
            int spanStart = spannableStringValueOf.getSpanStart(uRLSpan);
            int spanEnd = spannableStringValueOf.getSpanEnd(uRLSpan);
            spannableStringValueOf.removeSpan(uRLSpan);
            if (urls != null && urls.contains(uRLSpan.getURL())) {
                spannableStringValueOf.setSpan(new URLSpanNoUnderline(uRLSpan.getURL(), urlClickListener), spanStart, spanEnd, 0);
            } else {
                spannableStringValueOf.setSpan(new URLSpanNoUnderline(uRLSpan.getURL()), spanStart, spanEnd, 0);
            }
        }
        return spannableStringValueOf;
    }
}
