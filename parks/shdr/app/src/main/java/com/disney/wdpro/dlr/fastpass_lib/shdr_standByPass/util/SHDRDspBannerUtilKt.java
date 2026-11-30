package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aP\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"ERROR_BANNER_TAG", "", HybridActionConstants.ACTION_BANNER, "", "Landroidx/fragment/app/Fragment;", "message", "title", "isTransactional", "", "isCancelable", "autoCancelTime", "", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "listener", "Lcom/disney/wdpro/support/dialog/MulanBannerFragment$ErrorBannerListener;", "dlr-fastpass-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SHDRDspBannerUtilKt {
    public static final String ERROR_BANNER_TAG = "BannerAlertDialog";

    public static final void showBanner(Fragment fragment, String message, String title, boolean z, boolean z2, int i, MulanBanner.BannerType bannerType, MulanBannerFragment.ErrorBannerListener errorBannerListener) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        FragmentManager supportFragmentManager = fragment.requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag("BannerAlertDialog") == null) {
            MulanBanner.Builder builder = new MulanBanner.Builder(message, "BannerAlertDialog", fragment.requireActivity());
            if (errorBannerListener != null) {
                builder.addListener(errorBannerListener);
            }
            if (!TextUtils.isEmpty(title)) {
                builder.withTitle(title);
            }
            if (z) {
                builder.transactional();
            }
            builder.withNetworkError();
            if (z2) {
                builder.cancelable();
            }
            if (i != -1) {
                builder.setAutoCancelTime(i);
            }
            builder.setBannerType(bannerType);
            builder.show();
        }
    }
}
