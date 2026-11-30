package com.disney.wdpro.ma.orion.ui.select_time;

import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectTimeScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeFragment_MembersInjector implements sk0.b<OrionSelectATimeFragment> {
    private final tk0.j<MAAccessibilityManager> accessibilityManagerProvider;
    private final tk0.j<MAAssetTypeRendererFactory> assetRendererFactoryProvider;
    private final tk0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<OrionSelectTimeScreenConfig> screenConfigProvider;
    private final tk0.j<MAViewModelFactory<OrionSelectATimeViewModel>> viewModelFactoryProvider;

    private OrionSelectATimeFragment_MembersInjector(tk0.j<MAViewModelFactory<OrionSelectATimeViewModel>> jVar, tk0.j<MAAssetTypeRendererFactory> jVar2, tk0.j<OrionSelectTimeScreenConfig> jVar3, tk0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar4, tk0.j<MAAccessibilityManager> jVar5, tk0.j<com.disney.wdpro.analytics.o> jVar6) {
        this.viewModelFactoryProvider = jVar;
        this.assetRendererFactoryProvider = jVar2;
        this.screenConfigProvider = jVar3;
        this.bannerFactoryProvider = jVar4;
        this.accessibilityManagerProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static sk0.b<OrionSelectATimeFragment> create(tk0.j<MAViewModelFactory<OrionSelectATimeViewModel>> jVar, tk0.j<MAAssetTypeRendererFactory> jVar2, tk0.j<OrionSelectTimeScreenConfig> jVar3, tk0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar4, tk0.j<MAAccessibilityManager> jVar5, tk0.j<com.disney.wdpro.analytics.o> jVar6) {
        return new OrionSelectATimeFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectAccessibilityManager(OrionSelectATimeFragment orionSelectATimeFragment, MAAccessibilityManager mAAccessibilityManager) {
        orionSelectATimeFragment.accessibilityManager = mAAccessibilityManager;
    }

    public static void injectAssetRendererFactory(OrionSelectATimeFragment orionSelectATimeFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionSelectATimeFragment.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectBannerFactory(OrionSelectATimeFragment orionSelectATimeFragment, BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        orionSelectATimeFragment.bannerFactory = bannerFactory;
    }

    public static void injectCrashHelper(OrionSelectATimeFragment orionSelectATimeFragment, com.disney.wdpro.analytics.o oVar) {
        orionSelectATimeFragment.crashHelper = oVar;
    }

    public static void injectScreenConfig(OrionSelectATimeFragment orionSelectATimeFragment, OrionSelectTimeScreenConfig orionSelectTimeScreenConfig) {
        orionSelectATimeFragment.screenConfig = orionSelectTimeScreenConfig;
    }

    public static void injectViewModelFactory(OrionSelectATimeFragment orionSelectATimeFragment, MAViewModelFactory<OrionSelectATimeViewModel> mAViewModelFactory) {
        orionSelectATimeFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionSelectATimeFragment orionSelectATimeFragment) {
        injectViewModelFactory(orionSelectATimeFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectAssetRendererFactory(orionSelectATimeFragment, (MAAssetTypeRendererFactory) this.assetRendererFactoryProvider.get());
        injectScreenConfig(orionSelectATimeFragment, (OrionSelectTimeScreenConfig) this.screenConfigProvider.get());
        injectBannerFactory(orionSelectATimeFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectAccessibilityManager(orionSelectATimeFragment, (MAAccessibilityManager) this.accessibilityManagerProvider.get());
        injectCrashHelper(orionSelectATimeFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
