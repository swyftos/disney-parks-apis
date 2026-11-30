package com.disney.wdpro.secommerce.util;

import android.net.Uri;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class TextUtils {
    public static String appendWithSeparator(String str) {
        return str + SpecialEventCommerceConstants.COMMA_SPACE_SEPARATOR;
    }

    public static Spannable createLinkifySpannableFromString(String str) {
        Spanned spannedCreateSpannedFromHtml = createSpannedFromHtml(str);
        SpannableString spannableString = new SpannableString(spannedCreateSpannedFromHtml);
        Linkify.addLinks(spannableString, 15);
        for (URLSpan uRLSpan : (URLSpan[]) spannedCreateSpannedFromHtml.getSpans(0, spannedCreateSpannedFromHtml.length(), URLSpan.class)) {
            spannableString.setSpan(uRLSpan, spannedCreateSpannedFromHtml.getSpanStart(uRLSpan), spannedCreateSpannedFromHtml.getSpanEnd(uRLSpan), 0);
        }
        return spannableString;
    }

    public static SpannableString createPriceValueSpannable(String str, BigDecimal bigDecimal, int i) {
        int iIntValue = bigDecimal.intValue();
        SpannableString spannableString = new SpannableString(String.format(str, Integer.valueOf(iIntValue), Integer.valueOf(bigDecimal.subtract(BigDecimal.valueOf(iIntValue), new MathContext(2)).multiply(BigDecimal.valueOf(100L)).intValue())));
        spannableString.setSpan(new AbsoluteSizeSpan(i), 0, 1, 0);
        spannableString.setSpan(new SuperscriptSpan(), 0, 1, 0);
        spannableString.setSpan(new AbsoluteSizeSpan(i), spannableString.length() - 2, spannableString.length(), 0);
        spannableString.setSpan(new SuperscriptSpan(), spannableString.length() - 2, spannableString.length(), 0);
        spannableString.setSpan(new SuperscriptSpanAdjuster(0.10000000149011612d), 0, 1, 0);
        spannableString.setSpan(new SuperscriptSpanAdjuster(0.17000000178813934d), spannableString.length() - 2, spannableString.length(), 0);
        return spannableString;
    }

    public static Spanned createSpannedFromHtml(String str) {
        if (str == null) {
            str = "";
        }
        return Html.fromHtml(str, 0);
    }

    public static String formatWithoutHtml(String str) {
        return Html.fromHtml(str, 63).toString();
    }

    public static String getAcronym(String str) {
        return removeSpecialCharacter(str.replace(SpecialEventCommerceConstants.DASH, SpecialEventCommerceConstants.WHITESPACE)).replaceAll(SpecialEventCommerceConstants.REGEX_GET_ACRONYM, "").toUpperCase();
    }

    public static String getDeepLinkScheme(DisneyThemePark disneyThemePark) {
        return disneyThemePark.getDisneyStoreId().equalsIgnoreCase(DisneyThemePark.WDW.toString()) ? SpecialEventCommerceConstants.DEEP_LINK_URL_MDX : disneyThemePark.getDisneyStoreId();
    }

    public static Uri getFinderPathUri(DisneyThemePark disneyThemePark, String str) {
        String disneyStoreId = disneyThemePark.getDisneyStoreId();
        if (disneyStoreId.equalsIgnoreCase(DisneyThemePark.WDW.toString())) {
            disneyStoreId = SpecialEventCommerceConstants.DEEP_LINK_URL_MDX;
        }
        return Uri.parse(String.format(SpecialEventCommerceConstants.DEEP_LINK_URL, disneyStoreId, str));
    }

    public static String removeSpecialCharacter(String str) {
        return str.replaceAll(SpecialEventCommerceConstants.REGEX_IGNORE_SPECIAL_CHARACTER, "");
    }

    public static String[] stringSplitter(String str, String str2) {
        return str.split(str2, -1);
    }

    public static String appendWithSeparator(List<String> list, String str) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : list) {
            if (sb.length() != 0) {
                sb.append(str);
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    public static Spannable createLinkifySpannableFromString(Spanned spanned) {
        SpannableString spannableString = new SpannableString(spanned);
        Linkify.addLinks(spannableString, 15);
        for (URLSpan uRLSpan : (URLSpan[]) spanned.getSpans(0, spanned.length(), URLSpan.class)) {
            spannableString.setSpan(uRLSpan, spanned.getSpanStart(uRLSpan), spanned.getSpanEnd(uRLSpan), 0);
        }
        return spannableString;
    }
}
