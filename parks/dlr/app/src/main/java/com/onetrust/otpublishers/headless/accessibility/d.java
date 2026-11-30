package com.onetrust.otpublishers.headless.accessibility;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.r;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nOTAccessibilityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTAccessibilityUtils.kt\ncom/onetrust/otpublishers/headless/accessibility/OTAccessibilityUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n766#2:202\n857#2,2:203\n*S KotlinDebug\n*F\n+ 1 OTAccessibilityUtils.kt\ncom/onetrust/otpublishers/headless/accessibility/OTAccessibilityUtils\n*L\n116#1:202\n116#1:203,2\n*E\n"})
public final class d {
    @Nullable
    public static AccessibilityManager a(@NotNull Context context) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) t2.a(context, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (accessibilityManager.isEnabled()) {
            return accessibilityManager;
        }
        return null;
    }

    @NotNull
    public static String b(@Nullable String str, @Nullable String str2) {
        if (str == null || str.length() == 0) {
            str = "";
        }
        if (str2 == null || str2.length() == 0) {
            str2 = "";
        }
        if (str.length() <= 0 || str2.length() <= 0) {
            return str + str2;
        }
        return str + ".   " + str2;
    }

    @NotNull
    public static String c(@NotNull String str, @NotNull String str2, boolean z, boolean z2, boolean z3, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "alphabetFilterAriaLabel");
        Intrinsics.checkNotNullParameter(str2, "buttonLabel");
        Intrinsics.checkNotNullParameter(str3, "selectedText");
        if (!z || !z2 || !z3) {
            return StringsKt.replace$default(StringsKt.replace$default(str, "<X>", String.valueOf(StringsKt.first(str2)), false, 4, (Object) null), "<Y>", String.valueOf(StringsKt.last(str2)), false, 4, (Object) null);
        }
        return str3 + ". " + StringsKt.replace$default(StringsKt.replace$default(str, "<X>", String.valueOf(StringsKt.first(str2)), false, 4, (Object) null), "<Y>", String.valueOf(StringsKt.last(str2)), false, 4, (Object) null);
    }

    @NotNull
    public static String d(@NotNull String str, boolean z, boolean z2, boolean z3, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "ariaLabel");
        Intrinsics.checkNotNullParameter(str2, "selectedText");
        if (!z || !z2 || !z3) {
            return str;
        }
        return str2 + ". " + str;
    }

    public static void e(@NotNull Context context, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "text");
        final AccessibilityManager accessibilityManagerA = a(context);
        if (accessibilityManagerA == null || !accessibilityManagerA.isEnabled()) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.accessibility.c
            @Override // java.lang.Runnable
            public final void run() {
                d.j(str, accessibilityManagerA);
            }
        }, 500L);
    }

    public static void f(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "context");
        AccessibilityManager accessibilityManagerA = a(rVar);
        if (accessibilityManagerA == null || !accessibilityManagerA.isEnabled()) {
            return;
        }
        accessibilityManagerA.interrupt();
    }

    public static void g(@NotNull r rVar, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(rVar, "context");
        Intrinsics.checkNotNullParameter(str, "text");
        final AccessibilityManager accessibilityManagerA = a(rVar);
        if (accessibilityManagerA == null || !accessibilityManagerA.isEnabled()) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.accessibility.a
            @Override // java.lang.Runnable
            public final void run() {
                d.h(str, accessibilityManagerA);
            }
        }, 500L);
    }

    public static final void h(String str, AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(str, "$text");
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(16384);
        accessibilityEventObtain.getText().add(str);
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public static void i(@NotNull Context context, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "text");
        final AccessibilityManager accessibilityManagerA = a(context);
        if (accessibilityManagerA == null || !accessibilityManagerA.isEnabled()) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.accessibility.b
            @Override // java.lang.Runnable
            public final void run() {
                d.l(str, accessibilityManagerA);
            }
        }, 100L);
    }

    public static final void j(String str, AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(str, "$text");
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(str);
        accessibilityEventObtain.setContentDescription(str);
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public static boolean k(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return a(context) != null && n(context);
    }

    public static final void l(String str, AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(str, "$text");
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(str);
        accessibilityEventObtain.setContentDescription(str);
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public static boolean m(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = (a(context) == null || n(context)) ? false : true;
        OTLogger.h("otSDKAccessibilityLog", "Accessibility enabled = " + z);
        return z;
    }

    public static boolean n(@NotNull Context context) {
        return ((UiModeManager) t2.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
    }

    public static boolean o(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }
}
