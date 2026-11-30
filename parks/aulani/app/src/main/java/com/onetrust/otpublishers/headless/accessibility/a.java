package com.onetrust.otpublishers.headless.accessibility;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.FragmentActivity;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.C0180h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public static AccessibilityManager a(Context context) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) C0180h.a(context, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (accessibilityManager.isEnabled()) {
            return accessibilityManager;
        }
        return null;
    }

    public static final void b(String str, AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(str, "$text");
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(str);
        accessibilityEventObtain.setContentDescription(str);
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public static final void c(String str, AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(str, "$text");
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(str);
        accessibilityEventObtain.setContentDescription(str);
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public static boolean d(Context context) {
        return ((UiModeManager) C0180h.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
    }

    public static boolean e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public static void b(Context context, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, MessagingConstants.ContentCard.UIKeys.TEXT);
        final AccessibilityManager accessibilityManagerA = a(context);
        if (accessibilityManagerA == null || !accessibilityManagerA.isEnabled()) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.accessibility.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                a.c(str, accessibilityManagerA);
            }
        }, 100L);
    }

    public static boolean c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = (a(context) == null || d(context)) ? false : true;
        OTLogger.d("otSDKAccessibilityLog", "Accessibility enabled = " + z);
        return z;
    }

    public static boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return a(context) != null && d(context);
    }

    public static void a(FragmentActivity fragmentActivity, final String str) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(str, MessagingConstants.ContentCard.UIKeys.TEXT);
        final AccessibilityManager accessibilityManagerA = a((Context) fragmentActivity);
        if (accessibilityManagerA == null || !accessibilityManagerA.isEnabled()) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.accessibility.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                a.a(str, accessibilityManagerA);
            }
        }, 500L);
    }

    public static final void a(String str, AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(str, "$text");
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(16384);
        accessibilityEventObtain.getText().add(str);
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public static void a(Context context, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, MessagingConstants.ContentCard.UIKeys.TEXT);
        final AccessibilityManager accessibilityManagerA = a(context);
        if (accessibilityManagerA == null || !accessibilityManagerA.isEnabled()) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.accessibility.a$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                a.b(str, accessibilityManagerA);
            }
        }, 500L);
    }

    public static void a(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        AccessibilityManager accessibilityManagerA = a((Context) fragmentActivity);
        if (accessibilityManagerA == null || !accessibilityManagerA.isEnabled()) {
            return;
        }
        accessibilityManagerA.interrupt();
    }

    public static String a(String str, String str2, boolean z, boolean z2, boolean z3, String str3) {
        Intrinsics.checkNotNullParameter(str, "alphabetFilterAriaLabel");
        Intrinsics.checkNotNullParameter(str2, "buttonLabel");
        Intrinsics.checkNotNullParameter(str3, "selectedText");
        if (z && z2 && z3) {
            return str3 + ". " + StringsKt.replace$default(StringsKt.replace$default(str, "<X>", String.valueOf(StringsKt.first(str2)), false, 4, (Object) null), "<Y>", String.valueOf(StringsKt.last(str2)), false, 4, (Object) null);
        }
        return StringsKt.replace$default(StringsKt.replace$default(str, "<X>", String.valueOf(StringsKt.first(str2)), false, 4, (Object) null), "<Y>", String.valueOf(StringsKt.last(str2)), false, 4, (Object) null);
    }

    public static String a(String str, boolean z, boolean z2, boolean z3, String str2) {
        Intrinsics.checkNotNullParameter(str, "ariaLabel");
        Intrinsics.checkNotNullParameter(str2, "selectedText");
        return (z && z2 && z3) ? str2 + ". " + str : str;
    }

    public static String a(String str, String str2) {
        if (str == null || str.length() == 0) {
            str = "";
        }
        if (str2 == null || str2.length() == 0) {
            str2 = "";
        }
        if (str.length() > 0 && str2.length() > 0) {
            return str + ".   " + str2;
        }
        return str + str2;
    }
}
