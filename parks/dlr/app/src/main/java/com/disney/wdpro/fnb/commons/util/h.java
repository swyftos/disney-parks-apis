package com.disney.wdpro.fnb.commons.util;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.core.app.NotificationManagerCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a\u0013\u0010\u000b\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000b\u0010\u0007\u001a\u001b\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\u00002\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u0007\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/content/Context;", StringUtils.EMPTY, "permission", StringUtils.EMPTY, "c", "(Landroid/content/Context;Ljava/lang/String;)Z", "a", "(Landroid/content/Context;)Z", "h", "b", "g", "i", "url", StringUtils.EMPTY, "f", "(Landroid/content/Context;Ljava/lang/String;)V", "e", "d", "(Landroid/content/Context;)Ljava/lang/String;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextExt.kt\ncom/disney/wdpro/fnb/commons/util/ContextExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final class h {
    public static final boolean a(@Nullable Context context) {
        return c(context, "android.permission.ACCESS_COARSE_LOCATION");
    }

    public static final boolean b(@Nullable Context context) {
        return c(context, "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public static final boolean c(@Nullable Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "permission");
        return context != null && androidx.core.content.a.checkSelfPermission(context, str) == 0;
    }

    @Nullable
    public static final String d(@Nullable Context context) {
        if (context != null) {
            try {
                String packageName = context.getPackageName();
                if (packageName != null) {
                    PackageManager packageManager = context.getPackageManager();
                    PackageInfo packageInfo = packageManager != null ? packageManager.getPackageInfo(packageName, 0) : null;
                    if (packageInfo != null) {
                        return packageInfo.versionName;
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                e.toString();
                return StringUtils.EMPTY;
            }
        }
        return null;
    }

    public static final boolean e(@Nullable Context context) {
        Object systemService = context != null ? context.getSystemService("accessibility") : null;
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
            Intrinsics.checkNotNullExpressionValue(enabledAccessibilityServiceList, "getEnabledAccessibilityServiceList(...)");
            if (!enabledAccessibilityServiceList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static final void f(@Nullable Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        if (context != null) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    public static final boolean g(@Nullable Context context) {
        return Build.VERSION.SDK_INT >= 31 && h(context) && a(context);
    }

    public static final boolean h(@Nullable Context context) {
        return !c(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    public static final boolean i(@Nullable Context context) {
        if (context != null) {
            return NotificationManagerCompat.from(context).areNotificationsEnabled();
        }
        return false;
    }
}
