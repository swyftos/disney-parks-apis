package co.ujet.android.common.util;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;
import androidx.core.text.HtmlCompat;
import co.ujet.android.UjetEventType;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetEventNotificationManager;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/common/util/CustomizableLinkUtil;", "", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CustomizableLinkUtil {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/CustomizableLinkUtil$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nCustomizableLinkUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomizableLinkUtil.kt\nco/ujet/android/common/util/CustomizableLinkUtil$Companion\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,112:1\n434#2:113\n507#2,5:114\n*S KotlinDebug\n*F\n+ 1 CustomizableLinkUtil.kt\nco/ujet/android/common/util/CustomizableLinkUtil$Companion\n*L\n47#1:113\n47#1:114,5\n*E\n"})
    public static final class Companion {
        public static final boolean a(String str) {
            return new Regex("^[\\w.-]+\\.[a-zA-Z]{2,}.*").matches(str);
        }

        public static boolean b(String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            String strReplace = new Regex("<[^>]+>").replace(str, " ");
            int iIndexOf$default = StringsKt.indexOf$default(strReplace, "{{", 0, false, 6, (Object) null);
            int iIndexOf$default2 = StringsKt.indexOf$default(strReplace, "}}", 0, false, 6, (Object) null);
            int iIndexOf$default3 = StringsKt.indexOf$default(strReplace, " | ", 0, false, 6, (Object) null);
            return !(iIndexOf$default == -1 || iIndexOf$default3 == -1 || iIndexOf$default2 == -1 || iIndexOf$default >= iIndexOf$default3 || iIndexOf$default3 >= iIndexOf$default2) || new Regex("\\{\\{[^\\s{}]+\\s+\\|\\s+[^\\s{}]+\\}\\}").containsMatchIn(strReplace);
        }

        public static SpannableStringBuilder a(String str, final Context context, final String str2) {
            String string;
            String string2;
            Intrinsics.checkNotNullParameter(str, "value");
            Intrinsics.checkNotNullParameter(context, "context");
            String string3 = HtmlCompat.fromHtml(str, 0).toString();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string3);
            StringBuilder sb = new StringBuilder(string3);
            while (true) {
                String string4 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "builder.toString()");
                if (!b(string4)) {
                    return spannableStringBuilder;
                }
                int iIndexOf = sb.indexOf("{{");
                int iIndexOf2 = sb.indexOf("}}", iIndexOf);
                String strSubstring = sb.substring(iIndexOf + 2, iIndexOf2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, MessagingConstants.ContentCard.UIKeys.CONTENT);
                List listSplit$default = StringsKt.split$default(StringsKt.trim(StringsKt.replace$default(StringsKt.replace$default(strSubstring, " ", " ", false, 4, (Object) null), " | ", " | ", false, 4, (Object) null)).toString(), new String[]{" | "}, false, 0, 6, (Object) null);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                String str3 = (String) CollectionsKt.getOrNull(listSplit$default, 0);
                if (str3 != null) {
                    StringBuilder sb2 = new StringBuilder();
                    int length = str3.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = str3.charAt(i);
                        if (!CharsKt.isWhitespace(cCharAt)) {
                            sb2.append(cCharAt);
                        }
                    }
                    string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                } else {
                    string = null;
                }
                String str4 = "";
                if (string == null) {
                    string = "";
                }
                objectRef.element = string;
                String str5 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
                if (str5 != null && (string2 = StringsKt.trim(str5).toString()) != null) {
                    str4 = string2;
                }
                int i2 = iIndexOf2 + 2;
                sb.replace(iIndexOf, i2, str4);
                spannableStringBuilder.replace(iIndexOf, i2, (CharSequence) str4);
                String str6 = (String) objectRef.element;
                Regex regex = new Regex("^[a-zA-Z][a-zA-Z0-9+.-]*:.*");
                if (Patterns.WEB_URL.matcher(str6).matches() || regex.matches(str6)) {
                    spannableStringBuilder.setSpan(new ClickableSpan() { // from class: co.ujet.android.common.util.CustomizableLinkUtil$Companion$parseCustomizableLinks$clickableSpan$1
                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View view) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            String str7 = (String) objectRef.element;
                            if (CustomizableLinkUtil.Companion.a(str7)) {
                                str7 = "http://" + str7;
                            }
                            String str8 = str2;
                            if (str8 != null && str8.length() != 0) {
                                Injection.e(context).e(str7, str2);
                            }
                            Injection.c();
                            HashMap mapA = EventNotificationDataHelper.a(UjetEventType.MessageLinkClicked, str7);
                            Intrinsics.checkNotNullExpressionValue(mapA, "generateLinkClickedEvent….MessageLinkClicked, url)");
                            UjetEventNotificationManager.a(mapA);
                            try {
                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str7));
                                intent.setFlags(268435456);
                                context.startActivity(intent);
                            } catch (ActivityNotFoundException e) {
                                Logger.Companion.w(e, e.getMessage(), new Object[0]);
                                Toast.makeText(context, "No app found to open this link", 0).show();
                            }
                        }
                    }, iIndexOf, str4.length() + iIndexOf, 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-16776961), iIndexOf, str4.length() + iIndexOf, 33);
                    spannableStringBuilder.setSpan(new UnderlineSpan(), iIndexOf, str4.length() + iIndexOf, 33);
                }
            }
        }
    }
}
