package com.disney.wdpro.fnb.commons.views;

import android.graphics.Color;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.q0;
import com.disney.id.android.OneIDSCALPController;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mv.n;
import u4.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a#\u0010\n\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u000e\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0003\u001a#\u0010\u0015\u001a\u00020\u0001*\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0019\u001a\u00020\u0001*\u00020\u00112\b\b\u0003\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001d\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001f\u0010\u0003\u001a#\u0010\"\u001a\u00020\u0001*\u00020\u00002\u0006\u0010 \u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroid/view/View;", "", "g", "(Landroid/view/View;)V", "f", "Landroid/view/ViewGroup;", "", "layoutId", "", "attachToRoot", "d", "(Landroid/view/ViewGroup;IZ)Landroid/view/View;", "", "height", "j", "(Landroid/view/View;F)V", "b", "Landroid/widget/TextView;", "", "peptasia", OneIDSCALPController.USE_VERSION_DEFAULT, "k", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "linkColor", "underline", "n", "(Landroid/widget/TextView;IZ)V", "Landroid/view/View$OnClickListener;", "listener", "h", "(Landroid/view/View;Landroid/view/View$OnClickListener;)V", "c", "roleDescription", "className", "l", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ViewExtKt {

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/fnb/commons/views/ViewExtKt$a", "Landroidx/core/view/a;", "Landroid/view/View;", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "Lu4/j;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Lu4/j;)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends androidx.core.view.a {
        final /* synthetic */ String $className;
        final /* synthetic */ String $roleDescription;

        a(String str, String str2) {
            this.$className = str;
            this.$roleDescription = str2;
        }

        public void onInitializeAccessibilityNodeInfo(View v, j info) {
            Intrinsics.checkNotNullParameter(v, UXProxyConstants.DeviceCapabilities.VERSION_KEY);
            Intrinsics.checkNotNullParameter(info, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(v, info);
            info.o0(this.$className);
            info.Q0(this.$roleDescription);
        }
    }

    public static final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.performAccessibilityAction(64, null);
        view.sendAccessibilityEvent(4);
    }

    public static final void c(View view) {
        if (view != null) {
            view.performHapticFeedback(Build.VERSION.SDK_INT >= 30 ? 16 : 1);
        }
    }

    public static final View d(ViewGroup viewGroup, int i, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static /* synthetic */ View e(ViewGroup viewGroup, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return d(viewGroup, i, z);
    }

    public static final void f(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void g(View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static final void h(View view, final View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "listener");
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: nv.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewExtKt.i(onClickListener, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(View.OnClickListener onClickListener, View view) {
        view.performHapticFeedback(Build.VERSION.SDK_INT >= 30 ? 16 : 1);
        onClickListener.onClick(view);
    }

    public static final void j(View view, float f) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = (int) f;
    }

    public static final void k(TextView textView, String str, String str2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str2, OneIDSCALPController.USE_VERSION_DEFAULT);
        textView.setText(new SpannedString(n.b("&#" + n.c(str, str2) + ";")));
    }

    public static final void l(View view, String str, String str2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(str, "roleDescription");
        Intrinsics.checkNotNullParameter(str2, "className");
        q0.l0(view, new a(str2, str));
    }

    public static /* synthetic */ void m(View view, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "button";
        }
        l(view, str, str2);
    }

    public static final void n(TextView textView, final int i, final boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        SpannableString spannableString = new SpannableString(textView.getText());
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        Intrinsics.checkNotNull(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            final String url = uRLSpan.getURL();
            spannableString.setSpan(new URLSpan(url) { // from class: com.disney.wdpro.fnb.commons.views.ViewExtKt$urlSpanNoUnderline$newSpan$1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(z);
                    textPaint.setColor(i);
                }
            }, spanStart, spanEnd, 0);
        }
        textView.setText(spannableString);
    }

    public static /* synthetic */ void o(TextView textView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Color.rgb(0, 121, 188);
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        n(textView, i, z);
    }
}
