package com.disney.wdpro.mmdp.common.navigation;

import android.app.Activity;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "", "finishContainingActivity", "()V", "navigateOneStepBack", "setResultOkAndFinishContainingActivity", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface ScreenNavigationHelper {
    default void finishContainingActivity() {
        Activity activityH;
        c navigator = getNavigator();
        if (navigator == null || (activityH = navigator.h()) == null) {
            return;
        }
        activityH.finish();
    }

    @Nullable
    c getNavigator();

    default void navigateOneStepBack() {
        c navigator = getNavigator();
        if (navigator != null) {
            navigator.j();
        }
    }

    default void setResultOkAndFinishContainingActivity() {
        Activity activityH;
        c navigator = getNavigator();
        if (navigator != null && (activityH = navigator.h()) != null) {
            activityH.setResult(-1);
        }
        finishContainingActivity();
    }
}
