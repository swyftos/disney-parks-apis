package com.disney.hkdlreservation.util;

import android.app.Activity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.disney.hkdlprofile.R;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/hkdlreservation/util/HKDLReservationCommonUtils;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "showWeakConnectionDialog", "", "myActivity", "Landroid/app/Activity;", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HKDLReservationCommonUtils {
    public static final int $stable = 0;
    private final String TAG = HKDLProfileUtils.class.getSimpleName();

    public final String getTAG() {
        return this.TAG;
    }

    public final void showWeakConnectionDialog(final Activity myActivity) {
        Intrinsics.checkNotNullParameter(myActivity, "myActivity");
        r rVar = (r) myActivity;
        FragmentManager supportFragmentManager = rVar.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        new c.b(rVar.getResources().getString(R.string.weak_or_no_internet_connection), "", rVar).x().c(new ErrorBannerFragment.d() { // from class: com.disney.hkdlreservation.util.HKDLReservationCommonUtils$showWeakConnectionDialog$errorBannerFragment$1
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                LogInstrumentation.d(HKDLProfileWebServices.TAG, "onErrorBannerDismiss: " + tag);
                if (myActivity.isDestroyed()) {
                    return;
                }
                myActivity.onBackPressed();
            }

            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        }).e().showAllowingStateLoss(supportFragmentManager, "ERROR_BANNER_TAG");
    }
}
