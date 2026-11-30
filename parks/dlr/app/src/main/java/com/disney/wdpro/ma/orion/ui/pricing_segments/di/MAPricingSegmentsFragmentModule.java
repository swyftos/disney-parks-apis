package com.disney.wdpro.ma.orion.ui.pricing_segments.di;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.ui.pricing_segments.MAPricingSegmentsFragment;
import com.disney.wdpro.ma.orion.ui.pricing_segments.MAPricingSegmentsScreenConfig;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/di/MAPricingSegmentsFragmentModule;", "", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "", "provideCallingClass", "()Ljava/lang/String;", "Landroidx/fragment/app/r;", "provideBannerParentActivity$orion_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$orion_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "providePixelDimensionTransformer$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "providePixelDimensionTransformer", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "orionDestination", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsScreenConfig;", "provideScreenConfiguration$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsScreenConfig;", "provideScreenConfiguration", "Landroidx/fragment/app/Fragment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPricingSegmentsFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final Fragment fragment;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionDestination.values().length];
            try {
                iArr[OrionDestination.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionDestination.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionDestination.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MAPricingSegmentsFragmentModule(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$orion_ui_release() {
        u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$orion_ui_release() {
        r activity = this.fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass() {
        String simpleName = MAPricingSegmentsFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release() {
        return new MADimensionToPixelTransformer();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MAPricingSegmentsScreenConfig provideScreenConfiguration$orion_ui_release(@NotNull OrionDestination orionDestination, @NotNull o crashHelper) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        int i = WhenMappings.$EnumSwitchMapping$0[orionDestination.ordinal()];
        if (i == 1) {
            return new MAPricingSegmentsScreenConfig(true);
        }
        if (i == 2) {
            return new MAPricingSegmentsScreenConfig(false);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        crashHelper.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
        return new MAPricingSegmentsScreenConfig(false);
    }
}
