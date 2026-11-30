package gq;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000e\u001a\u00020\r*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/content/Context;", "Landroid/widget/TextView;", "a", "(Landroid/content/Context;)Landroid/widget/TextView;", "Lkotlin/Function0;", "", "block", "d", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "", "animResId", "", "animationDuration", "Landroid/view/animation/Animation;", "c", "(Landroid/content/Context;ILjava/lang/Long;)Landroid/view/animation/Animation;", "", "b", "(Landroid/content/Context;)Z", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    public static final TextView a(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTypeface(com.disney.wdpro.support.font.a.d(context));
        textView.setTextAppearance(op.h.sb_dine_party_size_number_view);
        return textView;
    }

    public static final boolean b(Context context) {
        return (mv.c.c(context, "android.permission.ACCESS_FINE_LOCATION") || mv.c.c(context, "android.permission.ACCESS_COARSE_LOCATION")) ? false : true;
    }

    public static final Animation c(Context context, int i, Long l) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
        if (l != null) {
            animationLoadAnimation.setDuration(l.longValue());
        }
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "apply(...)");
        return animationLoadAnimation;
    }

    public static final void d(Context context, Function0<Unit> function0) {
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
