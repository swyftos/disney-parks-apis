package com.disney.wdpro.dinecheckin.services.checkin.model;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.deeplink.l;
import com.disney.wdpro.dine.ui.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u001a#\u0010\n\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\u0006*\u00020\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u0006\u001a\n\u0010\u0012\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0013\u001a\u00020\u0014*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0004¨\u0006\u0016"}, d2 = {"callPhoneNumber", "", "Landroid/content/Context;", "phoneNumber", "", "phoneNumberResource", "", "runIfScreenReaderOn", "block", "Lkotlin/Function0;", "loadAnimation", "Landroid/view/animation/Animation;", "animResId", "animationDuration", "", "(Landroid/content/Context;ILjava/lang/Long;)Landroid/view/animation/Animation;", "getDimensionPixelSize", "dimenRes", "launchNotificationSettings", "getDeeplinkToMenuList", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "facilityId", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "ContextUtils")
public final class ContextUtils {
    public static final void callPhoneNumber(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "phoneNumber");
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:" + str));
        intent.addFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }

    @NotNull
    public static final DeepLinkNavigationEntry getDeeplinkToMenuList(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "facilityId");
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b("//" + l.RESTAURANT_MENU.getLink()).m(context.getString(R.string.deeplink_schema)).i("facilityId", str).k();
        Intrinsics.checkNotNullExpressionValue(deepLinkNavigationEntryK, "build(...)");
        return deepLinkNavigationEntryK;
    }

    public static final int getDimensionPixelSize(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getDimensionPixelSize(i);
    }

    public static final void launchNotificationSettings(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("app_package", context.getPackageName());
        intent.putExtra("app_uid", context.getApplicationInfo().uid);
        intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        context.startActivity(intent);
    }

    @NotNull
    public static final Animation loadAnimation(@NotNull Context context, int i, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
        if (l != null) {
            animationLoadAnimation.setDuration(l.longValue());
        }
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "apply(...)");
        return animationLoadAnimation;
    }

    public static /* synthetic */ Animation loadAnimation$default(Context context, int i, Long l, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            l = null;
        }
        return loadAnimation(context, i, l);
    }

    public static final void runIfScreenReaderOn(@NotNull Context context, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(function0, "block");
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        Intrinsics.checkNotNullExpressionValue(enabledAccessibilityServiceList, "getEnabledAccessibilityServiceList(...)");
        if (enabledAccessibilityServiceList.isEmpty()) {
            return;
        }
        function0.invoke();
    }

    public static final void callPhoneNumber(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        callPhoneNumber(context, string);
    }
}
