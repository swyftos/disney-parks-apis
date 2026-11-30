package com.disney.wdpro.ma.das.ui.detail.di;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.common.DefaultDasGuestNameFormatter;
import com.disney.wdpro.ma.das.ui.detail.ui.DasDetailFragment;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/di/DasDetailModule;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/das/ui/detail/ui/DasDetailFragment;", "fragment", "Landroidx/fragment/app/r;", "provideBannerParentActivity$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/detail/ui/DasDetailFragment;)Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/detail/ui/DasDetailFragment;)Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestNameFormatter;", "formatter", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "provideDasGuestNameFormatter", "(Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestNameFormatter;)Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasDetailModule {
    public static final int $stable = 0;

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$ma_das_ui_release(@NotNull DasDetailFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        u lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$ma_das_ui_release(@NotNull DasDetailFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        r activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @NotNull
    public final DasGuestNameFormatter provideDasGuestNameFormatter(@NotNull DefaultDasGuestNameFormatter formatter) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        return formatter;
    }
}
