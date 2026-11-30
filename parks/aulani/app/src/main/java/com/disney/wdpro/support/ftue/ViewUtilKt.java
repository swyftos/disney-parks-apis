package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.Text;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ViewUtil.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u001a\u000e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001\u001a \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u000eH\u0002\u001a1\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0015\u001a\u0016\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0013¨\u0006\u0017"}, d2 = {"appendPeptasiaIcon", "Landroid/text/SpannableString;", "context", "Landroid/content/Context;", "text", "", "icon", "emboldenSpannable", "spannable", "getToken", "", TtmlNode.START, TtmlNode.RUBY_DELIMITER, "", "Landroid/text/Spannable;", "setTextIconView", "", "view", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/dashboard/Text;", "iconColor", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/Integer;)V", "setTextView", "disney-support-lib_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ViewUtilKt {
    private static final int getToken(int i, char c, Spannable spannable) {
        int length = spannable.length();
        while (i < length) {
            if (spannable.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final SpannableString emboldenSpannable(SpannableString spannableString) {
        SpannableString spannableString2;
        int token;
        int i;
        int length;
        Intrinsics.checkNotNullParameter(spannableString, "spannable");
        int i2 = 0;
        while (i2 < spannableString.length() && (token = getToken(i2, '\"', (spannableString2 = spannableString))) != -1) {
            int token2 = getToken(token + 1, '\"', spannableString2);
            if (token2 == -1) {
                length = spannableString.length() - 1;
                i = length;
            } else {
                i = token2;
                length = token2 + 1;
            }
            spannableString.setSpan(new StyleSpan(1), token, length, 33);
            i2 = i + 1;
        }
        return spannableString;
    }

    public static final void setTextView(TextView textView, Text text) {
        Intrinsics.checkNotNullParameter(textView, "view");
        Intrinsics.checkNotNullParameter(text, "text");
        textView.setText(emboldenSpannable(new SpannableString(text.getText())));
        String accessibilityText = text.getAccessibilityText();
        if (accessibilityText != null) {
            textView.setContentDescription(accessibilityText);
        }
    }

    public static /* synthetic */ void setTextIconView$default(TextView textView, Text text, String str, Integer num, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        setTextIconView(textView, text, str, num);
    }

    public static final void setTextIconView(TextView textView, Text text, String str, Integer num) {
        Intrinsics.checkNotNullParameter(textView, "view");
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        SpannableString spannableStringEmboldenSpannable = emboldenSpannable(appendPeptasiaIcon(context, text.getText(), str));
        if (num != null) {
            int length = spannableStringEmboldenSpannable.length();
            spannableStringEmboldenSpannable.setSpan(new ForegroundColorSpan(num.intValue()), length - 1, length, 33);
        }
        textView.setText(spannableStringEmboldenSpannable);
        String accessibilityText = text.getAccessibilityText();
        if (accessibilityText != null) {
            textView.setContentDescription(accessibilityText);
        }
    }

    public static final SpannableString appendPeptasiaIcon(Context context, String str, String str2) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "text");
        CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan(Typeface.create(ResourcesCompat.getFont(context, R.font.peptasia), 0));
        String string = (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2, 16)) == null) ? null : Character.valueOf((char) intOrNull.intValue()).toString();
        if (string != null) {
            SpannableString spannableString = new SpannableString(str + ' ' + string);
            int length = spannableString.length();
            spannableString.setSpan(customTypefaceSpan, length - 1, length, 33);
            return spannableString;
        }
        return new SpannableString(str);
    }
}
