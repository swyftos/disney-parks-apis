package com.disney.wdpro.ticketcommerce.util.prices;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.SuperscriptSpan;
import android.widget.TextView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.util.FontSpan;
import com.disney.wdpro.ticketcommerce.util.SuperscriptSpanAdjuster;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes28.dex */
public final class PriceUtils {
    private static final double DECIMALS_SPAN_RATIO = 0.2d;
    public static final String EMPTY_STRING = "";
    public static final String PLUS_SIGN = "+";
    public static final String POINT_SPLIT = "\\.";
    public static final String RADIX_POINT = ".";

    private PriceUtils() {
    }

    private static Spannable buildPriceSpannable(Typeface typeface, String str, String str2) {
        SpannableString spannableString = new SpannableString(str);
        if (isPriceString(str, str2)) {
            String[] strArrSplit = str.split(POINT_SPLIT);
            spannableString.setSpan(new SuperscriptSpan(), strArrSplit[0].length(), strArrSplit[0].length() + 3, 33);
            spannableString.setSpan(new RelativeSizeSpan(0.4f), strArrSplit[0].length(), strArrSplit[0].length() + 3, 33);
            spannableString.setSpan(new FontSpan(typeface), strArrSplit[0].length(), strArrSplit[0].length() + 3, 33);
        }
        return spannableString;
    }

    public static BigDecimal ceileIntFromBigDecimal(BigDecimal bigDecimal) {
        return bigDecimal != null ? bigDecimal.setScale(0, RoundingMode.CEILING) : BigDecimal.ZERO;
    }

    public static SpannableString createPriceValueSpannable(String str, int i) {
        SpannableString spannableString = new SpannableString(str.replace(RADIX_POINT, ""));
        spannableString.setSpan(new AbsoluteSizeSpan(i), 0, 1, 0);
        spannableString.setSpan(new SuperscriptSpan(), 0, 1, 0);
        spannableString.setSpan(new AbsoluteSizeSpan(i), spannableString.length() - 2, spannableString.length(), 0);
        spannableString.setSpan(new SuperscriptSpan(), spannableString.length() - 2, spannableString.length(), 0);
        spannableString.setSpan(new SuperscriptSpanAdjuster(DECIMALS_SPAN_RATIO), spannableString.length() - 2, spannableString.length(), 0);
        return spannableString;
    }

    public static SpannableString createSalesPriceValueSpannable(String str, int i) {
        SpannableString spannableString = new SpannableString(str.replace(RADIX_POINT, ""));
        spannableString.setSpan(new AbsoluteSizeSpan(i), 0, 1, 0);
        spannableString.setSpan(new SuperscriptSpan(), 0, 1, 0);
        spannableString.setSpan(new SuperscriptSpanAdjuster(DECIMALS_SPAN_RATIO), 0, 1, 0);
        spannableString.setSpan(new AbsoluteSizeSpan(i), spannableString.length() - 2, spannableString.length(), 0);
        spannableString.setSpan(new SuperscriptSpan(), spannableString.length() - 2, spannableString.length(), 0);
        spannableString.setSpan(new SuperscriptSpanAdjuster(DECIMALS_SPAN_RATIO), spannableString.length() - 2, spannableString.length(), 0);
        return spannableString;
    }

    private static String formatBigDecimal(BigDecimal bigDecimal) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.setMaximumFractionDigits(2);
        numberInstance.setMinimumFractionDigits(2);
        return numberInstance.format(bigDecimal);
    }

    public static String formatCurrency(BigDecimal bigDecimal, Locale locale) {
        return bigDecimal == null ? "" : NumberFormat.getCurrencyInstance(locale).format(bigDecimal);
    }

    public static String formatCurrencyWithoutDecimals(BigDecimal bigDecimal, Locale locale) {
        if (bigDecimal == null) {
            return "";
        }
        BigDecimal bigDecimalCeileIntFromBigDecimal = ceileIntFromBigDecimal(bigDecimal);
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        currencyInstance.setGroupingUsed(false);
        currencyInstance.setParseIntegerOnly(true);
        currencyInstance.setMaximumFractionDigits(0);
        return currencyInstance.format(bigDecimalCeileIntFromBigDecimal);
    }

    public static String formatCurrencyWithoutDecimalsAndPlusSign(BigDecimal bigDecimal, Locale locale) {
        return formatCurrencyWithoutDecimals(bigDecimal, locale) + "+";
    }

    public static String formatPriceAddComma(String str) {
        Matcher matcher = Pattern.compile("[\\d,.]+").matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, formatBigDecimal(new BigDecimal(matcher.group().replace(",", ""))));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static boolean isPriceString(String str, String str2) {
        return Pattern.compile(str2).matcher(str).matches();
    }

    public static BigDecimal roundOffBigDecimalToTwoDecimalPlaces(BigDecimal bigDecimal) {
        return bigDecimal != null ? bigDecimal.setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
    }

    public static void setPriceSpannable(Typeface typeface, String str, TextView textView) {
        textView.setText(buildPriceSpannable(typeface, str, textView.getContext().getString(R.string.ticket_sales_price_regex)));
    }
}
