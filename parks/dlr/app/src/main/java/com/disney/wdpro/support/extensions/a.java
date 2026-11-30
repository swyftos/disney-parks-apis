package com.disney.wdpro.support.extensions;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.views.n;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\t\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0019\u001a\u00020\u0005*\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001b\u001a\u00020\u0017*\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroid/widget/TextView;", "", "text", "", "visibilityOnNull", "", "d", "(Landroid/widget/TextView;Ljava/lang/CharSequence;I)V", "", "e", "(Landroid/widget/TextView;Ljava/lang/String;I)V", "iconText", "tintBackgroundColor", "textColor", "b", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "j", "(Ljava/lang/String;)Ljava/lang/Integer;", "Landroid/view/View;", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "", "isClickEnabled", "h", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ActionHandler;ZI)V", "a", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;)Z", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: com.disney.wdpro.support.extensions.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/extensions/a$a", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0013a extends n {
        final /* synthetic */ ActionHandler $actionHandler;
        final /* synthetic */ CTA $cta;

        C0013a(ActionHandler actionHandler, CTA cta) {
            this.$actionHandler = actionHandler;
            this.$cta = cta;
        }

        @Override // com.disney.wdpro.support.views.n
        public void onDebouncedClick(View v) {
            ActionHandler actionHandler = this.$actionHandler;
            Action action = this.$cta.getAction();
            Map<String, String> analytics = this.$cta.getAnalytics();
            Set<String> forceAnalyticsKeys = this.$cta.getForceAnalyticsKeys();
            if (forceAnalyticsKeys == null) {
                forceAnalyticsKeys = SetsKt.emptySet();
            }
            actionHandler.handleAction(action, analytics, forceAnalyticsKeys);
        }
    }

    public static final boolean a(@Nullable CTA cta, @Nullable CTA cta2) {
        if (cta == null || !(cta.getAction() instanceof Action.DeepLink) || cta2 == null || !(cta2.getAction() instanceof Action.DeepLink)) {
            return false;
        }
        return Intrinsics.areEqual(((Action.DeepLink) cta.getAction()).getUrl(), ((Action.DeepLink) cta2.getAction()).getUrl());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public static final void b(@NotNull TextView textView, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Integer numJ;
        Integer numJ2;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null) {
            str = null;
        } else if (r.b(str)) {
            Integer intOrNull = StringsKt.toIntOrNull(str, 16);
            if (intOrNull != null) {
                str = String.valueOf((char) intOrNull.intValue());
            } else {
                str = null;
            }
        }
        g(textView, str, 0, 2, null);
        if (str2 != null && (numJ2 = j(str2)) != null) {
            textView.setBackgroundTintList(ColorStateList.valueOf(numJ2.intValue()));
        }
        if (str3 == null || (numJ = j(str3)) == null) {
            return;
        }
        textView.setTextColor(numJ.intValue());
    }

    public static /* synthetic */ void c(TextView textView, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        b(textView, str, str2, str3);
    }

    public static final void d(@NotNull TextView textView, @Nullable CharSequence charSequence, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (charSequence != null && charSequence.length() != 0) {
            textView.setText(charSequence);
            i = 0;
        }
        textView.setVisibility(i);
    }

    public static final void e(@NotNull TextView textView, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null && str.length() != 0) {
            textView.setText(str);
            i = 0;
        }
        textView.setVisibility(i);
    }

    public static /* synthetic */ void f(TextView textView, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        d(textView, charSequence, i);
    }

    public static /* synthetic */ void g(TextView textView, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        e(textView, str, i);
    }

    public static final void h(@NotNull View view, @Nullable CTA cta, @NotNull ActionHandler actionHandler, boolean z, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        if (cta == null) {
            view.setVisibility(i);
            return;
        }
        if (view instanceof TextView) {
            g((TextView) view, cta.getText().getText(), 0, 2, null);
        }
        if (z) {
            view.setOnClickListener(new C0013a(actionHandler, cta));
        }
    }

    public static /* synthetic */ void i(View view, CTA cta, ActionHandler actionHandler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            i = 8;
        }
        h(view, cta, actionHandler, z, i);
    }

    @Nullable
    public static final Integer j(@NotNull String str) {
        int color;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (str.length() <= 0 || str.charAt(0) != '#') {
                color = Color.parseColor("#" + str);
            } else {
                color = Color.parseColor(str);
            }
            return Integer.valueOf(color);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
