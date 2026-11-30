package com.disney.wdpro.ma.orion.ui.dead_end;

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
public final class OrionDeadEndFragment_MembersInjector implements sk0.b<OrionDeadEndFragment> {
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> headerHelperProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> pixelDimensionTransformerProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAViewModelFactory<OrionDeadEndViewModel>> viewModelFactoryProvider;

    private OrionDeadEndFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionDeadEndViewModel>> jVar5, j<MAHeaderHelper> jVar6, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar7) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.headerHelperProvider = jVar6;
        this.pixelDimensionTransformerProvider = jVar7;
    }

    public static sk0.b<OrionDeadEndFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionDeadEndViewModel>> jVar5, j<MAHeaderHelper> jVar6, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar7) {
        return new OrionDeadEndFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectHeaderHelper(OrionDeadEndFragment orionDeadEndFragment, MAHeaderHelper mAHeaderHelper) {
        orionDeadEndFragment.headerHelper = mAHeaderHelper;
    }

    public static void injectPixelDimensionTransformer(OrionDeadEndFragment orionDeadEndFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        orionDeadEndFragment.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public static void injectViewModelFactory(OrionDeadEndFragment orionDeadEndFragment, MAViewModelFactory<OrionDeadEndViewModel> mAViewModelFactory) {
        orionDeadEndFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionDeadEndFragment orionDeadEndFragment) {
        OrionFragment_MembersInjector.injectRendererFactory(orionDeadEndFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(orionDeadEndFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(orionDeadEndFragment, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(orionDeadEndFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(orionDeadEndFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectHeaderHelper(orionDeadEndFragment, (MAHeaderHelper) this.headerHelperProvider.get());
        injectPixelDimensionTransformer(orionDeadEndFragment, (MADimensionSpecTransformer) this.pixelDimensionTransformerProvider.get());
    }
}
