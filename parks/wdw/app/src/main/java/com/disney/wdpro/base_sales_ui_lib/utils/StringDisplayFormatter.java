package com.disney.wdpro.base_sales_ui_lib.utils;

import android.text.Html;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.ticket_sales_base_lib.utils.StringUtils;
import com.google.common.base.s;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes34.dex */
public final class StringDisplayFormatter {
    private StringDisplayFormatter() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static String buildTermsAndConditionsPolicyStringContentDescription(CharSequence charSequence) {
        Matcher matcher = Pattern.compile("(?i)\\d{5}([ \\-]\\d{4})?(?i)", 2).matcher(charSequence);
        while (matcher.find()) {
            charSequence = charSequence.toString().replace(matcher.group(), matcher.group().replace(matcher.group(), StringUtils.separate(matcher.group(), TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE)));
        }
        return charSequence.toString();
    }

    public static CharSequence parseHtmlString(String str) {
        s.t(str, "Html String source cannot be null.");
        return Html.fromHtml(ListTagHandler.customizeHTMLTags(str), 0, null, new ListTagHandler());
    }
}
