package com.disney.hkdlreservation.util;

import android.content.Intent;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class DialogUtility {
    static final int AUTO_DISMISS_TIME = 3000;
    String TAG = DialogUtility.class.getSimpleName();

    public static void showGenericErrorMessage(FragmentManager fragmentManager, final r rVar, String str, String str2) {
        ErrorBannerFragment errorBannerFragmentE = new c.b(str, "ERROR_BANNER_TAG", rVar).u(c.c.SERVICE_ERROR).z(str2).y().c(new ErrorBannerFragment.d() { // from class: com.disney.hkdlreservation.util.DialogUtility.1
            public void onErrorBannerDismiss(String str3) {
                rVar.isDestroyed();
            }

            public void onErrorBannerRetry(String str3) {
                Intent intent = HKDLProfileWebServices.getIntent(rVar);
                intent.putExtra(HKDLProfileConstants.BUNDLE_KEY, "LOGIN");
                rVar.startActivity(intent);
            }
        }).e();
        errorBannerFragmentE.showAllowingStateLoss(fragmentManager, "ERROR_BANNER_TAG");
        if (rVar.isDestroyed()) {
            errorBannerFragmentE.dismiss();
        }
    }
}
