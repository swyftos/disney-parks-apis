package com.disney.wdpro.glimmer.utils;

import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.glimmer.R$string;
import com.disney.wdpro.support.dialog.MulanBanner;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerBannerManager {
    public static final Companion Companion = new Companion(null);
    private static volatile GlimmerBannerManager instance;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GlimmerBannerManager getInstance() {
            GlimmerBannerManager glimmerBannerManager;
            GlimmerBannerManager glimmerBannerManager2 = GlimmerBannerManager.instance;
            if (glimmerBannerManager2 != null) {
                return glimmerBannerManager2;
            }
            synchronized (this) {
                glimmerBannerManager = GlimmerBannerManager.instance;
                if (glimmerBannerManager == null) {
                    glimmerBannerManager = new GlimmerBannerManager();
                    GlimmerBannerManager.instance = glimmerBannerManager;
                }
            }
            return glimmerBannerManager;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showErrorBanner(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str == null || str.length() == 0) {
            str = activity.getString(R$string.glimmer_internet_error);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        MulanBanner.from(str, activity).setBannerType(MulanBanner.BannerType.ERROR).setAutoCancelTimeWithCloseButton(3000).cancelable().show();
    }

    public final void showSuccessBanner(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str != null) {
            MulanBanner.from(str, activity).setBannerType(MulanBanner.BannerType.SUCCESS).cancelable().setAutoCancelTime(3000).show();
        }
    }
}
