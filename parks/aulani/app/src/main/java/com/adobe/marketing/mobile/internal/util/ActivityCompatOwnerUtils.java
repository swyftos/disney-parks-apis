package com.adobe.marketing.mobile.internal.util;

import android.app.Activity;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityCompatOwner.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/ActivityCompatOwnerUtils;", "", "()V", "attachActivityCompatOwner", "", "activityToAttach", "Landroid/app/Activity;", "attachActivityCompatOwner$core_phoneRelease", "detachActivityCompatOwner", "activityToDetach", "detachActivityCompatOwner$core_phoneRelease", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ActivityCompatOwnerUtils {
    public final void attachActivityCompatOwner$core_phoneRelease(Activity activityToAttach) {
        Intrinsics.checkNotNullParameter(activityToAttach, "activityToAttach");
        View decorView = activityToAttach.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "activityToAttach.window.decorView");
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(decorView);
        if (lifecycleOwner instanceof ActivityCompatOwner) {
            ((ActivityCompatOwner) lifecycleOwner).retain$core_phoneRelease();
            return;
        }
        if (lifecycleOwner != null) {
            return;
        }
        ActivityCompatOwner activityCompatOwner = new ActivityCompatOwner();
        activityCompatOwner.onCreate$core_phoneRelease();
        activityCompatOwner.bindToHostLifecycle$core_phoneRelease(activityToAttach);
        activityCompatOwner.retain$core_phoneRelease();
        activityCompatOwner.attachToView$core_phoneRelease(decorView);
    }

    public final void detachActivityCompatOwner$core_phoneRelease(Activity activityToDetach) {
        Intrinsics.checkNotNullParameter(activityToDetach, "activityToDetach");
        View decorView = activityToDetach.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "activityToDetach.window.decorView");
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(decorView);
        if (lifecycleOwner instanceof ActivityCompatOwner) {
            ActivityCompatOwner activityCompatOwner = (ActivityCompatOwner) lifecycleOwner;
            if (activityCompatOwner.release$core_phoneRelease()) {
                activityCompatOwner.detachFromView$core_phoneRelease(decorView);
                activityCompatOwner.onDestroy$core_phoneRelease();
            }
        }
    }
}
