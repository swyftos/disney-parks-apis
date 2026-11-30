package com.disney.wdpro.commons.monitor;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/fragment/app/Fragment;", "", "message", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "bannerListener", "", "enableRetry", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "showBanner", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;ZLjava/lang/String;)V", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FragmentExtKt {
    public static final void showBanner(@NotNull Fragment fragment, @NotNull String str, @Nullable ErrorBannerFragment.d dVar, boolean z, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        c.e();
        c.b bVarG = new c.b(str, "com.disney.wdpro.dine.Fragment.BANNER_TAG", fragment.getActivity()).g();
        if (dVar != null) {
            bVarG.c(dVar);
        }
        if (z) {
            bVarG.B();
        }
        if (str2 != null) {
            bVarG.C(str2);
        }
        r activity = fragment.getActivity();
        c.n(bVarG, activity != null ? activity.getSupportFragmentManager() : null, "com.disney.wdpro.dine.Fragment.BANNER_TAG");
    }

    public static /* synthetic */ void showBanner$default(Fragment fragment, String str, ErrorBannerFragment.d dVar, boolean z, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            dVar = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        showBanner(fragment, str, dVar, z, str2);
    }
}
