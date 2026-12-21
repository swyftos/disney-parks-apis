package com.onetrust.otpublishers.headless.accessibility;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTAccessibilityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTAccessibilityUtils.kt\ncom/onetrust/otpublishers/headless/accessibility/OTAccessibilityUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n766#2:233\n857#2,2:234\n*S KotlinDebug\n*F\n+ 1 OTAccessibilityUtils.kt\ncom/onetrust/otpublishers/headless/accessibility/OTAccessibilityUtils\n*L\n148#1:233\n148#1:234,2\n*E\n"})
public final class a {
    public static AccessibilityManager a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return null;
        }
        return accessibilityManager;
    }

    public static boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public static final void c(String str, AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(str, "$text");
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(str);
        accessibilityEventObtain.setContentDescription(str);
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public static boolean d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = b(context) && !e(context);
        OTLogger.d("otSDKAccessibilityLog", "Accessibility enabled = " + z);
        return z;
    }

    public static boolean e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("uimode");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
        return ((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
    }

    public static boolean f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public static AccessibilityManager a(FragmentActivity fragmentActivity, AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(accessibilityStateChangeListener, "listener");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Object systemService = fragmentActivity.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null) {
            return null;
        }
        accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
        accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
        return accessibilityManager;
    }

    public static final void b(String str, AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(str, "$text");
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(str);
        accessibilityEventObtain.setContentDescription(str);
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public static boolean c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return b(context) && e(context);
    }

    public static void a(AccessibilityManager accessibilityManager, AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener) {
        Intrinsics.checkNotNullParameter(accessibilityStateChangeListener, "listener");
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
        }
    }

    public static void b(Context context, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "text");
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

    public static void a(View view, boolean z) {
        boolean z2 = z && view != null && view.getVisibility() == 0;
        if (view != null) {
            view.setFocusable(z2);
        }
        if (view == null) {
            return;
        }
        view.setFocusableInTouchMode(z2);
    }

    public static void a(FragmentActivity fragmentActivity, final String str) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(str, "text");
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
        Intrinsics.checkNotNullParameter(str, "text");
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
        if (!z || !z2 || !z3) {
            return str;
        }
        return str2 + ". " + str;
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
