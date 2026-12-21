package com.disney.cruise.disneycruise.viewmodels;

import com.disney.cruise.disneycruise.analytics.BottomNavigationAnalytics;
import com.disney.cruise.disneycruise.manager.BookableDataProvider;
import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import com.go.disney.disneycruise.util.OneTrustHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OnBoardFoundationActivityViewModelFactory_Factory implements Factory<OnBoardFoundationActivityViewModelFactory> {
    private final Provider<AtHomeToOnboardEmbarking> atHomeToOnboardEmbarkingProvider;
    private final Provider<BiometricsManager> biometricsManagerProvider;
    private final Provider<BookableDataProvider> bookableDataProvider;
    private final Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<OnBoardBookableSettings> onBoardBookableSettingsProvider;
    private final Provider<OneTrustHelper> oneTrustHelperProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<XControlRepository> xControlRepositoryProvider;

    private OnBoardFoundationActivityViewModelFactory_Factory(Provider<GuestData> guestDataProvider, Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider, Provider<BookableDataProvider> bookableDataProvider, Provider<OnBoardBookableSettings> onBoardBookableSettingsProvider, Provider<AtHomeToOnboardEmbarking> atHomeToOnboardEmbarkingProvider, Provider<BiometricsManager> biometricsManagerProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<XControlRepository> xControlRepositoryProvider, Provider<OneTrustHelper> oneTrustHelperProvider) {
        this.guestDataProvider = guestDataProvider;
        this.bottomNavigationAnalyticsProvider = bottomNavigationAnalyticsProvider;
        this.bookableDataProvider = bookableDataProvider;
        this.onBoardBookableSettingsProvider = onBoardBookableSettingsProvider;
        this.atHomeToOnboardEmbarkingProvider = atHomeToOnboardEmbarkingProvider;
        this.biometricsManagerProvider = biometricsManagerProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.xControlRepositoryProvider = xControlRepositoryProvider;
        this.oneTrustHelperProvider = oneTrustHelperProvider;
    }

    @Override // javax.inject.Provider
    public OnBoardFoundationActivityViewModelFactory get() {
        return newInstance(this.guestDataProvider.get(), this.bottomNavigationAnalyticsProvider.get(), this.bookableDataProvider.get(), this.onBoardBookableSettingsProvider.get(), this.atHomeToOnboardEmbarkingProvider.get(), this.biometricsManagerProvider.get(), this.remoteConfigProvider.get(), this.xControlRepositoryProvider.get(), this.oneTrustHelperProvider.get());
    }

    public static OnBoardFoundationActivityViewModelFactory_Factory create(Provider<GuestData> guestDataProvider, Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider, Provider<BookableDataProvider> bookableDataProvider, Provider<OnBoardBookableSettings> onBoardBookableSettingsProvider, Provider<AtHomeToOnboardEmbarking> atHomeToOnboardEmbarkingProvider, Provider<BiometricsManager> biometricsManagerProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<XControlRepository> xControlRepositoryProvider, Provider<OneTrustHelper> oneTrustHelperProvider) {
        return new OnBoardFoundationActivityViewModelFactory_Factory(guestDataProvider, bottomNavigationAnalyticsProvider, bookableDataProvider, onBoardBookableSettingsProvider, atHomeToOnboardEmbarkingProvider, biometricsManagerProvider, remoteConfigProvider, xControlRepositoryProvider, oneTrustHelperProvider);
    }

    public static OnBoardFoundationActivityViewModelFactory newInstance(GuestData guestData, BottomNavigationAnalytics bottomNavigationAnalytics, BookableDataProvider bookableDataProvider, OnBoardBookableSettings onBoardBookableSettings, AtHomeToOnboardEmbarking atHomeToOnboardEmbarking, BiometricsManager biometricsManager, RemoteConfig remoteConfig, XControlRepository xControlRepository, OneTrustHelper oneTrustHelper) {
        return new OnBoardFoundationActivityViewModelFactory(guestData, bottomNavigationAnalytics, bookableDataProvider, onBoardBookableSettings, atHomeToOnboardEmbarking, biometricsManager, remoteConfig, xControlRepository, oneTrustHelper);
    }
}
