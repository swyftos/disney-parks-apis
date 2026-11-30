package com.disney.wdpro.ma.orion.ui.dead_end.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment_MembersInjector;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndFragmentV2_MembersInjector implements sk0.b<OrionDeadEndFragmentV2> {
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> headerHelperProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> pixelDimensionTransformerProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAViewModelFactory<OrionDeadEndViewModelV2>> viewModelFactoryProvider;

    private OrionDeadEndFragmentV2_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionDeadEndViewModelV2>> jVar5, j<MAHeaderHelper> jVar6, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar7) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.headerHelperProvider = jVar6;
        this.pixelDimensionTransformerProvider = jVar7;
    }

    public static sk0.b<OrionDeadEndFragmentV2> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionDeadEndViewModelV2>> jVar5, j<MAHeaderHelper> jVar6, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar7) {
        return new OrionDeadEndFragmentV2_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectHeaderHelper(OrionDeadEndFragmentV2 orionDeadEndFragmentV2, MAHeaderHelper mAHeaderHelper) {
        orionDeadEndFragmentV2.headerHelper = mAHeaderHelper;
    }

    public static void injectPixelDimensionTransformer(OrionDeadEndFragmentV2 orionDeadEndFragmentV2, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        orionDeadEndFragmentV2.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public static void injectViewModelFactory(OrionDeadEndFragmentV2 orionDeadEndFragmentV2, MAViewModelFactory<OrionDeadEndViewModelV2> mAViewModelFactory) {
        orionDeadEndFragmentV2.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionDeadEndFragmentV2 orionDeadEndFragmentV2) {
        OrionFragment_MembersInjector.injectRendererFactory(orionDeadEndFragmentV2, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(orionDeadEndFragmentV2, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(orionDeadEndFragmentV2, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(orionDeadEndFragmentV2, (o) this.crashHelperProvider.get());
        injectViewModelFactory(orionDeadEndFragmentV2, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectHeaderHelper(orionDeadEndFragmentV2, (MAHeaderHelper) this.headerHelperProvider.get());
        injectPixelDimensionTransformer(orionDeadEndFragmentV2, (MADimensionSpecTransformer) this.pixelDimensionTransformerProvider.get());
    }
}
