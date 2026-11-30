package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import com.disney.wdpro.ma.orion.hub.OrionHubViewModel;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.navigation.OrionParkSelectorScreenNavigator;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceTimeFragment_MembersInjector implements sk0.b<OrionExperienceTimeFragment> {
    private final tk0.j<MAAccessibilityManager> accessibilityManagerProvider;
    private final tk0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final tk0.j<OrionHubActions> orionHubActionsProvider;
    private final tk0.j<MAViewModelFactory<OrionHubViewModel>> orionHubViewModelFactoryProvider;
    private final tk0.j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final tk0.j<OrionParkSelectorScreenNavigator> parkSelectorScreenNavigatorProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<MAViewModelFactory<OrionExperienceViewModel>> viewModelFactoryProvider;

    private OrionExperienceTimeFragment_MembersInjector(tk0.j<MAViewModelFactory<OrionExperienceViewModel>> jVar, tk0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar2, tk0.j<MAViewModelFactory<OrionHubViewModel>> jVar3, tk0.j<OrionHubActions> jVar4, tk0.j<MAAssetTypeRendererFactory> jVar5, tk0.j<MAAccessibilityManager> jVar6, tk0.j<OrionParkSelectorScreenNavigator> jVar7, tk0.j<MAParkAppConfiguration> jVar8) {
        this.viewModelFactoryProvider = jVar;
        this.bannerFactoryProvider = jVar2;
        this.orionHubViewModelFactoryProvider = jVar3;
        this.orionHubActionsProvider = jVar4;
        this.rendererFactoryProvider = jVar5;
        this.accessibilityManagerProvider = jVar6;
        this.parkSelectorScreenNavigatorProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
    }

    public static sk0.b<OrionExperienceTimeFragment> create(tk0.j<MAViewModelFactory<OrionExperienceViewModel>> jVar, tk0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar2, tk0.j<MAViewModelFactory<OrionHubViewModel>> jVar3, tk0.j<OrionHubActions> jVar4, tk0.j<MAAssetTypeRendererFactory> jVar5, tk0.j<MAAccessibilityManager> jVar6, tk0.j<OrionParkSelectorScreenNavigator> jVar7, tk0.j<MAParkAppConfiguration> jVar8) {
        return new OrionExperienceTimeFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectAccessibilityManager(OrionExperienceTimeFragment orionExperienceTimeFragment, MAAccessibilityManager mAAccessibilityManager) {
        orionExperienceTimeFragment.accessibilityManager = mAAccessibilityManager;
    }

    public static void injectBannerFactory(OrionExperienceTimeFragment orionExperienceTimeFragment, BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        orionExperienceTimeFragment.bannerFactory = bannerFactory;
    }

    public static void injectOrionHubActions(OrionExperienceTimeFragment orionExperienceTimeFragment, OrionHubActions orionHubActions) {
        orionExperienceTimeFragment.orionHubActions = orionHubActions;
    }

    public static void injectOrionHubViewModelFactory(OrionExperienceTimeFragment orionExperienceTimeFragment, MAViewModelFactory<OrionHubViewModel> mAViewModelFactory) {
        orionExperienceTimeFragment.orionHubViewModelFactory = mAViewModelFactory;
    }

    public static void injectParkAppConfiguration(OrionExperienceTimeFragment orionExperienceTimeFragment, MAParkAppConfiguration mAParkAppConfiguration) {
        orionExperienceTimeFragment.parkAppConfiguration = mAParkAppConfiguration;
    }

    public static void injectParkSelectorScreenNavigator(OrionExperienceTimeFragment orionExperienceTimeFragment, OrionParkSelectorScreenNavigator orionParkSelectorScreenNavigator) {
        orionExperienceTimeFragment.parkSelectorScreenNavigator = orionParkSelectorScreenNavigator;
    }

    public static void injectRendererFactory(OrionExperienceTimeFragment orionExperienceTimeFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionExperienceTimeFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectViewModelFactory(OrionExperienceTimeFragment orionExperienceTimeFragment, MAViewModelFactory<OrionExperienceViewModel> mAViewModelFactory) {
        orionExperienceTimeFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionExperienceTimeFragment orionExperienceTimeFragment) {
        injectViewModelFactory(orionExperienceTimeFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectBannerFactory(orionExperienceTimeFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectOrionHubViewModelFactory(orionExperienceTimeFragment, (MAViewModelFactory) this.orionHubViewModelFactoryProvider.get());
        injectOrionHubActions(orionExperienceTimeFragment, (OrionHubActions) this.orionHubActionsProvider.get());
        injectRendererFactory(orionExperienceTimeFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectAccessibilityManager(orionExperienceTimeFragment, (MAAccessibilityManager) this.accessibilityManagerProvider.get());
        injectParkSelectorScreenNavigator(orionExperienceTimeFragment, (OrionParkSelectorScreenNavigator) this.parkSelectorScreenNavigatorProvider.get());
        injectParkAppConfiguration(orionExperienceTimeFragment, (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
