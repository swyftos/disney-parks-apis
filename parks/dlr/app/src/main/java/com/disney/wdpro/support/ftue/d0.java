package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.widget.TextView;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.Text;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a?\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"", "start", "", "delimiter", "Landroid/text/Spannable;", "spannable", "c", "(ICLandroid/text/Spannable;)I", "Landroid/text/SpannableString;", "b", "(Landroid/text/SpannableString;)Landroid/text/SpannableString;", "Landroid/widget/TextView;", "view", "Lcom/disney/wdpro/support/dashboard/Text;", "text", "", "f", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/dashboard/Text;)V", "", CBSpecialEventsConstants.ICON, "iconColor", "descriptionRichText", "d", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/text/SpannableString;", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewUtil.kt\ncom/disney/wdpro/support/ftue/ViewUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
public final class d0 {
    @NotNull
    public static final SpannableString a(@NotNull Context context, @NotNull String str, @Nullable String str2) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "text");
        b bVar = new b(Typeface.create(l4.h.h(context, h70.f.peptasia), 0));
        String strValueOf = (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2, 16)) == null) ? null : String.valueOf((char) intOrNull.intValue());
        if (strValueOf == null) {
            return new SpannableString(str);
        }
        SpannableString spannableString = new SpannableString(str + SpecialEventCommerceConstants.WHITESPACE + strValueOf);
        int length = spannableString.length();
        spannableString.setSpan(bVar, length + (-1), length, 33);
        return spannableString;
    }

    @NotNull
    public static final SpannableString b(@NotNull SpannableString spannableString) {
        int iC;
        int i;
        int length;
        Intrinsics.checkNotNullParameter(spannableString, "spannable");
        int i2 = 0;
        while (i2 < spannableString.length() && (iC = c(i2, '\"', spannableString)) != -1) {
            int iC2 = c(iC + 1, '\"', spannableString);
            if (iC2 == -1) {
                length = spannableString.length() - 1;
                i = length;
            } else {
                i = iC2;
                length = iC2 + 1;
            }
            spannableString.setSpan(new StyleSpan(1), iC, length, 33);
            i2 = i + 1;
        }
        return spannableString;
    }

    private static final int c(int i, char c, Spannable spannable) {
        int length = spannable.length();
        while (i < length) {
            if (spannable.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final void d(@NotNull TextView textView, @NotNull Text text, @Nullable String str, @Nullable Integer num, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(textView, "view");
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SpannableString spannableStringB = b(a(context, text.getText(), str));
        if (num != null) {
            int length = spannableStringB.length();
            spannableStringB.setSpan(new ForegroundColorSpan(num.intValue()), length - 1, length, 33);
        }
        if (str2 != null) {
            com.disney.wdpro.facility.flex.z.c(textView, str2);
        } else {
            textView.setText(spannableStringB);
        }
        CharSequence accessibilityText = text.getAccessibilityText();
        if (accessibilityText != null) {
            textView.setContentDescription(accessibilityText);
        }
    }

    public static /* synthetic */ void e(TextView textView, Text text, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        d(textView, text, str, num, str2);
    }

    public static final void f(@NotNull TextView textView, @NotNull Text text) {
        Intrinsics.checkNotNullParameter(textView, "view");
        Intrinsics.checkNotNullParameter(text, "text");
        textView.setText(b(new SpannableString(text.getText())));
        String accessibilityText = text.getAccessibilityText();
        if (accessibilityText != null) {
            textView.setContentDescription(accessibilityText);
        }
    }
}
