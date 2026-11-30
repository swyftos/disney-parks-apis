package com.disney.wdpro.ticketsandpasses.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.webkit.URLUtil;
import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.google.common.base.y;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class TicketsAndPassesStringUtils {
    private static final String INVALID_NEW_LINE = "\\n";
    public static final String VALID_NEW_LINE = "\n";

    public static Spannable createSpannableString(final Context context, String str, String str2, final String str3) {
        String strE = y.e(normalizeNonBreakingSpacesToSpace(str));
        String strE2 = y.e(normalizeNonBreakingSpacesToSpace(str2));
        SpannableString spannableString = new SpannableString(strE);
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                if (URLUtil.isValidUrl(str3) || TicketsAndPassesStringUtils.isDeepLinkValid(str3)) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str3));
                    context.startActivity(intent);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(true);
                textPaint.setColor(context.getResources().getColor(R.color.disney_blue));
            }
        };
        int iIndexOf = strE.indexOf(strE2);
        spannableString.setSpan(clickableSpan, iIndexOf, strE2.length() + iIndexOf, 33);
        return spannableString;
    }

    public static Spanned getTextforHtml(String str) {
        return Html.fromHtml(str, 0);
    }

    public static String getTicketName(Name name) {
        return name != null ? name.getText() : "";
    }

    public static boolean isDeepLinkValid(String str) {
        return Pattern.compile("^(dlr|mdx)://(\\w+)").matcher(str).find();
    }

    public static String normalizeNonBreakingSpacesToSpace(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\ufeff", "").replace((char) 160, ' ').replace((char) 8239, ' ');
    }

    public static String normalizeVisualId(String str) {
        if (y.b(str)) {
            return null;
        }
        return str.replaceAll("[\\-\\s]", "").toUpperCase();
    }

    public static String unescapeStringNewLine(String str) {
        return y.b(str) ? str : str.replace(INVALID_NEW_LINE, VALID_NEW_LINE);
    }

    public static boolean visualIdsMatch(String str, String str2) {
        String strNormalizeVisualId = normalizeVisualId(str);
        return strNormalizeVisualId != null && strNormalizeVisualId.equals(normalizeVisualId(str2));
    }
}
