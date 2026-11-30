package com.disney.wdpro.commercecheckout.ui.utils;

import android.text.Html;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.google.common.base.s;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class StringDisplayFormatter {
    private StringDisplayFormatter() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static String buildTermsAndConditionsPolicyStringContentDescription(CharSequence charSequence) {
        Matcher matcher = Pattern.compile("(?i)\\d{5}([ \\-]\\d{4})?(?i)", 2).matcher(charSequence);
        while (matcher.find()) {
            charSequence = charSequence.toString().replace(matcher.group(), matcher.group().replace(matcher.group(), StringUtils.separate(matcher.group(), " ")));
        }
        return charSequence.toString();
    }

    public static CharSequence parseHtmlString(String str) {
        s.t(str, "Html String source cannot be null.");
        return Html.fromHtml(str, 0, null, new ListTagHandler());
    }

    public static String unescapeUnicode(String str) {
        if (str == null) {
            return "";
        }
        Matcher matcher = Pattern.compile("\\\\u([0-9a-fA-F]{4})").matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(String.valueOf((char) Integer.parseInt(matcher.group(1), 16))));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }
}
