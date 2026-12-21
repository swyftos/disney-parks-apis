package com.go.disney.disneycruise.chat.utils;

import android.text.Html;
import android.text.Spanned;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HtmlHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/go/disney/disneycruise/chat/utils/HtmlHelper;", "", "<init>", "()V", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HtmlHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final String plainText(String str) {
        return INSTANCE.plainText(str);
    }

    @JvmStatic
    public static final CharSequence processHtml(CharSequence charSequence) {
        return INSTANCE.processHtml(charSequence);
    }

    /* JADX INFO: compiled from: HtmlHelper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/chat/utils/HtmlHelper$Companion;", "", "<init>", "()V", "NUMBERED_LIST_REGEX", "", "LIST_ELEMENT_REGEX", "BULLET_LIST_REGEX", "INDENT_REGEX", "plainText", "html", "processHtml", "", "parseHtml", "processNumberedList", "processBulletList", "processIndent", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final String plainText(String html) {
            Intrinsics.checkNotNullParameter(html, "html");
            return new Regex("<[^>]*>").replace(html, "");
        }

        @JvmStatic
        public final CharSequence processHtml(CharSequence html) {
            Intrinsics.checkNotNullParameter(html, "html");
            return parseHtml(processIndent(processBulletList(processNumberedList(html))));
        }

        private final CharSequence parseHtml(CharSequence html) {
            if (!Pattern.compile("<(\"[^\"]*\"|'[^']*'|[^'\">])*>").matcher(html).find()) {
                return html;
            }
            Spanned spannedFromHtml = Html.fromHtml(html.toString(), 63);
            return (spannedFromHtml.length() <= 0 || StringsKt.last(spannedFromHtml) != '\n') ? spannedFromHtml : StringsKt.dropLast(spannedFromHtml, 1);
        }

        private final CharSequence processNumberedList(CharSequence html) {
            StringBuilder sb = new StringBuilder();
            Pattern patternCompile = Pattern.compile("<ol>(.*?)</ol>", 32);
            Pattern patternCompile2 = Pattern.compile("<li>(.*?)</li>", 32);
            Matcher matcher = patternCompile.matcher(html);
            int iEnd = 0;
            while (matcher.find()) {
                sb.append(html, iEnd, matcher.start());
                String strGroup = matcher.group(1);
                if (strGroup == null) {
                    strGroup = "";
                }
                Matcher matcher2 = patternCompile2.matcher(strGroup);
                StringBuilder sb2 = new StringBuilder();
                int iEnd2 = 0;
                int i = 1;
                while (matcher2.find()) {
                    sb2.append((CharSequence) strGroup, iEnd2, matcher2.start());
                    sb2.append("<p>");
                    sb2.append(i);
                    sb2.append(". ");
                    String strGroup2 = matcher2.group(1);
                    sb2.append(strGroup2 != null ? StringsKt.trim(strGroup2).toString() : null);
                    sb2.append("</p>");
                    iEnd2 = matcher2.end();
                    i++;
                }
                sb2.append((CharSequence) strGroup, iEnd2, strGroup.length());
                sb.append((CharSequence) sb2);
                iEnd = matcher.end();
            }
            sb.append(html, iEnd, html.length());
            return sb;
        }

        private final CharSequence processBulletList(CharSequence html) {
            StringBuilder sb = new StringBuilder();
            Pattern patternCompile = Pattern.compile("<ul>(.*?)</ul>", 32);
            Pattern patternCompile2 = Pattern.compile("<li>(.*?)</li>", 32);
            Matcher matcher = patternCompile.matcher(html);
            int iEnd = 0;
            while (matcher.find()) {
                sb.append(html, iEnd, matcher.start());
                String strGroup = matcher.group(1);
                if (strGroup == null) {
                    strGroup = "";
                }
                Matcher matcher2 = patternCompile2.matcher(strGroup);
                StringBuilder sb2 = new StringBuilder();
                int iEnd2 = 0;
                while (matcher2.find()) {
                    sb2.append((CharSequence) strGroup, iEnd2, matcher2.start());
                    sb2.append("<p>");
                    sb2.append("• ");
                    String strGroup2 = matcher2.group(1);
                    sb2.append(strGroup2 != null ? StringsKt.trim(strGroup2).toString() : null);
                    sb2.append("</p>");
                    iEnd2 = matcher2.end();
                }
                sb2.append((CharSequence) strGroup, iEnd2, strGroup.length());
                sb.append((CharSequence) sb2);
                iEnd = matcher.end();
            }
            sb.append(html, iEnd, html.length());
            return sb;
        }

        private final CharSequence processIndent(CharSequence html) {
            StringBuilder sb = new StringBuilder();
            Matcher matcher = Pattern.compile("<p style=['\"]?text-indent:\\s*(\\d+)px;?['\"]?>(.*?)</p>", 32).matcher(html);
            int iEnd = 0;
            while (matcher.find()) {
                sb.append(html, iEnd, matcher.start());
                String strGroup = matcher.group(1);
                int i = (strGroup != null ? Integer.parseInt(strGroup) : 0) / 20;
                String strGroup2 = matcher.group(2);
                if (strGroup2 == null) {
                    strGroup2 = StringsKt.trim("").toString();
                }
                String strRepeat = StringsKt.repeat("&nbsp;", i * 2);
                sb.append("<p>");
                sb.append(strRepeat);
                sb.append(strGroup2);
                sb.append("</p>");
                iEnd = matcher.end();
            }
            sb.append(html, iEnd, html.length());
            return sb;
        }
    }
}
