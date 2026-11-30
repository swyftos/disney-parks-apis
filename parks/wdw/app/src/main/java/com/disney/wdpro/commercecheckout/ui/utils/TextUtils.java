package com.disney.wdpro.commercecheckout.ui.utils;

import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes35.dex */
public final class TextUtils {
    private static final String EMPTY_STRING = "";

    private TextUtils() {
    }

    public static String addBaseUrlToLink(String str, String str2) {
        if (y.b(str) || str.startsWith(AdmissionOverviewConstants.HTTP) || StringUtils.isDeepLinkValid(str)) {
            return str;
        }
        return str2 + str;
    }

    public static Spannable createClickableSpannableFromHtml(String str, int i, int i2, ClickableSpan clickableSpan) {
        if (str == null) {
            str = "";
        }
        SpannableString spannableString = new SpannableString(createSpannedFromHtml(str));
        spannableString.setSpan(clickableSpan, i, i2, 33);
        return spannableString;
    }

    public static Spanned createSpannedFromHtml(String str) {
        if (str == null) {
            str = "";
        }
        return Html.fromHtml(str, 63);
    }

    public static String formatWithoutHtml(String str) {
        return Html.fromHtml(str).toString();
    }

    public static Spanned createSpannedFromHtml(String str, Html.TagHandler tagHandler) {
        if (str == null) {
            str = "";
        }
        return Html.fromHtml(str, 63, null, tagHandler);
    }
}
