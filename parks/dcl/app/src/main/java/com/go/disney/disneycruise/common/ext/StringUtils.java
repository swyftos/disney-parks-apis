package com.go.disney.disneycruise.common.ext;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.TextAppearanceSpan;
import com.go.disney.disneycruise.util.RichTextTagHandler;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"com/go/disney/disneycruise/common/ext/StringUtils__StringExtensionsKt"}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class StringUtils {
    public static final String addSlashUrlIfNeeded(String str) {
        return StringUtils__StringExtensionsKt.addSlashUrlIfNeeded(str);
    }

    public static final String addWhiteSpaceBetweenLetters(String str) {
        return StringUtils__StringExtensionsKt.addWhiteSpaceBetweenLetters(str);
    }

    public static final String concatOnlyNotNull(Object... objArr) {
        return StringUtils__StringExtensionsKt.concatOnlyNotNull(objArr);
    }

    public static final Spanned fromHtml(String str, RichTextTagHandler richTextTagHandler, OnHyperlinkClickListener onHyperlinkClickListener, TextAppearanceSpan textAppearanceSpan) {
        return StringUtils__StringExtensionsKt.fromHtml(str, richTextTagHandler, onHyperlinkClickListener, textAppearanceSpan);
    }

    public static final SpannableStringBuilder getSpannableParaSpacing(SpannableStringBuilder spannableStringBuilder) {
        return StringUtils__StringExtensionsKt.getSpannableParaSpacing(spannableStringBuilder);
    }

    public static final SpannableStringBuilder getSpannableTimeText(String str) {
        return StringUtils__StringExtensionsKt.getSpannableTimeText(str);
    }

    public static final boolean hasHyperLink(String str) {
        return StringUtils__StringExtensionsKt.hasHyperLink(str);
    }

    public static final boolean isHtmlList(String str) {
        return StringUtils__StringExtensionsKt.isHtmlList(str);
    }

    public static final boolean isNumber(String str) {
        return StringUtils__StringExtensionsKt.isNumber(str);
    }

    public static final boolean isValidUrl(String str) {
        return StringUtils__StringExtensionsKt.isValidUrl(str);
    }

    public static final String removeNewlinesTabsAndDoubleSpaces(String str) {
        return StringUtils__StringExtensionsKt.removeNewlinesTabsAndDoubleSpaces(str);
    }

    public static final String removeNonAlphanumericWithSlashAndSpace(String str) {
        return StringUtils__StringExtensionsKt.removeNonAlphanumericWithSlashAndSpace(str);
    }

    public static final String removeSpaces(String str) {
        return StringUtils__StringExtensionsKt.removeSpaces(str);
    }

    public static final String removeStartSlashUrlIfNeeded(String str) {
        return StringUtils__StringExtensionsKt.removeStartSlashUrlIfNeeded(str);
    }

    public static final String removeWhitespaces(String str) {
        return StringUtils__StringExtensionsKt.removeWhitespaces(str);
    }

    public static final String replaceAmpersand(String str) {
        return StringUtils__StringExtensionsKt.replaceAmpersand(str);
    }

    public static final String replaceSome(String str, List<String> list, String str2) {
        return StringUtils__StringExtensionsKt.replaceSome(str, list, str2);
    }

    public static final String titleWithoutSpecialCharacters(String str) {
        return StringUtils__StringExtensionsKt.titleWithoutSpecialCharacters(str);
    }

    public static final String toHexIcon(String str) {
        return StringUtils__StringExtensionsKt.toHexIcon(str);
    }

    public static final String transformToAnalyticsString(String str) {
        return StringUtils__StringExtensionsKt.transformToAnalyticsString(str);
    }
}
