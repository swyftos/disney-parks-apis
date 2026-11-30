package com.disney.wdpro.commons.utils;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.util.Patterns;
import android.widget.TextView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.security.EncryptionDecryptionHandlerImpl;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0001\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u0012\u0010\u0006\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\t\u001a\u0012\u0010\n\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r\u001a\n\u0010\u000e\u001a\u00020\u000b*\u00020\u000b¨\u0006\u000f"}, d2 = {"decrypt", "", "encrypt", "getDoubleValue", "", "defaultVal", "getFloatValue", "", "getIntValue", "", "makePhoneNumClickable", "Landroid/text/SpannableString;", "phoneNumTextView", "Landroid/widget/TextView;", "removeLinkUnderlines", "android-ref-commons_release"}, k = 2, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class StringExtensionsKt {
    public static final String encrypt(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return EncryptionDecryptionHandlerImpl.INSTANCE.encryptSting(str);
    }

    public static final String decrypt(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return EncryptionDecryptionHandlerImpl.INSTANCE.decryptString(str);
    }

    public static final double getDoubleValue(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "defaultVal");
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return Double.parseDouble(str2);
        }
    }

    public static final float getFloatValue(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "defaultVal");
        try {
            return Float.parseFloat(str);
        } catch (Exception unused) {
            return Float.parseFloat(str2);
        }
    }

    public static final int getIntValue(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return i;
        }
    }

    public static final SpannableString removeLinkUnderlines(SpannableString spannableString) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        Intrinsics.checkNotNullExpressionValue(uRLSpanArr, "urlSpans");
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            String url = uRLSpan.getURL();
            Intrinsics.checkNotNullExpressionValue(url, "span.url");
            spannableString.setSpan(new LinkWithoutUnderline(url), spanStart, spanEnd, 0);
        }
        return spannableString;
    }

    public static final SpannableString makePhoneNumClickable(SpannableString spannableString, TextView textView) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        Intrinsics.checkNotNullParameter(textView, "phoneNumTextView");
        Linkify.addLinks(textView, Patterns.PHONE, "tel:", Linkify.sPhoneNumberMatchFilter, Linkify.sPhoneNumberTransformFilter);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        return removeLinkUnderlines(new SpannableString(textView.getText()));
    }
}
