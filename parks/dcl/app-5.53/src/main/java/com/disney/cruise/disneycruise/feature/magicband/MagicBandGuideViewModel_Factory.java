package com.disney.cruise.disneycruise.feature.magicband;

import com.disney.cruise.disneycruise.analytics.Template415Analytics;
import com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MagicBandGuideViewModel_Factory implements Factory<MagicBandGuideViewModel> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<CoroutineDispatcher> defaultDispatcherProvider;
    private final Provider<Template415Analytics> landingAnalyticsProvider;
    private final Provider<MagicBandGuideRepository> magicBandGuideRepositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private MagicBandGuideViewModel_Factory(Provider<Template415Analytics> landingAnalyticsProvider, Provider<ResourceProvider> resourceProvider, Provider<MagicBandGuideRepository> magicBandGuideRepositoryProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider) {
        this.landingAnalyticsProvider = landingAnalyticsProvider;
        this.resourceProvider = resourceProvider;
        this.magicBandGuideRepositoryProvider = magicBandGuideRepositoryProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.defaultDispatcherProvider = defaultDispatcherProvider;
    }

    @Override // javax.inject.Provider
    public MagicBandGuideViewModel get() {
        return newInstance(this.landingAnalyticsProvider.get(), this.resourceProvider.get(), this.magicBandGuideRepositoryProvider.get(), this.appMetricsHelperProvider.get(), this.defaultDispatcherProvider.get());
    }

    public static MagicBandGuideViewModel_Factory create(Provider<Template415Analytics> landingAnalyticsProvider, Provider<ResourceProvider> resourceProvider, Provider<MagicBandGuideRepository> magicBandGuideRepositoryProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider) {
        return new MagicBandGuideViewModel_Factory(landingAnalyticsProvider, resourceProvider, magicBandGuideRepositoryProvider, appMetricsHelperProvider, defaultDispatcherProvider);
    }

    public static MagicBandGuideViewModel newInstance(Template415Analytics landingAnalytics, ResourceProvider resourceProvider, MagicBandGuideRepository magicBandGuideRepository, AppMetricsHelper appMetricsHelper, CoroutineDispatcher defaultDispatcher) {
        return new MagicBandGuideViewModel(landingAnalytics, resourceProvider, magicBandGuideRepository, appMetricsHelper, defaultDispatcher);
    }
}
