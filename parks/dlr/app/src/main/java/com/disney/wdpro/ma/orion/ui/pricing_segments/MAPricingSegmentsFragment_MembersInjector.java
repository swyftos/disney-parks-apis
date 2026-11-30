package com.disney.wdpro.ma.orion.ui.pricing_segments;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment_MembersInjector;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.MAPricingSegmentsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.pricing_segments.navigation.MAPricingSegmentsNavOutputs;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPricingSegmentsFragment_MembersInjector implements sk0.b<MAPricingSegmentsFragment> {
    private final j<MAPricingSegmentsAnalyticsHelper> analyticsHelperProvider;
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MADisplayMessageViewTypeFactory> displayMessageViewTypeFactoryProvider;
    private final j<MAHeaderHelper> headerHelperProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> pixelDimensionTransformerProvider;
    private final j<MAPricingSegmentsNavOutputs> pricingSegmentsNavOutputsProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAPricingSegmentsScreenConfig> screenConfigProvider;
    private final j<MAViewModelFactory<MAPricingSegmentsViewModel>> viewModelFactoryProvider;

    private MAPricingSegmentsFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<MAPricingSegmentsViewModel>> jVar5, j<MAHeaderHelper> jVar6, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar7, j<MAPricingSegmentsScreenConfig> jVar8, j<MADisplayMessageViewTypeFactory> jVar9, j<MAPricingSegmentsNavOutputs> jVar10, j<MAPricingSegmentsAnalyticsHelper> jVar11) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.headerHelperProvider = jVar6;
        this.pixelDimensionTransformerProvider = jVar7;
        this.screenConfigProvider = jVar8;
        this.displayMessageViewTypeFactoryProvider = jVar9;
        this.pricingSegmentsNavOutputsProvider = jVar10;
        this.analyticsHelperProvider = jVar11;
    }

    public static sk0.b<MAPricingSegmentsFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<MAPricingSegmentsViewModel>> jVar5, j<MAHeaderHelper> jVar6, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar7, j<MAPricingSegmentsScreenConfig> jVar8, j<MADisplayMessageViewTypeFactory> jVar9, j<MAPricingSegmentsNavOutputs> jVar10, j<MAPricingSegmentsAnalyticsHelper> jVar11) {
        return new MAPricingSegmentsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAnalyticsHelper(MAPricingSegmentsFragment mAPricingSegmentsFragment, MAPricingSegmentsAnalyticsHelper mAPricingSegmentsAnalyticsHelper) {
        mAPricingSegmentsFragment.analyticsHelper = mAPricingSegmentsAnalyticsHelper;
    }

    public static void injectDisplayMessageViewTypeFactory(MAPricingSegmentsFragment mAPricingSegmentsFragment, MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory) {
        mAPricingSegmentsFragment.displayMessageViewTypeFactory = mADisplayMessageViewTypeFactory;
    }

    public static void injectHeaderHelper(MAPricingSegmentsFragment mAPricingSegmentsFragment, MAHeaderHelper mAHeaderHelper) {
        mAPricingSegmentsFragment.headerHelper = mAHeaderHelper;
    }

    public static void injectPixelDimensionTransformer(MAPricingSegmentsFragment mAPricingSegmentsFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        mAPricingSegmentsFragment.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public static void injectPricingSegmentsNavOutputs(MAPricingSegmentsFragment mAPricingSegmentsFragment, MAPricingSegmentsNavOutputs mAPricingSegmentsNavOutputs) {
        mAPricingSegmentsFragment.pricingSegmentsNavOutputs = mAPricingSegmentsNavOutputs;
    }

    public static void injectScreenConfig(MAPricingSegmentsFragment mAPricingSegmentsFragment, MAPricingSegmentsScreenConfig mAPricingSegmentsScreenConfig) {
        mAPricingSegmentsFragment.screenConfig = mAPricingSegmentsScreenConfig;
    }

    public static void injectViewModelFactory(MAPricingSegmentsFragment mAPricingSegmentsFragment, MAViewModelFactory<MAPricingSegmentsViewModel> mAViewModelFactory) {
        mAPricingSegmentsFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(MAPricingSegmentsFragment mAPricingSegmentsFragment) {
        OrionFragment_MembersInjector.injectRendererFactory(mAPricingSegmentsFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(mAPricingSegmentsFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(mAPricingSegmentsFragment, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(mAPricingSegmentsFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(mAPricingSegmentsFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectHeaderHelper(mAPricingSegmentsFragment, (MAHeaderHelper) this.headerHelperProvider.get());
        injectPixelDimensionTransformer(mAPricingSegmentsFragment, (MADimensionSpecTransformer) this.pixelDimensionTransformerProvider.get());
        injectScreenConfig(mAPricingSegmentsFragment, (MAPricingSegmentsScreenConfig) this.screenConfigProvider.get());
        injectDisplayMessageViewTypeFactory(mAPricingSegmentsFragment, (MADisplayMessageViewTypeFactory) this.displayMessageViewTypeFactoryProvider.get());
        injectPricingSegmentsNavOutputs(mAPricingSegmentsFragment, (MAPricingSegmentsNavOutputs) this.pricingSegmentsNavOutputsProvider.get());
        injectAnalyticsHelper(mAPricingSegmentsFragment, (MAPricingSegmentsAnalyticsHelper) this.analyticsHelperProvider.get());
    }
}
