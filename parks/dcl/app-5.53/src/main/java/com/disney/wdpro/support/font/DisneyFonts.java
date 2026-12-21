package com.disney.wdpro.support.font;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R$font;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DisneyFonts {
    private DisneyFonts() {
    }

    public static Typeface getTypeface(Context context, int font) {
        return ResourcesCompat.getFont(context, font);
    }

    public static Typeface getTWDCFontLightTypeface(Context context) {
        return getTypeface(context, R$font.twdc_font_light);
    }

    public static Typeface getTWDCFontHeavyTypeface(Context context) {
        return getTypeface(context, R$font.twdc_font_heavy);
    }

    public static Typeface getTWDCFontRomanTypeface(Context context) {
        return getTypeface(context, R$font.twdc_font_roman);
    }

    public static void removeUnderlines(TextView textView) {
        textView.setText(removeLinkUnderlines(textView.getText()));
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
