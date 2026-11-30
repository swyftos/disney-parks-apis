package cx.ujet.android.markdown;

import android.text.Spanned;
import android.util.Patterns;
import androidx.core.text.HtmlCompat;
import com.adobe.marketing.mobile.internal.CoreConstants;
import cx.ujet.android.markdown.tags.ListTagHandler;
import cx.ujet.android.markdown.types.Bold;
import cx.ujet.android.markdown.types.Bullets;
import cx.ujet.android.markdown.types.Italics;
import cx.ujet.android.markdown.types.LineBreak;
import cx.ujet.android.markdown.types.Link;
import cx.ujet.android.markdown.types.Lists;
import cx.ujet.android.markdown.types.Numbered;
import cx.ujet.android.markdown.types.Underline;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UjetMarkdown.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0013\u0010\t\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0006J7\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0006JK\u0010\u001d\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b#\u0010\u0006R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcx/ujet/android/markdown/UjetMarkdown;", "", "<init>", "()V", "", "trimMarkdownText", "(Ljava/lang/String;)Ljava/lang/String;", "parsePhoneNumber", "parseRegularNumbers", "applyPhoneNumberFormat", "text", "firstGroupContent", "", "isNumberedOrBulletedList", "Lkotlin/text/Regex;", "nestedListVerificationRegex", "getTextWithIndentation", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/text/Regex;)Ljava/lang/String;", "openReplacement", "closeReplacement", "getTextWithMixedListContent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "markdown", "parse", "needle", "", "captureGroup", "findAndReplace$markdown_release", "(Ljava/lang/String;Lkotlin/text/Regex;Ljava/lang/String;Ljava/lang/String;IZLkotlin/text/Regex;)Ljava/lang/String;", "findAndReplace", "content", "isTextCentered", "Landroid/text/Spanned;", "getHtmlConvertedString", "(Ljava/lang/String;Z)Landroid/text/Spanned;", "normalizeNumberWithEscapedDot", "", "centerPositionAdditionalWidth", CoreConstants.Wrapper.Type.FLUTTER, "getCenterPositionAdditionalWidth", "()F", "setCenterPositionAdditionalWidth", "(F)V", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UjetMarkdown {
    public static final UjetMarkdown INSTANCE = new UjetMarkdown();
    private static float centerPositionAdditionalWidth;

    private UjetMarkdown() {
    }

    public final float getCenterPositionAdditionalWidth() {
        return centerPositionAdditionalWidth;
    }

    public final void setCenterPositionAdditionalWidth(float f) {
        centerPositionAdditionalWidth = f;
    }

    public final String parse(String markdown) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        try {
            Lists lists = Lists.INSTANCE;
            Numbered numbered = Numbered.INSTANCE;
            Bullets bullets = Bullets.INSTANCE;
            return applyPhoneNumberFormat(lists.applyCustomListFormat$markdown_release(numbered.addWrappingNumberedListHtml$markdown_release(bullets.addWrappingBulletListHtml$markdown_release(lists.adjustListLineBreaks$markdown_release(LineBreak.INSTANCE.parseLineBreaks$markdown_release(bullets.parseBullets$markdown_release(Italics.INSTANCE.parseItalics$markdown_release(Underline.INSTANCE.parseUnderlines$markdown_release(numbered.parseNumberedLists$markdown_release(Bold.INSTANCE.parseBold$markdown_release(Link.INSTANCE.parseLinks$markdown_release(parseRegularNumbers(parsePhoneNumber(trimMarkdownText(markdown)))))))))))))));
        } catch (Exception e) {
            e.printStackTrace();
            return markdown;
        }
    }

    public static /* synthetic */ String findAndReplace$markdown_release$default(UjetMarkdown ujetMarkdown, String str, Regex regex, String str2, String str3, int i, boolean z, Regex regex2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 2;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            z = false;
        }
        return ujetMarkdown.findAndReplace$markdown_release(str, regex, str2, str3, i3, z, (i2 & 32) != 0 ? null : regex2);
    }

    public final String findAndReplace$markdown_release(String str, Regex needle, final String openReplacement, final String closeReplacement, int i, final boolean z, final Regex regex) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(needle, "needle");
        Intrinsics.checkNotNullParameter(openReplacement, "openReplacement");
        Intrinsics.checkNotNullParameter(closeReplacement, "closeReplacement");
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        return needle.replace(str, new Function1<MatchResult, CharSequence>() { // from class: cx.ujet.android.markdown.UjetMarkdown$findAndReplace$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                int size = it.getGroups().size();
                Ref.IntRef intRef2 = intRef;
                if (intRef2.element >= size) {
                    intRef2.element = size - 1;
                }
                MatchGroup matchGroup = it.getGroups().get(intRef.element);
                String value = matchGroup != null ? matchGroup.getValue() : null;
                String str2 = openReplacement + value + closeReplacement;
                if (size < 2) {
                    return str2;
                }
                MatchGroup matchGroup2 = it.getGroups().get(1);
                String value2 = matchGroup2 != null ? matchGroup2.getValue() : null;
                UjetMarkdown ujetMarkdown = UjetMarkdown.INSTANCE;
                return ujetMarkdown.getTextWithMixedListContent(ujetMarkdown.getTextWithIndentation(value, value2, z, regex), openReplacement, closeReplacement);
            }
        });
    }

    public final Spanned getHtmlConvertedString(String content, boolean isTextCentered) {
        Intrinsics.checkNotNullParameter(content, "content");
        Regex regex = new Regex("[^\\S\\t]{4}");
        if (regex.containsMatchIn(content)) {
            content = regex.replace(content, "\t");
        }
        Spanned spannedFromHtml = HtmlCompat.fromHtml(content, 0, null, new ListTagHandler(isTextCentered));
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(updatedContent,…gHandler(isTextCentered))");
        return spannedFromHtml;
    }

    private final String trimMarkdownText(String str) {
        return StringsKt.replace$default(StringsKt.replace$default(str, "\\", "", false, 4, (Object) null), "  \n", "\n", false, 4, (Object) null);
    }

    private final String parsePhoneNumber(String str) {
        Matcher matcher = Patterns.PHONE.matcher(str);
        String strReplace$default = str;
        while (matcher.find()) {
            String strSubstring = str.substring(matcher.start(), matcher.end());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            strReplace$default = StringsKt.replace$default(strReplace$default, strSubstring, StringsKt.replace$default(strSubstring, " ", "@#$%^&", false, 4, (Object) null), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    private final String parseRegularNumbers(String str) {
        Matcher matcher = Pattern.compile("^([0-9]+(?:\\s|[^A-Za-z0-9.])+)(?=[^0-9])").matcher(str);
        String strReplace$default = str;
        while (matcher.find()) {
            String strSubstring = str.substring(matcher.start(), matcher.end());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strReplace$default2 = StringsKt.replace$default(new Regex("\\h").replace(strSubstring, " "), " ", "@#$%^&", false, 4, (Object) null);
            if (Intrinsics.areEqual(strSubstring, strReplace$default2)) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strReplace$default2, "\n", 0, false, 6, (Object) null);
                if (iIndexOf$default != -1 && iIndexOf$default < strReplace$default2.length()) {
                    String strSubstring2 = strReplace$default2.substring(iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    String strSubstring3 = strReplace$default2.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    strReplace$default2 = StringsKt.trim((CharSequence) strSubstring3).toString() + "@#$%^&" + strSubstring2;
                }
                strReplace$default = StringsKt.replace$default(strReplace$default, strSubstring, strReplace$default2, false, 4, (Object) null);
            } else {
                strReplace$default = StringsKt.replace$default(strReplace$default, strSubstring, strReplace$default2, false, 4, (Object) null);
            }
        }
        return strReplace$default;
    }

    private final String applyPhoneNumberFormat(String str) {
        return StringsKt.replace$default(str, "@#$%^&", " ", false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    public final String getTextWithIndentation(String text, String firstGroupContent, boolean isNumberedOrBulletedList, Regex nestedListVerificationRegex) {
        String str;
        String string;
        int iIndexOf$default;
        int iIndexOf$default2;
        CharSequence charSequenceSubSequence;
        boolean z = (firstGroupContent == null || nestedListVerificationRegex == null) ? false : !nestedListVerificationRegex.containsMatchIn(firstGroupContent);
        if (!isNumberedOrBulletedList || !z) {
            return text;
        }
        if (firstGroupContent != null) {
            str = firstGroupContent;
            String strReplace$default = StringsKt.replace$default(str, "[^a-zA-Z0-9_-]", "", false, 4, (Object) null);
            if (strReplace$default == null || (string = StringsKt.trim((CharSequence) strReplace$default).toString()) == null) {
            }
            if (str != null) {
                iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "\n", 0, false, 6, (Object) null);
            } else {
                iIndexOf$default = 0;
            }
            iIndexOf$default2 = str != null ? StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null) : 0;
            if (str != null) {
                charSequenceSubSequence = str.subSequence(iIndexOf$default + 1, iIndexOf$default2);
            } else {
                charSequenceSubSequence = null;
            }
            return ((Object) charSequenceSubSequence) + text;
        }
        str = firstGroupContent;
        string = "";
        if (str != null) {
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "\n", 0, false, 6, (Object) null);
        } else {
            iIndexOf$default = 0;
        }
        if (str != null) {
        }
        if (str != null) {
            charSequenceSubSequence = str.subSequence(iIndexOf$default + 1, iIndexOf$default2);
        } else {
            charSequenceSubSequence = null;
        }
        return ((Object) charSequenceSubSequence) + text;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTextWithMixedListContent(String text, String openReplacement, String closeReplacement) {
        String str;
        String str2 = "<unordered>";
        String str3 = "<ordered>";
        if (!Intrinsics.areEqual(openReplacement, "<unordered>")) {
            if (!Intrinsics.areEqual(openReplacement, "<ordered>")) {
                str2 = "";
            }
            str3 = str2;
        }
        if (text != null) {
            str = text;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, str3, 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                return openReplacement + ((Object) str.subSequence(0, iIndexOf$default)) + closeReplacement + ((Object) str.subSequence(iIndexOf$default, str.length()));
            }
        } else {
            str = text;
        }
        return openReplacement + str + closeReplacement;
    }

    public final String normalizeNumberWithEscapedDot(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("(\\d+)(\\\\+)\\.").replace(str, new Function1<MatchResult, CharSequence>() { // from class: cx.ujet.android.markdown.UjetMarkdown.normalizeNumberWithEscapedDot.1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(MatchResult matchResult) {
                Intrinsics.checkNotNullParameter(matchResult, "matchResult");
                String value = matchResult.getValue();
                String str2 = matchResult.getGroupValues().get(1);
                String str3 = matchResult.getGroupValues().get(2);
                if (str2.length() <= 0 || str3.length() <= 0) {
                    return value;
                }
                int i = 0;
                for (int i2 = 0; i2 < str3.length(); i2++) {
                    if (str3.charAt(i2) == '\\') {
                        i++;
                    }
                }
                return str2 + StringsKt.repeat("\\", i / 2) + ".";
            }
        });
    }
}
