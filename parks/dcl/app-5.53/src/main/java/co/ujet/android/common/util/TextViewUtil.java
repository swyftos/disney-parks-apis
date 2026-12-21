package co.ujet.android.common.util;

import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import co.ujet.android.app.chat.LinkableElement;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/TextViewUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTextViewUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextViewUtil.kt\nco/ujet/android/common/util/TextViewUtil\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,112:1\n29#2:113\n*S KotlinDebug\n*F\n+ 1 TextViewUtil.kt\nco/ujet/android/common/util/TextViewUtil\n*L\n108#1:113\n*E\n"})
public final class TextViewUtil {
    public static void a(TextView textView, String str, String str2) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(str, "message");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        for (LinkableElement linkableElement : MessageUtil.a(str)) {
            String str3 = linkableElement.b;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MessagingConstants.ContentCard.UIKeys.TEXT);
                str3 = null;
            }
            String str4 = str3;
            String str5 = str;
            int iIndexOf$default = StringsKt.indexOf$default(str5, str4, 0, false, 6, (Object) null);
            int length = str4.length() + iIndexOf$default;
            spannableStringBuilder.replace(iIndexOf$default, length, (CharSequence) str4);
            Intrinsics.checkNotNullExpressionValue(linkableElement, "linkableElement");
            spannableStringBuilder.setSpan(new TextViewUtil$setClickableSpan$clickableSpan$1(str2, linkableElement), iIndexOf$default, length, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-16776961), iIndexOf$default, length, 33);
            spannableStringBuilder.setSpan(new UnderlineSpan(), iIndexOf$default, length, 33);
            str = str5;
        }
        textView.setText(spannableStringBuilder);
        textView.setClickable(true);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
