package com.disney.wdpro.paymentsui.utils;

import android.text.Html;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0006\u001a*\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"setTextWithLinkSupport", "", "Landroid/widget/TextView;", "fullText", "", "callback", "Lkotlin/Function1;", "setTextWithLearnMoreSupport", "subString", "handler", "Lkotlin/Function0;", "drawUnderline", "", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TextViewExtensionsKt {
    public static final void setTextWithLearnMoreSupport(@NotNull TextView textView, @NotNull String str, @NotNull Function0<Unit> function0, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "subString");
        Intrinsics.checkNotNullParameter(function0, "handler");
        CharSequence text = textView.getText();
        Intrinsics.checkNotNull(text);
        int iIndexOf$default = StringsKt.indexOf$default(text, str, 0, true, 2, (Object) null);
        if (iIndexOf$default == -1) {
            iIndexOf$default = 0;
        }
        int length = str.length() + iIndexOf$default;
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new ClickHandler(function0, z), iIndexOf$default, length, 33);
        textView.setLinksClickable(true);
        textView.setClickable(true);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }

    public static /* synthetic */ void setTextWithLearnMoreSupport$default(TextView textView, String str, Function0 function0, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        setTextWithLearnMoreSupport(textView, str, function0, z);
    }

    public static final void setTextWithLinkSupport(@NotNull TextView textView, @NotNull final String str, @NotNull final Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "fullText");
        Intrinsics.checkNotNullParameter(function1, "callback");
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Patterns.WEB_URL.matcher(spannableString);
        while (matcher.find()) {
            String string = spannableString.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            final String strSubstring = string.substring(matcher.start(), matcher.end());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            spannableString.setSpan(new URLSpan(str) { // from class: com.disney.wdpro.paymentsui.utils.TextViewExtensionsKt$setTextWithLinkSupport$urlSpan$1
                @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    function1.invoke(strSubstring);
                }
            }, matcher.start(), matcher.end(), 33);
        }
        textView.setText(Html.fromHtml(str));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
