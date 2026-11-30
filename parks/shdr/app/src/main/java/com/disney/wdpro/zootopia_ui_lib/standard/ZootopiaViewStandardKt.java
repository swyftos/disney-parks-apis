package com.disney.wdpro.zootopia_ui_lib.standard;

import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aJ\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u001a\u0012\u0010\u000f\u001a\u00020\u0003*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"ERROR_BANNER_TAG", "", "showBottomTipsBanner", "", "Landroidx/fragment/app/Fragment;", "message", "title", "isCancelable", "", "autoCancelTime", "", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "listener", "Lcom/disney/wdpro/support/dialog/MulanBannerFragment$ErrorBannerListener;", "setTextWithAnimation", "Lcom/google/android/material/textview/MaterialTextView;", "text", "zootopia-ui-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaViewStandardKt {
    public static final String ERROR_BANNER_TAG = "BannerAlertDialog";

    public static final void setTextWithAnimation(final MaterialTextView materialTextView, final String text) {
        Intrinsics.checkNotNullParameter(materialTextView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = materialTextView.animate();
        viewPropertyAnimatorAnimate.withEndAction(new Runnable() { // from class: com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaViewStandardKt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ZootopiaViewStandardKt.setTextWithAnimation$lambda$1$lambda$0(materialTextView, text, viewPropertyAnimatorAnimate);
            }
        });
        viewPropertyAnimatorAnimate.alpha(0.6f);
        viewPropertyAnimatorAnimate.setDuration(200L);
        viewPropertyAnimatorAnimate.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTextWithAnimation$lambda$1$lambda$0(MaterialTextView materialTextView, String str, ViewPropertyAnimator viewPropertyAnimator) {
        materialTextView.setText(str);
        viewPropertyAnimator.setDuration(200L);
        viewPropertyAnimator.alpha(1.0f);
        viewPropertyAnimator.start();
    }

    public static final void showBottomTipsBanner(Fragment fragment, String str, String str2, boolean z, int i, MulanBanner.BannerType bannerType, MulanBannerFragment.ErrorBannerListener errorBannerListener) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        if (str == null || str.length() == 0) {
            return;
        }
        FragmentManager supportFragmentManager = fragment.requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag("BannerAlertDialog") == null) {
            MulanBanner.Builder builder = new MulanBanner.Builder(str, "BannerAlertDialog", fragment.requireActivity());
            if (errorBannerListener != null) {
                builder.addListener(errorBannerListener);
            }
            if (str2 != null && str2.length() != 0) {
                builder.withTitle(str2);
            }
            if (z) {
                builder.cancelable();
            }
            if (i != -1) {
                builder.setAutoCancelTime(i);
            }
            builder.setBannerType(bannerType);
            builder.withNetworkError();
            builder.show();
        }
    }

    public static /* synthetic */ void showBottomTipsBanner$default(Fragment fragment, String str, String str2, boolean z, int i, MulanBanner.BannerType bannerType, MulanBannerFragment.ErrorBannerListener errorBannerListener, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            i = -1;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            bannerType = MulanBanner.BannerType.ERROR;
        }
        MulanBanner.BannerType bannerType2 = bannerType;
        if ((i2 & 32) != 0) {
            errorBannerListener = null;
        }
        showBottomTipsBanner(fragment, str, str3, z2, i3, bannerType2, errorBannerListener);
    }
}
