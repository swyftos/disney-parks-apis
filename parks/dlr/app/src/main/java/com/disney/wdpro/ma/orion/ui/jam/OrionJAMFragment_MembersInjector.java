package com.disney.wdpro.ma.orion.ui.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.jam.MAJamSectionResolutionsViewBuilder;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionJAMFragment_MembersInjector implements sk0.b<OrionJAMFragment> {
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAJamSectionResolutionsViewBuilder> resolutionsViewBuilderProvider;
    private final j<OrionJamScreenConfig> screenConfigProvider;
    private final j<MAViewModelFactory<OrionJamViewModel>> viewModelFactoryProvider;

    private OrionJAMFragment_MembersInjector(j<MAViewModelFactory<OrionJamViewModel>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<OrionJamScreenConfig> jVar4, j<MAJamSectionResolutionsViewBuilder> jVar5, j<o> jVar6) {
        this.viewModelFactoryProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.screenConfigProvider = jVar4;
        this.resolutionsViewBuilderProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static sk0.b<OrionJAMFragment> create(j<MAViewModelFactory<OrionJamViewModel>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<OrionJamScreenConfig> jVar4, j<MAJamSectionResolutionsViewBuilder> jVar5, j<o> jVar6) {
        return new OrionJAMFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectBannerFactory(OrionJAMFragment orionJAMFragment, BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        orionJAMFragment.bannerFactory = bannerFactory;
    }

    public static void injectCrashHelper(OrionJAMFragment orionJAMFragment, o oVar) {
        orionJAMFragment.crashHelper = oVar;
    }

    public static void injectRendererFactory(OrionJAMFragment orionJAMFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionJAMFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectResolutionsViewBuilder(OrionJAMFragment orionJAMFragment, MAJamSectionResolutionsViewBuilder mAJamSectionResolutionsViewBuilder) {
        orionJAMFragment.resolutionsViewBuilder = mAJamSectionResolutionsViewBuilder;
    }

    public static void injectScreenConfig(OrionJAMFragment orionJAMFragment, OrionJamScreenConfig orionJamScreenConfig) {
        orionJAMFragment.screenConfig = orionJamScreenConfig;
    }

    public static void injectViewModelFactory(OrionJAMFragment orionJAMFragment, MAViewModelFactory<OrionJamViewModel> mAViewModelFactory) {
        orionJAMFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionJAMFragment orionJAMFragment) {
        injectViewModelFactory(orionJAMFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectRendererFactory(orionJAMFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectBannerFactory(orionJAMFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectScreenConfig(orionJAMFragment, (OrionJamScreenConfig) this.screenConfigProvider.get());
        injectResolutionsViewBuilder(orionJAMFragment, (MAJamSectionResolutionsViewBuilder) this.resolutionsViewBuilderProvider.get());
        injectCrashHelper(orionJAMFragment, (o) this.crashHelperProvider.get());
    }
}
