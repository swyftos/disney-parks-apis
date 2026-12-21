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
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/MarkdownUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMarkdownUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownUtil.kt\nco/ujet/android/app/chat/MarkdownUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1863#2,2:120\n*S KotlinDebug\n*F\n+ 1 MarkdownUtil.kt\nco/ujet/android/app/chat/MarkdownUtil\n*L\n64#1:120,2\n*E\n"})
public final class MarkdownUtil {
    public static final List a = CollectionsKt.listOf(new String[]{"a", "script", "img"});

    public static Spanned a(String str) {
        Intrinsics.checkNotNullParameter(str, "htmlText");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "{\n            Html.fromH…el 24 and above\n        }");
        return spannedFromHtml;
    }

    public static String b(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        for (final String str2 : a) {
            str = new Regex("<" + str2 + "(.*)>(.*)[(</" + str2 + ">)]?").replace(str, new Function1<MatchResult, CharSequence>() { // from class: co.ujet.android.app.chat.MarkdownUtil$removeForbiddenTagsFromText$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(MatchResult matchResult) {
                    StringBuilder sb;
                    Intrinsics.checkNotNullParameter(matchResult, "it");
                    MatchGroup matchGroup = matchResult.getGroups().get(1);
                    String value = matchGroup != null ? matchGroup.getValue() : null;
                    MatchGroup matchGroup2 = matchResult.getGroups().get(2);
                    String value2 = matchGroup2 != null ? matchGroup2.getValue() : null;
                    Matcher matcher = value != null ? Pattern.compile("href=\"((?!<script[^>]*>.*?</script>)(https?://(?:www\\.)?[^\" ]*))\"").matcher(value) : null;
                    if (!Intrinsics.areEqual(str2, "a") || matcher == null || !matcher.find()) {
                        int size = matchResult.getGroups().size();
                        String str3 = str2;
                        if (size == 3) {
                            sb = new StringBuilder();
                            sb.append("&lt;");
                            sb.append(str3);
                            sb.append(value);
                            sb.append("&gt;");
                        } else {
                            sb = new StringBuilder();
                            sb.append("&lt;");
                            sb.append(str3);
                            sb.append(value);
                            sb.append("&gt;");
                            sb.append(value2);
                            sb.append("&lt;/");
                            sb.append(str3);
                            sb.append("&gt;");
                        }
                        return sb.toString();
                    }
                    String str4 = str2;
                    sb = new StringBuilder();
                    sb.append("<");
                    sb.append(str4);
                    sb.append(value);
                    sb.append(">");
                    sb.append(value2);
                    return sb.toString();
                }
            });
        }
        return str;
    }

    public static void a(Context context, MarkdownTextView markdownTextView, String str, String str2, boolean z, int i) {
        String str3;
        String str4 = (i & 32) != 0 ? null : str2;
        boolean z2 = (i & 64) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdownTextView, "messageTextView");
        Intrinsics.checkNotNullParameter(str, AlertTestTags.MESSAGE_TEXT);
        String strB = b(UjetMarkdown.INSTANCE.parse(str));
        if (!Intrinsics.areEqual(strB, str) && !CustomizableLinkUtil.Companion.b(strB)) {
            markdownTextView.setGravity(0);
            markdownTextView.setHtml(strB, str, false);
            return;
        }
        if (!CustomizableLinkUtil.Companion.b(strB) || !StringUtil.b(str)) {
            if (!CustomizableLinkUtil.Companion.b(strB)) {
                if (Patterns.WEB_URL.matcher(str).find()) {
                    TextViewUtil.a(markdownTextView, str, str4);
                    return;
                } else if (z2) {
                    markdownTextView.setText(HtmlCompat.fromHtml(strB, 0));
                    return;
                } else {
                    markdownTextView.setText(str);
                    return;
                }
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            markdownTextView.setText(CustomizableLinkUtil.Companion.a(strB, applicationContext, str4));
            markdownTextView.setImportantForAccessibility(0);
            markdownTextView.setClickable(true);
            if (Intrinsics.areEqual(str4, "after_hours")) {
                markdownTextView.setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
            return;
        }
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "context.applicationContext");
        SpannableStringBuilder spannableStringBuilderA = CustomizableLinkUtil.Companion.a(strB, applicationContext2, str4);
        markdownTextView.setText(spannableStringBuilderA);
        markdownTextView.setImportantForAccessibility(0);
        markdownTextView.setClickable(true);
        if (Intrinsics.areEqual(str4, "after_hours")) {
            markdownTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        Intrinsics.checkNotNullParameter(markdownTextView, "textView");
        Intrinsics.checkNotNullParameter(spannableStringBuilderA, "spannable");
        String string = spannableStringBuilderA.toString();
        Intrinsics.checkNotNullExpressionValue(string, "spannable.toString()");
        for (LinkableElement linkableElement : MessageUtil.a(string)) {
            String str5 = linkableElement.b;
            if (str5 != null) {
                str3 = str5;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException(MessagingConstants.ContentCard.UIKeys.TEXT);
                str3 = null;
            }
            int length = 0;
            while (true) {
                int iIndexOf$default = StringsKt.indexOf$default(string, str3, length, false, 4, (Object) null);
                if (iIndexOf$default != -1) {
                    length = str3.length() + iIndexOf$default;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableStringBuilderA.getSpans(iIndexOf$default, length, ClickableSpan.class);
                    Intrinsics.checkNotNullExpressionValue(clickableSpanArr, "existingSpans");
                    if (clickableSpanArr.length == 0) {
                        Intrinsics.checkNotNullExpressionValue(linkableElement, "linkableElement");
                        spannableStringBuilderA.setSpan(new TextViewUtil$setClickableSpan$clickableSpan$1(str4, linkableElement), iIndexOf$default, length, 33);
                        spannableStringBuilderA.setSpan(new ForegroundColorSpan(-16776961), iIndexOf$default, length, 33);
                        spannableStringBuilderA.setSpan(new UnderlineSpan(), iIndexOf$default, length, 33);
                    }
                }
            }
        }
        markdownTextView.setText(spannableStringBuilderA);
        markdownTextView.setClickable(true);
        markdownTextView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
