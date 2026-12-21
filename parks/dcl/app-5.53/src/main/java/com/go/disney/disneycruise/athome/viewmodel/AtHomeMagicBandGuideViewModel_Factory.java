package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.analytics.AtHomeMagicBandGuideAnalytics;
import com.go.disney.disneycruise.athome.repository.AtHomeMagicBandGuideRepository;
import com.go.disney.disneycruise.deeplink.manager.ActionManager;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeMagicBandGuideViewModel m520get() {
        return newInstance((AtHomeMagicBandGuideRepository) this.magicBandGuideRepositoryProvider.get(), (ResourceProvider) this.resourceProvider.get(), (AtHomeMagicBandGuideAnalytics) this.atHomeMagicBandGuideAnalyticsProvider.get(), (ActionManager) this.actionManagerProvider.get(), (DclRouter) this.dclRouterProvider.get());
    }

    public static AtHomeMagicBandGuideViewModel_Factory create(Provider<AtHomeMagicBandGuideRepository> magicBandGuideRepositoryProvider, Provider<ResourceProvider> resourceProvider, Provider<AtHomeMagicBandGuideAnalytics> atHomeMagicBandGuideAnalyticsProvider, Provider<ActionManager> actionManagerProvider, Provider<DclRouter> dclRouterProvider) {
        return new AtHomeMagicBandGuideViewModel_Factory(magicBandGuideRepositoryProvider, resourceProvider, atHomeMagicBandGuideAnalyticsProvider, actionManagerProvider, dclRouterProvider);
    }

    public static AtHomeMagicBandGuideViewModel newInstance(AtHomeMagicBandGuideRepository magicBandGuideRepository, ResourceProvider resourceProvider, AtHomeMagicBandGuideAnalytics atHomeMagicBandGuideAnalytics, ActionManager actionManager, DclRouter dclRouter) {
        return new AtHomeMagicBandGuideViewModel(magicBandGuideRepository, resourceProvider, atHomeMagicBandGuideAnalytics, actionManager, dclRouter);
    }
}
