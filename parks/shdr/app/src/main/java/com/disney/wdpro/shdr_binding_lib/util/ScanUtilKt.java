package com.disney.wdpro.shdr_binding_lib.util;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.support.dialog.MulanBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"showErrorBanner", "", "Landroidx/fragment/app/Fragment;", "message", "", "title", "autoCancelTime", "", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "shdr-binding-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ScanUtilKt {
    public static final void showErrorBanner(Fragment fragment, String message, String title, int i, MulanBanner.BannerType bannerType) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        MulanBanner.Builder builder = new MulanBanner.Builder(message, "BannerAlertDialog", fragment.requireActivity());
        if (!TextUtils.isEmpty(title)) {
            builder.withTitle(title);
        }
        if (i != -1) {
            builder.setAutoCancelTime(i);
        }
        builder.setBannerType(bannerType);
        builder.setHierarchy(MulanBanner.Hierarchy.TRANSACTIONAL);
        builder.show();
    }

    public static /* synthetic */ void showErrorBanner$default(Fragment fragment, String str, String str2, int i, MulanBanner.BannerType bannerType, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            i = 2000;
        }
        if ((i2 & 8) != 0) {
            bannerType = MulanBanner.BannerType.ERROR;
        }
        showErrorBanner(fragment, str, str2, i, bannerType);
    }
}
