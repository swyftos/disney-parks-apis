package com.disney.wdpro.commons.monitor;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.fnb.commons.util.h;
import com.disney.wdpro.support.font.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u0004*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u001a#\u0010\b\u001a\u00020\t*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000e\u001a\f\u0010\u000f\u001a\u00020\u0010*\u0004\u0018\u00010\u0002¨\u0006\u0011"}, d2 = {"createNumberStepperView", "Landroid/widget/TextView;", "Landroid/content/Context;", "launchNotificationSettings", "", "runIfScreenReaderOn", "block", "Lkotlin/Function0;", "loadAnimation", "Landroid/view/animation/Animation;", "animResId", "", "animationDuration", "", "(Landroid/content/Context;ILjava/lang/Long;)Landroid/view/animation/Animation;", "isLocationPermissionTotallyDisabled", "", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ContextExtKt {
    @NotNull
    public static final TextView createNumberStepperView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTypeface(a.e(context));
        textView.setTextAppearance(R.style.sb_dine_party_size_number_view);
        return textView;
    }

    public static final boolean isLocationPermissionTotallyDisabled(@Nullable Context context) {
        return (h.c(context, "android.permission.ACCESS_FINE_LOCATION") || h.c(context, "android.permission.ACCESS_COARSE_LOCATION")) ? false : true;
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
}
