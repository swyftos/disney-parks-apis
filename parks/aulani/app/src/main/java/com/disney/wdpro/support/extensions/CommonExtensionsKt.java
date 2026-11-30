package com.disney.wdpro.support.extensions;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CommonExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u001a,\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u001a\u001e\u0010\u000b\u001a\u00020\u0005*\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u001a\u001e\u0010\u000b\u001a\u00020\u0005*\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u001a0\u0010\u0010\u001a\u00020\u0005*\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u001a\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000f*\u00020\bH\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"isDeeplinkSame", "", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "setPeptasiaIcon", "", "Landroid/widget/TextView;", "iconText", "", "tintBackgroundColor", "textColor", "setTextWithVisibilityToggle", "text", "", "visibilityOnNull", "", "setupAction", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "isClickEnabled", "toColor", "(Ljava/lang/String;)Ljava/lang/Integer;", "disney-support-lib_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class CommonExtensionsKt {
    public static /* synthetic */ void setTextWithVisibilityToggle$default(TextView textView, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        setTextWithVisibilityToggle(textView, charSequence, i);
    }

    public static final void setTextWithVisibilityToggle(TextView textView, CharSequence charSequence, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (charSequence != null && charSequence.length() != 0) {
            textView.setText(charSequence);
            i = 0;
        }
        textView.setVisibility(i);
    }

    public static /* synthetic */ void setTextWithVisibilityToggle$default(TextView textView, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        setTextWithVisibilityToggle(textView, str, i);
    }

    public static final void setTextWithVisibilityToggle(TextView textView, String str, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        String str2 = str;
        if (str2 != null && str2.length() != 0) {
            textView.setText(str2);
            i = 0;
        }
        textView.setVisibility(i);
    }

    public static /* synthetic */ void setPeptasiaIcon$default(TextView textView, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        setPeptasiaIcon(textView, str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    public static final void setPeptasiaIcon(TextView textView, String str, String str2, String str3) {
        Integer color;
        Integer color2;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null) {
            str = null;
        } else if (ImageUtils.isIconHex(str)) {
            Integer intOrNull = StringsKt.toIntOrNull(str, 16);
            if (intOrNull != null) {
                str = Character.valueOf((char) intOrNull.intValue()).toString();
            } else {
                str = null;
            }
        }
        setTextWithVisibilityToggle$default(textView, str, 0, 2, (Object) null);
        if (str2 != null && (color2 = toColor(str2)) != null) {
            textView.setBackgroundTintList(ColorStateList.valueOf(color2.intValue()));
        }
        if (str3 == null || (color = toColor(str3)) == null) {
            return;
        }
        textView.setTextColor(color.intValue());
    }

    public static final Integer toColor(String str) {
        int color;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (str.length() > 0 && str.charAt(0) == '#') {
                color = Color.parseColor(str);
            } else {
                color = Color.parseColor("#" + str);
            }
            return Integer.valueOf(color);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static /* synthetic */ void setupAction$default(View view, CTA cta, ActionHandler actionHandler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            i = 8;
        }
        setupAction(view, cta, actionHandler, z, i);
    }

    public static final void setupAction(View view, final CTA cta, final ActionHandler actionHandler, boolean z, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        if (cta == null) {
            view.setVisibility(i);
            return;
        }
        if (view instanceof TextView) {
            setTextWithVisibilityToggle$default((TextView) view, cta.getText().getText(), 0, 2, (Object) null);
        }
        if (z) {
            view.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.extensions.CommonExtensionsKt.setupAction.1
                @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
                public void onDebouncedClick(View v) {
                    ActionHandler actionHandler2 = actionHandler;
                    Action action = cta.getAction();
                    Map<String, String> analytics = cta.getAnalytics();
                    Set<String> forceAnalyticsKeys = cta.getForceAnalyticsKeys();
                    if (forceAnalyticsKeys == null) {
                        forceAnalyticsKeys = SetsKt.emptySet();
                    }
                    actionHandler2.handleAction(action, analytics, forceAnalyticsKeys);
                }
            });
        }
    }

    public static final boolean isDeeplinkSame(CTA cta, CTA cta2) {
        if (cta == null || !(cta.getAction() instanceof Action.DeepLink) || cta2 == null || !(cta2.getAction() instanceof Action.DeepLink)) {
            return false;
        }
        return Intrinsics.areEqual(((Action.DeepLink) cta.getAction()).getUrl(), ((Action.DeepLink) cta2.getAction()).getUrl());
    }
}
