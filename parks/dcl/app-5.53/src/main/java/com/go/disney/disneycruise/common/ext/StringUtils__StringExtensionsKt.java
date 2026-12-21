package com.go.disney.disneycruise.common.ext;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import android.text.style.URLSpan;
import android.view.View;
import androidx.core.text.HtmlCompat;
import androidx.core.util.PatternsCompat;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.IconUtils;
import com.go.disney.disneycruise.util.RichTextTagHandler;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0002\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\t\u0010\b\u001a1\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\b\u001a3\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0011\u0010\u001c\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u0002\u001a%\u0010 \u001a\u00020\u00002\u0016\u0010\u001f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e0\u001d\"\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!\u001a\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0000¢\u0006\u0004\b#\u0010$\u001a\u0015\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'\u001a'\u0010+\u001a\u00020\u0000*\u00020\u00002\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00000(2\u0006\u0010*\u001a\u00020\u0000¢\u0006\u0004\b+\u0010,\u001a\u0011\u0010-\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b-\u0010\u0002\u001a\u0011\u0010.\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b.\u0010\u0002\u001a\u0011\u0010/\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b/\u0010\u0002\u001a\u0011\u00100\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b0\u0010\b\u001a\u0011\u00101\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b1\u0010\u0002\u001a\u0011\u00102\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b2\u0010\u0002\u001a\u0013\u00103\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b3\u0010\u0002\"\u0014\u00104\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u00105\"\u0014\u00106\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u00105\"\u0014\u00107\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u00105\"\u0014\u00108\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u00105\"\u0014\u00109\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u00105\"\u0014\u0010:\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u00105\"\u0014\u0010;\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u00105\"\u0014\u0010<\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u00105\"\u0014\u0010=\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u00105\"\u0014\u0010>\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u00105\"\u0014\u0010?\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u00105\"\u0014\u0010@\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u00105\"\u0014\u0010A\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u00105\"\u0014\u0010B\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u00105\"\u0014\u0010C\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u00105\"\u0014\u0010E\u001a\u00020D8\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010F\"\u0014\u0010H\u001a\u00020G8\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010I\"\u0014\u0010J\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u00105¨\u0006K"}, d2 = {"", "removeNonAlphanumericWithSlashAndSpace", "(Ljava/lang/String;)Ljava/lang/String;", "removeSpaces", "toHexIcon", "addWhiteSpaceBetweenLetters", "", "hasHyperLink", "(Ljava/lang/String;)Z", "isHtmlList", "Lcom/go/disney/disneycruise/util/RichTextTagHandler;", "richTextTagHandler", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "onHyperlinkClickListener", "Landroid/text/style/TextAppearanceSpan;", "textAppearanceSpan", "Landroid/text/Spanned;", "fromHtml", "(Ljava/lang/String;Lcom/go/disney/disneycruise/util/RichTextTagHandler;Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;Landroid/text/style/TextAppearanceSpan;)Landroid/text/Spanned;", "isValidUrl", "Landroid/text/SpannableStringBuilder;", "strBuilder", "Landroid/text/style/URLSpan;", "span", "", "makeLinkClickable$StringUtils__StringExtensionsKt", "(Landroid/text/SpannableStringBuilder;Landroid/text/style/URLSpan;Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;Landroid/text/style/TextAppearanceSpan;)V", "makeLinkClickable", "titleWithoutSpecialCharacters", "", "", "params", "concatOnlyNotNull", "([Ljava/lang/Object;)Ljava/lang/String;", "message", "getSpannableTimeText", "(Ljava/lang/String;)Landroid/text/SpannableStringBuilder;", "stringBuilder", "getSpannableParaSpacing", "(Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;", "", "oldValues", "newValue", "replaceSome", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "removeNewlinesTabsAndDoubleSpaces", "addSlashUrlIfNeeded", "removeStartSlashUrlIfNeeded", "isNumber", "replaceAmpersand", "removeWhitespaces", "transformToAnalyticsString", "NON_ALPHANUMERICS_CHARACTERS_WITH_SLASH_AND_SPACE", "Ljava/lang/String;", "SPACE", "NOTHING", "ZERO_WIDTH_JOIN", "MARKER_HYPERLINK", "AND", "AMPERSAND", "COLONS", "DOT", "DASH", "REGEX_TIME_SPANNABLE", "NEW_LINE", "TAB", "NEW_LINE_2", "DOUBLE_SPACE", "", "SLASH", "C", "", "ONE_INT", "I", "WHITESPACE", "dcl-commons_release"}, k = 5, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL, xs = "com/go/disney/disneycruise/common/ext/StringUtils")
@Instrumented
@SourceDebugExtension({"SMAP\nStringExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExtensions.kt\ncom/go/disney/disneycruise/common/ext/StringUtils__StringExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,288:1\n1#2:289\n12364#3,2:290\n*S KotlinDebug\n*F\n+ 1 StringExtensions.kt\ncom/go/disney/disneycruise/common/ext/StringUtils__StringExtensionsKt\n*L\n268#1:290,2\n*E\n"})
final /* synthetic */ class StringUtils__StringExtensionsKt {
    public static final String removeNonAlphanumericWithSlashAndSpace(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        new Regex("[^a-zA-Z0-9]|\\s").replace(str, "");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final String removeSpaces(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(str, " ", "", false, 4, (Object) null);
    }

    public static final String toHexIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= 0 || !Character.isLetterOrDigit(str.charAt(0))) {
            return str;
        }
        return Html.fromHtml(IconUtils.INSTANCE.hexToLong("0x" + str), 0).toString();
    }

    public static final String addWhiteSpaceBetweenLetters(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            sb.append(str.charAt(i));
            if (i < str.length() - 1) {
                sb.append(" ");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final boolean hasHyperLink(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Pattern.compile("https://.*?|dcl:/.*?").matcher(str).find();
    }

    public static final boolean isHtmlList(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String string = StringsKt.trimStart(str).toString();
        return StringsKt.startsWith(string, "<ul", true) || StringsKt.startsWith(string, "<ol", true);
    }

    public static final Spanned fromHtml(String str, RichTextTagHandler richTextTagHandler, OnHyperlinkClickListener onHyperlinkClickListener, TextAppearanceSpan textAppearanceSpan) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(richTextTagHandler, "richTextTagHandler");
        if (StringsKt.startsWith(StringsKt.trimStart(str).toString(), "<ul", true) || StringsKt.startsWith(StringsKt.trimStart(str).toString(), "<ol", true)) {
            str2 = "";
        } else {
            str2 = "&zwj;";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(HtmlCompat.fromHtml(new Regex("(?i)</b>").replace(new Regex("(?i)<b>").replace(new Regex("(?i)</i>").replace(new Regex("(?i)<i[^>]*>").replace(new Regex("(?i)</p>").replace(new Regex("(?i)<p[^>]*>").replace(new Regex("(?i)</li>").replace(new Regex("(?i)<li[^>]*>").replace(new Regex("(?i)</ol>").replace(new Regex("(?i)<ol[^>]*>").replace(new Regex("(?i)</ul>").replace(new Regex("(?i)<ul[^>]*>").replace(str2 + str, "<unordered>"), "</unordered>"), "<ordered>"), "</ordered>"), "<listitem>"), "</listitem>"), "<paragraph>"), "</paragraph>"), "<italictext>"), "</italictext>"), "<boldtext>"), "</boldtext>"), 0, (Html.ImageGetter) null, richTextTagHandler));
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
        for (URLSpan uRLSpan : (URLSpan[]) spans) {
            makeLinkClickable$StringUtils__StringExtensionsKt(spannableStringBuilder, uRLSpan, onHyperlinkClickListener, textAppearanceSpan);
        }
        return spannableStringBuilder;
    }

    public static final boolean isValidUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return PatternsCompat.WEB_URL.matcher(str).matches();
    }

    private static final void makeLinkClickable$StringUtils__StringExtensionsKt(SpannableStringBuilder spannableStringBuilder, final URLSpan uRLSpan, final OnHyperlinkClickListener onHyperlinkClickListener, TextAppearanceSpan textAppearanceSpan) {
        int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
        int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
        int spanFlags = spannableStringBuilder.getSpanFlags(uRLSpan);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.go.disney.disneycruise.common.ext.StringUtils__StringExtensionsKt$makeLinkClickable$clickable$1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                OnHyperlinkClickListener onHyperlinkClickListener2 = onHyperlinkClickListener;
                if (onHyperlinkClickListener2 != null) {
                    onHyperlinkClickListener2.onHyperlinkClicked(uRLSpan.getURL());
                }
            }
        }, spanStart, spanEnd, spanFlags);
        if (textAppearanceSpan != null) {
            spannableStringBuilder.setSpan(textAppearanceSpan, spanStart, spanEnd, spanFlags);
        }
        spannableStringBuilder.removeSpan(uRLSpan);
    }

    public static final String titleWithoutSpecialCharacters(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, " ", "", false, 4, (Object) null), "&", "", false, 4, (Object) null), ".", "", false, 4, (Object) null), "-", "", false, 4, (Object) null);
    }

    public static final String concatOnlyNotNull(Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "params");
        return CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(ArraysKt.toList(objArr)), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static final SpannableStringBuilder getSpannableTimeText(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        Matcher matcher = Pattern.compile("([0-9]|0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])\\s*([AaPp][Mm])?\\s*(-?)").matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(new StyleSpan(1), matcher.start(), matcher.end(), 33);
        }
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder getSpannableParaSpacing(SpannableStringBuilder spannableStringBuilder) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "stringBuilder");
        Matcher matcher = Pattern.compile("\n\n").matcher(spannableStringBuilder);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        while (matcher.find()) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(8, true), matcher.start() + 1, matcher.end(), 33);
        }
        return spannableStringBuilder;
    }

    public static final String replaceSome(String str, List<String> list, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(list, "oldValues");
        Intrinsics.checkNotNullParameter(str2, "newValue");
        Iterator<String> it = list.iterator();
        String strReplace$default = str;
        while (it.hasNext()) {
            strReplace$default = StringsKt.replace$default(str, it.next(), str2, false, 4, (Object) null);
        }
        return strReplace$default;
    }

    public static final String removeNewlinesTabsAndDoubleSpaces(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringUtils.replaceSome(str, CollectionsKt.listOf(new String[]{"\\n", "\\t", "\\r", "  "}), "");
    }

    public static final String addSlashUrlIfNeeded(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.last(str) == '/') {
            return str;
        }
        return str + '/';
    }

    public static final String removeStartSlashUrlIfNeeded(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.first(str) == '/' ? StringsKt.drop(str, 1) : str;
    }

    public static final boolean isNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.toIntOrNull(str) != null;
    }

    public static final String replaceAmpersand(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(str, "&", "and", false, 4, (Object) null);
    }

    public static final String removeWhitespaces(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("\\s").replace(str, "");
    }

    public static final String transformToAnalyticsString(String str) {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        String strReplace$default4;
        String strReplace$default5;
        if (str == null || (strReplace$default = StringsKt.replace$default(str, "&", "and", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, ".", "", false, 4, (Object) null)) == null || (strReplace$default3 = StringsKt.replace$default(strReplace$default2, ":", "", false, 4, (Object) null)) == null || (strReplace$default4 = StringsKt.replace$default(strReplace$default3, "-", "", false, 4, (Object) null)) == null || (strReplace$default5 = StringsKt.replace$default(strReplace$default4, " ", "", false, 4, (Object) null)) == null) {
            return "";
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strReplace$default5.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase != null ? lowerCase : "";
    }
}
