package com.onetrust.otpublishers.headless.UI.extensions;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.URLSpan;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class k {
    public static final String b(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        if (!gVar.n() || com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return str;
        }
        String strB = gVar.b();
        Intrinsics.checkNotNullExpressionValue(strB, "getActiveVendorCount(...)");
        if (strB.length() == 0) {
            strB = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
        }
        if (str != null) {
            return StringsKt.replace$default(str, "[VENDOR_NUMBER]", "<b>" + strB + "</b>", false, 4, (Object) null);
        }
        return null;
    }

    public static final SpannableStringBuilder a(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNull(spannedFromHtml);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        Intrinsics.checkNotNull(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            Intrinsics.checkNotNull(uRLSpan);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(spannableStringBuilder, "strBuilder");
            Intrinsics.checkNotNullParameter(uRLSpan, "span");
            spannableStringBuilder.setSpan(new j(context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
            spannableStringBuilder.removeSpan(uRLSpan);
        }
        return spannableStringBuilder;
    }
}
