package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.analytics.AtHomeMagicBandGuideAnalytics;
import com.go.disney.disneycruise.athome.repository.AtHomeMagicBandGuideRepository;
import com.go.disney.disneycruise.deeplink.manager.ActionManager;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMagicBandGuideViewModel_Factory implements Factory<AtHomeMagicBandGuideViewModel> {
    private final Provider<ActionManager> actionManagerProvider;
    private final Provider<AtHomeMagicBandGuideAnalytics> atHomeMagicBandGuideAnalyticsProvider;
    private final Provider<DclRouter> dclRouterProvider;
    private final Provider<AtHomeMagicBandGuideRepository> magicBandGuideRepositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private AtHomeMagicBandGuideViewModel_Factory(Provider<AtHomeMagicBandGuideRepository> magicBandGuideRepositoryProvider, Provider<ResourceProvider> resourceProvider, Provider<AtHomeMagicBandGuideAnalytics> atHomeMagicBandGuideAnalyticsProvider, Provider<ActionManager> actionManagerProvider, Provider<DclRouter> dclRouterProvider) {
        this.magicBandGuideRepositoryProvider = magicBandGuideRepositoryProvider;
        this.resourceProvider = resourceProvider;
        this.atHomeMagicBandGuideAnalyticsProvider = atHomeMagicBandGuideAnalyticsProvider;
        this.actionManagerProvider = actionManagerProvider;
        this.dclRouterProvider = dclRouterProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeMagicBandGuideViewModel get() {
        return newInstance(this.magicBandGuideRepositoryProvider.get(), this.resourceProvider.get(), this.atHomeMagicBandGuideAnalyticsProvider.get(), this.actionManagerProvider.get(), this.dclRouterProvider.get());
    }

    public static AtHomeMagicBandGuideViewModel_Factory create(Provider<AtHomeMagicBandGuideRepository> magicBandGuideRepositoryProvider, Provider<ResourceProvider> resourceProvider, Provider<AtHomeMagicBandGuideAnalytics> atHomeMagicBandGuideAnalyticsProvider, Provider<ActionManager> actionManagerProvider, Provider<DclRouter> dclRouterProvider) {
        return new AtHomeMagicBandGuideViewModel_Factory(magicBandGuideRepositoryProvider, resourceProvider, atHomeMagicBandGuideAnalyticsProvider, actionManagerProvider, dclRouterProvider);
    }

    public static AtHomeMagicBandGuideViewModel newInstance(AtHomeMagicBandGuideRepository magicBandGuideRepository, ResourceProvider resourceProvider, AtHomeMagicBandGuideAnalytics atHomeMagicBandGuideAnalytics, ActionManager actionManager, DclRouter dclRouter) {
        return new AtHomeMagicBandGuideViewModel(magicBandGuideRepository, resourceProvider, atHomeMagicBandGuideAnalytics, actionManager, dclRouter);
    }
}
