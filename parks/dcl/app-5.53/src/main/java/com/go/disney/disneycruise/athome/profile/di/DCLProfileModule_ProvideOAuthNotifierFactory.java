package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator;
import com.go.disney.disneycruise.athome.profile.usecase.ReinitOneTrustWithCountryUseCase;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.um.UMManager;
import com.go.disney.disneycruise.athome.um.UMNotificationSyncHelper;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.OneTrustHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideOAuthNotifierFactory implements Factory<OAuthNotifier> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<EwcsIntegrationCoordinator> ewcsIntegrationCoordinatorProvider;
    private final DCLProfileModule module;
    private final Provider<AuthenticationListener> notificationAuthenticationListenerProvider;
    private final Provider<OneTrustHelper> oneTrustHelperProvider;
    private final Provider<ReinitOneTrustWithCountryUseCase> reinitOneTrustWithCountryUseCaseProvider;
    private final Provider<ReservationsRepository> reservationsRepositoryProvider;
    private final Provider<UMManager> umManagerProvider;
    private final Provider<UMNotificationSyncHelper> umNotificationSyncHelperProvider;

    private DCLProfileModule_ProvideOAuthNotifierFactory(DCLProfileModule module, Provider<AuthenticationManager> authenticationManagerProvider, Provider<UMManager> umManagerProvider, Provider<UMNotificationSyncHelper> umNotificationSyncHelperProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ReservationsRepository> reservationsRepositoryProvider, Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ReinitOneTrustWithCountryUseCase> reinitOneTrustWithCountryUseCaseProvider, Provider<EwcsIntegrationCoordinator> ewcsIntegrationCoordinatorProvider, Provider<OneTrustHelper> oneTrustHelperProvider, Provider<AuthenticationListener> notificationAuthenticationListenerProvider) {
        this.module = module;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.umManagerProvider = umManagerProvider;
        this.umNotificationSyncHelperProvider = umNotificationSyncHelperProvider;
        this.apiHeaderProvider = apiHeaderProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.reservationsRepositoryProvider = reservationsRepositoryProvider;
        this.atHomeToOnboardDataSourceProvider = atHomeToOnboardDataSourceProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.reinitOneTrustWithCountryUseCaseProvider = reinitOneTrustWithCountryUseCaseProvider;
        this.ewcsIntegrationCoordinatorProvider = ewcsIntegrationCoordinatorProvider;
        this.oneTrustHelperProvider = oneTrustHelperProvider;
        this.notificationAuthenticationListenerProvider = notificationAuthenticationListenerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OAuthNotifier m436get() {
        return provideOAuthNotifier(this.module, (AuthenticationManager) this.authenticationManagerProvider.get(), (UMManager) this.umManagerProvider.get(), (UMNotificationSyncHelper) this.umNotificationSyncHelperProvider.get(), (ApiHeaderProvider) this.apiHeaderProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (ReservationsRepository) this.reservationsRepositoryProvider.get(), (AtHomeToOnboardDataSource) this.atHomeToOnboardDataSourceProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (ReinitOneTrustWithCountryUseCase) this.reinitOneTrustWithCountryUseCaseProvider.get(), (EwcsIntegrationCoordinator) this.ewcsIntegrationCoordinatorProvider.get(), (OneTrustHelper) this.oneTrustHelperProvider.get(), (AuthenticationListener) this.notificationAuthenticationListenerProvider.get());
    }

    public static DCLProfileModule_ProvideOAuthNotifierFactory create(DCLProfileModule module, Provider<AuthenticationManager> authenticationManagerProvider, Provider<UMManager> umManagerProvider, Provider<UMNotificationSyncHelper> umNotificationSyncHelperProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ReservationsRepository> reservationsRepositoryProvider, Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ReinitOneTrustWithCountryUseCase> reinitOneTrustWithCountryUseCaseProvider, Provider<EwcsIntegrationCoordinator> ewcsIntegrationCoordinatorProvider, Provider<OneTrustHelper> oneTrustHelperProvider, Provider<AuthenticationListener> notificationAuthenticationListenerProvider) {
        return new DCLProfileModule_ProvideOAuthNotifierFactory(module, authenticationManagerProvider, umManagerProvider, umNotificationSyncHelperProvider, apiHeaderProvider, atHomeAnalyticsProvider, reservationsRepositoryProvider, atHomeToOnboardDataSourceProvider, atHomeConfigPreferenceProvider, reinitOneTrustWithCountryUseCaseProvider, ewcsIntegrationCoordinatorProvider, oneTrustHelperProvider, notificationAuthenticationListenerProvider);
    }

    public static OAuthNotifier provideOAuthNotifier(DCLProfileModule instance, AuthenticationManager authenticationManager, UMManager umManager, UMNotificationSyncHelper umNotificationSyncHelper, ApiHeaderProvider apiHeaderProvider, AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, AtHomeToOnboardDataSource atHomeToOnboardDataSource, AtHomeConfigPreference atHomeConfigPreference, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase, EwcsIntegrationCoordinator ewcsIntegrationCoordinator, OneTrustHelper oneTrustHelper, AuthenticationListener notificationAuthenticationListener) {
        return (OAuthNotifier) Preconditions.checkNotNullFromProvides(instance.provideOAuthNotifier(authenticationManager, umManager, umNotificationSyncHelper, apiHeaderProvider, atHomeAnalytics, reservationsRepository, atHomeToOnboardDataSource, atHomeConfigPreference, reinitOneTrustWithCountryUseCase, ewcsIntegrationCoordinator, oneTrustHelper, notificationAuthenticationListener));
    }
}
