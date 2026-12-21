package com.go.disney.disneycruise.util;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import com.go.disney.disneycruise.vo.Hyperlink;
import com.go.disney.disneycruise.vo.TextSection;
import com.go.disney.disneycruise.vo.TextWithHyperlink;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.google.common.base.CaseFormat;
import com.google.common.collect.Lists;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Deprecated
public class StringUtils {
    private StringUtils() {
    }

    public static String capitalize(String str) {
        return capitalize(str, " ");
    }

    public static String capitalize(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        for (String str3 : TextUtils.split(str, str2)) {
            if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb = new StringBuilder();
                String strSubstring = str3.trim().substring(0, 1);
                Locale locale = Locale.ROOT;
                sb.append(strSubstring.toUpperCase(locale));
                sb.append(str3.trim().substring(1).toLowerCase(locale));
                arrayList.add(sb.toString());
            }
        }
        return TextUtils.join(str2, arrayList);
    }

    public static String convertToCamelCaseNoSpacing(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, str.replace(" ", "_").toUpperCase());
    }

    public static String convertToCamelCaseWithNewLine(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return convertToCamelCaseNoSpacing(str.replace("\n", " "));
    }

    public static String transformToAnalyticsString(String str) {
        return str.replace("&", "and").replace(".", "").replace(":", "").replace("-", "").replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public static String transformToAValidAnalyticsString(String str) {
        return removeNonAlphanumericExceptSlash(preTransformToAValidAnalyticsString(str));
    }

    public static String transformToAValidAnalyticsStringWithSpace(String str) {
        return removeNonAlphanumericExceptSlashAndSpace(preTransformToAValidAnalyticsString(str));
    }

    private static String preTransformToAValidAnalyticsString(String str) {
        return stripDiacritics(str.replaceAll("[$,!'()+.;@™?\"]+", ""));
    }

    public static String stripDiacritics(String str) {
        return new String(Normalizer.normalize(str, Normalizer.Form.NFKD).replaceAll("[\\p{InCombiningDiacriticalMarks}]+", "").getBytes(StandardCharsets.US_ASCII));
    }

    public static String removeNonAlphanumericExceptSlash(String str) {
        return str.replaceAll("[^a-zA-Z0-9/]", "");
    }

    public static String removeNonAlphanumericExceptSlashAndSpace(String str) {
        return str.replaceAll("[^a-zA-Z0-9/ ]", "");
    }

    public static List<TextSection> splitIntoTextSections(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        for (String str2 : str.split("(\n\r)+|(\r\n)+|(\n)+|(\r)+")) {
            arrayListNewArrayList.add(createTextSection(str2));
        }
        return arrayListNewArrayList;
    }

    public static TextSection createTextSection(String str) {
        TextSection.Type type;
        if (isTitle(str)) {
            type = TextSection.Type.TITLE;
        } else if (isBullet(str)) {
            type = TextSection.Type.BULLET;
        } else {
            type = TextSection.Type.PARAGRAPH;
        }
        return new TextSection(removeMarkers(str), type);
    }

    public static boolean isTitle(String str) {
        return str != null && str.startsWith("'''");
    }

    public static boolean isBullet(String str) {
        if (str != null) {
            return str.startsWith("•") || str.startsWith("* ");
        }
        return false;
    }

    public static String removeMarkers(String str) {
        return str.replace("•", "").replace("* ", "").replace("'''", "").trim();
    }

    public static boolean hasHyperlink(String str) {
        return Pattern.compile("\\[http.*?\\]|\\[dcl:.*?\\]").matcher(str).find();
    }

    public static List<Hyperlink> getHyperlinkList(String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile("\\[http.*?\\]|\\[dcl:.*?\\]").matcher(str);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            String strSubstring = str.substring(iStart, iEnd);
            String[] strArrSplit = strSubstring.trim().split(" ");
            arrayList.add(new Hyperlink(strSubstring.replace(strArrSplit[0], "").replace("]", "").trim(), strArrSplit[0].replace("[", ""), iStart, iEnd));
        }
        return arrayList;
    }

    public static SpannableString parseMarkups(String str, final OnHyperlinkClickListener onHyperlinkClickListener) {
        SpannableString spannableString = new SpannableString(str);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        for (Hyperlink hyperlink : Lists.reverse(getHyperlinkList(str))) {
            String label = hyperlink.getLabel();
            final String link = hyperlink.getLink();
            spannableStringBuilder.replace(hyperlink.getStart(), hyperlink.getEnd(), (CharSequence) label);
            int start = hyperlink.getStart();
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.go.disney.disneycruise.util.StringUtils.1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    OnHyperlinkClickListener onHyperlinkClickListener2 = onHyperlinkClickListener;
                    if (onHyperlinkClickListener2 != null) {
                        onHyperlinkClickListener2.onHyperlinkClicked(link);
                    }
                }
            }, start, label.length() + start, 33);
            spannableString = SpannableString.valueOf(spannableStringBuilder);
        }
        return spannableString;
    }

    public static TextWithHyperlink parseMarkup(String str, OnHyperlinkClickListener onHyperlinkClickListener) {
        StringBuilder sb = new StringBuilder(str);
        List<Hyperlink> hyperlinkList = getHyperlinkList(str);
        Hyperlink hyperlink = !hyperlinkList.isEmpty() ? hyperlinkList.get(0) : null;
        if (hyperlink != null) {
            sb.delete(hyperlink.getStart(), hyperlink.getEnd());
        }
        return new TextWithHyperlink(sb.toString(), hyperlink, onHyperlinkClickListener);
    }

    public static Boolean matchTimePattern(String str) {
        return Boolean.valueOf(Pattern.compile("(1[012]|[1-9]):[0-5][0-9](\\s)?(?i)(am|pm)$").matcher(str).matches() || Pattern.compile("^(1[0-2]|0?[1-9]):([0-5]?[0-9])(\\s)?(?i)(am|pm)$").matcher(str).matches() || Pattern.compile("^(1[0-2]|0?[1-9]):([0-5]?[0-9])(\\s)([0-5]?[0-9])(\\s)?(?i)(am|pm)$").matcher(str).matches() || Pattern.compile("^(1[0-2]|0?[1-9]):([0-5]?[0-9])(\\s)([0-5]?[0-9])$").matcher(str).matches());
    }

    public static String join(List<String> list, String str) {
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(str);
        }
        String string = sb.toString();
        return string.substring(0, string.length() - str.length());
    }
}
