package co.ujet.android.app.chat;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.util.Patterns;
import androidx.core.text.HtmlCompat;
import co.ujet.android.common.util.CustomizableLinkUtil;
import co.ujet.android.common.util.MessageUtil;
import co.ujet.android.common.util.StringUtil;
import co.ujet.android.common.util.TextViewUtil;
import co.ujet.android.common.util.TextViewUtil$setClickableSpan$clickableSpan$1;
import cx.ujet.android.markdown.UjetMarkdown;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jivesoftware.smack.util.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/MarkdownUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMarkdownUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownUtil.kt\nco/ujet/android/app/chat/MarkdownUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1863#2,2:120\n*S KotlinDebug\n*F\n+ 1 MarkdownUtil.kt\nco/ujet/android/app/chat/MarkdownUtil\n*L\n64#1:120,2\n*E\n"})
public final class MarkdownUtil {
    public static final List a = CollectionsKt.listOf((Object[]) new String[]{"a", "script", "img"});

    public static Spanned a(String htmlText) {
        Intrinsics.checkNotNullParameter(htmlText, "htmlText");
        Spanned spannedFromHtml = Html.fromHtml(htmlText, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "{\n            Html.fromH…el 24 and above\n        }");
        return spannedFromHtml;
    }

    public static String b(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        for (final String str : a) {
            message = new Regex("<" + str + "(.*)>(.*)[(</" + str + ">)]?").replace(message, new Function1<MatchResult, CharSequence>() { // from class: co.ujet.android.app.chat.MarkdownUtil$removeForbiddenTagsFromText$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(MatchResult it) {
                    StringBuilder sb;
                    Intrinsics.checkNotNullParameter(it, "it");
                    MatchGroup matchGroup = it.getGroups().get(1);
                    String value = matchGroup != null ? matchGroup.getValue() : null;
                    MatchGroup matchGroup2 = it.getGroups().get(2);
                    String value2 = matchGroup2 != null ? matchGroup2.getValue() : null;
                    Matcher matcher = value != null ? Pattern.compile("href=\"((?!<script[^>]*>.*?</script>)(https?://(?:www\\.)?[^\" ]*))\"").matcher(value) : null;
                    if (!Intrinsics.areEqual(str, "a") || matcher == null || !matcher.find()) {
                        int size = it.getGroups().size();
                        String str2 = str;
                        if (size == 3) {
                            sb = new StringBuilder();
                            sb.append(StringUtils.LT_ENCODE);
                            sb.append(str2);
                            sb.append(value);
                            sb.append(StringUtils.GT_ENCODE);
                        } else {
                            sb = new StringBuilder();
                            sb.append(StringUtils.LT_ENCODE);
                            sb.append(str2);
                            sb.append(value);
                            sb.append(StringUtils.GT_ENCODE);
                            sb.append(value2);
                            sb.append("&lt;/");
                            sb.append(str2);
                            sb.append(StringUtils.GT_ENCODE);
                        }
                        return sb.toString();
                    }
                    String str3 = str;
                    sb = new StringBuilder();
                    sb.append("<");
                    sb.append(str3);
                    sb.append(value);
                    sb.append(">");
                    sb.append(value2);
                    return sb.toString();
                }
            });
        }
        return message;
    }

    public static void a(Context context, MarkdownTextView textView, String messageText, String str, boolean z, int i) {
        String str2;
        String str3 = (i & 32) != 0 ? null : str;
        boolean z2 = (i & 64) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textView, "messageTextView");
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        String strB = b(UjetMarkdown.INSTANCE.parse(messageText));
        if (!Intrinsics.areEqual(strB, messageText) && !CustomizableLinkUtil.Companion.b(strB)) {
            textView.setGravity(0);
            textView.setHtml(strB, messageText, false);
            return;
        }
        if (!CustomizableLinkUtil.Companion.b(strB) || !StringUtil.b(messageText)) {
            if (!CustomizableLinkUtil.Companion.b(strB)) {
                if (Patterns.WEB_URL.matcher(messageText).find()) {
                    TextViewUtil.a(textView, messageText, str3);
                    return;
                } else if (z2) {
                    textView.setText(HtmlCompat.fromHtml(strB, 0));
                    return;
                } else {
                    textView.setText(messageText);
                    return;
                }
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            textView.setText(CustomizableLinkUtil.Companion.a(strB, applicationContext, str3));
            textView.setImportantForAccessibility(0);
            textView.setClickable(true);
            if (Intrinsics.areEqual(str3, "after_hours")) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
            return;
        }
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "context.applicationContext");
        SpannableStringBuilder spannable = CustomizableLinkUtil.Companion.a(strB, applicationContext2, str3);
        textView.setText(spannable);
        textView.setImportantForAccessibility(0);
        textView.setClickable(true);
        if (Intrinsics.areEqual(str3, "after_hours")) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        String string = spannable.toString();
        Intrinsics.checkNotNullExpressionValue(string, "spannable.toString()");
        for (LinkableElement linkableElement : MessageUtil.a(string)) {
            String str4 = linkableElement.b;
            if (str4 != null) {
                str2 = str4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("text");
                str2 = null;
            }
            int length = 0;
            while (true) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, str2, length, false, 4, (Object) null);
                if (iIndexOf$default != -1) {
                    length = str2.length() + iIndexOf$default;
                    ClickableSpan[] existingSpans = (ClickableSpan[]) spannable.getSpans(iIndexOf$default, length, ClickableSpan.class);
                    Intrinsics.checkNotNullExpressionValue(existingSpans, "existingSpans");
                    if (existingSpans.length == 0) {
                        Intrinsics.checkNotNullExpressionValue(linkableElement, "linkableElement");
                        spannable.setSpan(new TextViewUtil$setClickableSpan$clickableSpan$1(str3, linkableElement), iIndexOf$default, length, 33);
                        spannable.setSpan(new ForegroundColorSpan(-16776961), iIndexOf$default, length, 33);
                        spannable.setSpan(new UnderlineSpan(), iIndexOf$default, length, 33);
                    }
                }
            }
        }
        textView.setText(spannable);
        textView.setClickable(true);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
