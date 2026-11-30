package com.disney.wdpro.ma.detail.ui.detail.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.domain.common.DefaultGuestNameFormatter;
import com.disney.wdpro.ma.detail.domain.common.DlrGuestNameFormatter;
import com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToMAEntitlementPartyGuest;
import com.disney.wdpro.ma.detail.ui.detail.mappers.MAEntitlementParkModelToMAReplacementParkInfoMapper;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsFragment;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MAEntitlementCancelScreenNavigator;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MAEntitlementCancelScreenNavigatorImpl;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MARedeemScreenNavigator;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MARedeemScreenNavigatorImpl;
import com.disney.wdpro.ma.support.assets.view.di.MAAssetViewImageRendererLoader;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0010\u0010\u001f\u001a\f\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001eH\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010'\u001a\n $*\u0004\u0018\u00010#0#H\u0001¢\u0006\u0004\b%\u0010&J/\u0010/\u001a\u00020.2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b/\u00100J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002072\u0006\u00102\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J\u000f\u0010=\u001a\u00020:H\u0001¢\u0006\u0004\b;\u0010<J\u000f\u0010A\u001a\u00020>H\u0001¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010B¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/di/MANonStandardDetailsFragmentModule;", "", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideMAImageTypeRendererWithImageLoader", "Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "defaultRenderersFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "provideAssetTypeRendererFactory$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;)Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "provideAssetTypeRendererFactory", "defaultImageLoader", "provideMAImageLoader", "Landroid/content/Context;", "context", "", "provideDefaultColorForPepatsiaIcons$ma_detail_ui_release", "(Landroid/content/Context;)I", "provideDefaultColorForPepatsiaIcons", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "dynamicData", "Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;", "provideGuestNameFormatter", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;", "", "kotlin.jvm.PlatformType", "provideNonStandardPassCallingClass$ma_detail_ui_release", "()Ljava/lang/String;", "provideNonStandardPassCallingClass", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToMAEntitlementPartyGuest;", "mapper", "Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper;", "parkMapper", "Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "provideMADetailNavigationOutputs", "(Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToMAEntitlementPartyGuest;Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper;)Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigatorImpl;", "impl", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigator;", "provideCancelScreenNavigator", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigatorImpl;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigator;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MARedeemScreenNavigatorImpl;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MARedeemScreenNavigator;", "provideRedeemScreenNavigator", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MARedeemScreenNavigatorImpl;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MARedeemScreenNavigator;", "Landroidx/fragment/app/r;", "provideBannerParentActivity$ma_detail_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$ma_detail_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Landroidx/fragment/app/Fragment;", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MANonStandardDetailsFragmentModule {

    @NotNull
    public static final String MA_DETAILS_NON_STANDARD_PASS_CALLING_CLASS = "MA_DETAILS_NON_STANDARD_PASS_CALLING_CLASS";

    @NotNull
    private final Fragment fragment;

    public MANonStandardDetailsFragmentModule(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @NotNull
    public final MAAssetTypeRendererFactory provideAssetTypeRendererFactory$ma_detail_ui_release(@NotNull MADefaultAssetTypeRendererFactory defaultRenderersFactory) {
        Intrinsics.checkNotNullParameter(defaultRenderersFactory, "defaultRenderersFactory");
        return defaultRenderersFactory;
    }

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$ma_detail_ui_release() {
        u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$ma_detail_ui_release() {
        r activity = this.fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @NotNull
    public final MAEntitlementCancelScreenNavigator provideCancelScreenNavigator(@NotNull MAEntitlementCancelScreenNavigatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @DefaultPeptasiaIconColor
    public final int provideDefaultColorForPepatsiaIcons$ma_detail_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getColor(R.color.disney_blue, context.getTheme());
    }

    @NotNull
    public final GuestNameFormatter provideGuestNameFormatter(@NotNull n parkAppConfiguration, @NotNull MagicAccessDynamicData<MADetailCMSDocument> dynamicData) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        return Intrinsics.areEqual(parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode()) ? new DefaultGuestNameFormatter(dynamicData) : new DlrGuestNameFormatter(dynamicData);
    }

    @NotNull
    public final MADetailNavigationOutputs provideMADetailNavigationOutputs(@NotNull Context context, @NotNull EntitlementGuestDetailsToMAEntitlementPartyGuest mapper, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull MAEntitlementParkModelToMAReplacementParkInfoMapper parkMapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(parkMapper, "parkMapper");
        return new MADetailNavigationOutputs(context, screenNavigationHelper.getNavigator(), mapper, parkMapper);
    }

    @NotNull
    public final MAImageLoader provideMAImageLoader(@NotNull MADefaultImageLoader defaultImageLoader) {
        Intrinsics.checkNotNullParameter(defaultImageLoader, "defaultImageLoader");
        return defaultImageLoader;
    }

    @MAAssetViewImageRendererLoader
    @NotNull
    public final MAImageLoader provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(@NotNull MADefaultImageLoader defaultLoader) {
        Intrinsics.checkNotNullParameter(defaultLoader, "defaultLoader");
        return defaultLoader;
    }

    @Named(MA_DETAILS_NON_STANDARD_PASS_CALLING_CLASS)
    public final String provideNonStandardPassCallingClass$ma_detail_ui_release() {
        return MANonStandardPassDetailsFragment.class.getSimpleName();
    }

    @NotNull
    public final MARedeemScreenNavigator provideRedeemScreenNavigator(@NotNull MARedeemScreenNavigatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
