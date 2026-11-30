package com.disney.wdpro.apcommerce.util;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TextAppearanceSpan;
import android.widget.TextView;
import com.google.common.base.y;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class PriceUtils {
    private static final float HIDE_CHARACTER_PROPORTION = 0.1f;
    private static final int POINT_CHARACTER_START_POSITION = 1;
    private static final int TWO_DECIMAL_POINTS = 2;
    private static final int ZERO_DECIMAL_POINTS = 0;

    private static Spannable buildPriceSpannable(String str, String str2) {
        SpannableString spannableString = new SpannableString(str);
        if (isPriceString(str, str2)) {
            String[] strArrSplit = str.split(APCommerceConstants.POINT_SPLIT);
            spannableString.setSpan(new RelativeSizeSpan(0.5f), strArrSplit[0].length(), str.length(), 0);
            spannableString.setSpan(new SuperscriptSpan(), strArrSplit[0].length(), str.length(), 0);
        }
        return spannableString;
    }

    public static String getDownPaymentForDisplay(String str) {
        double d = Double.parseDouble(str);
        return d % 1.0d == 0.0d ? String.valueOf((int) d) : String.valueOf(d);
    }

    public static String getTwoDecimalPointPriceString(double d) {
        return new BigDecimal(BigInteger.ZERO).setScale(2, 6).add(new BigDecimal(d)).toString();
    }

    public static String getZeroDecimalPointPriceString(int i) {
        return new BigDecimal(BigInteger.ZERO).setScale(0, 6).add(new BigDecimal(i)).toString();
    }

    public static boolean isPriceString(String str, String str2) {
        return Pattern.compile(str2).matcher(str).matches();
    }

    public static void setPriceSpannable(String str, TextView textView) {
        textView.setText(buildPriceSpannable(str));
    }

    public static void setPriceWithTemplate(String str, String str2, TextView textView, String str3) {
        if (textView == null || y.b(str2)) {
            return;
        }
        setPriceSpannable(str.replace(str3, str2), textView);
    }

    public static void setPriceWithTemplateAndStyledSuffix(String str, String str2, TextView textView, String str3, int i, String str4) {
        if (textView == null || y.b(str2) || y.b(str)) {
            return;
        }
        String strReplace = str.replace(str4, str2);
        SpannableString spannableString = new SpannableString(buildPriceSpannable(strReplace));
        int iIndexOf = strReplace.indexOf(str3);
        if (iIndexOf >= 0) {
            spannableString.setSpan(new TextAppearanceSpan(textView.getContext(), i), iIndexOf, str3.length() + iIndexOf, 33);
        }
        textView.setText(spannableString);
    }

    public static void setPriceSpannable(String str, TextView textView, int i) {
        textView.setText(buildPriceSpannable(str, textView.getContext().getString(i)));
    }

    private static Spannable buildPriceSpannable(String str) {
        SpannableString spannableString = new SpannableString(str);
        String[] strArrSplit = str.split(APCommerceConstants.POINT_SPLIT);
        if (strArrSplit.length > 1 && strArrSplit[1].length() >= 2) {
            int length = strArrSplit[0].length();
            int i = length + 3;
            spannableString.setSpan(new RelativeSizeSpan(0.5f), length, i, 0);
            spannableString.setSpan(new TopAlignSuperscriptSpan(0.75d), length, i, 0);
            spannableString.setSpan(new RelativeSizeSpan(HIDE_CHARACTER_PROPORTION), length, length + 1, 0);
        }
        return spannableString;
    }
}
