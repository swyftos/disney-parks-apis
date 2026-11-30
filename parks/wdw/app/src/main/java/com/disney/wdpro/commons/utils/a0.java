package com.disney.wdpro.commons.utils;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.util.Patterns;
import android.widget.TextView;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0013\u001a\u00020\u0012*\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "b", "(Ljava/lang/String;)Ljava/lang/String;", "a", "defaultVal", "", "c", "(Ljava/lang/String;Ljava/lang/String;)D", "", "d", "(Ljava/lang/String;Ljava/lang/String;)F", "", "e", "(Ljava/lang/String;I)I", "tag", "", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/text/SpannableString;", "h", "(Landroid/text/SpannableString;)Landroid/text/SpannableString;", "Landroid/widget/TextView;", "phoneNumTextView", "f", "(Landroid/text/SpannableString;Landroid/widget/TextView;)Landroid/text/SpannableString;", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a0 {
    @Nullable
    public static final String a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return en.g.INSTANCE.a(str);
    }

    @Nullable
    public static final String b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return en.g.INSTANCE.b(str);
    }

    public static final double c(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "defaultVal");
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return Double.parseDouble(str2);
        }
    }

    public static final float d(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "defaultVal");
        try {
            return Float.parseFloat(str);
        } catch (Exception unused) {
            return Float.parseFloat(str2);
        }
    }

    public static final int e(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return i;
        }
    }

    @NotNull
    public static final SpannableString f(@NotNull SpannableString spannableString, @NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        Intrinsics.checkNotNullParameter(textView, "phoneNumTextView");
        Linkify.addLinks(textView, Patterns.PHONE, CommerceHybridConstants.TEL_CONSTANT, Linkify.sPhoneNumberMatchFilter, Linkify.sPhoneNumberTransformFilter);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        return h(new SpannableString(textView.getText()));
    }

    @JvmOverloads
    public static final void g(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "tag");
        int length = str.length();
        if (length <= 4000) {
            return;
        }
        int i = 0;
        while (i < length) {
            int iMin = Math.min(length, i + 4000);
            Intrinsics.checkNotNullExpressionValue(str.substring(i, iMin), "substring(...)");
            i = iMin;
        }
    }

    @NotNull
    public static final SpannableString h(@NotNull SpannableString spannableString) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        Intrinsics.checkNotNull(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            String url = uRLSpan.getURL();
            Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
            spannableString.setSpan(new LinkWithoutUnderline(url), spanStart, spanEnd, 0);
        }
        return spannableString;
    }
}
