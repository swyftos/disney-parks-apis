package com.go.disney.disneycruise.athome.profile.usecase;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator;
import com.go.disney.disneycruise.athome.profile.ProfileEventHandler;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.OneTrustHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ReinitOneTrustWithCountryUseCase_Factory implements Factory<ReinitOneTrustWithCountryUseCase> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<EwcsIntegrationCoordinator> ewcsIntegrationCoordinatorProvider;
    private final Provider<OneTrustHelper> oneTrustHelperProvider;
    private final Provider<ProfileEventHandler> profileEventHandlerProvider;

    private ReinitOneTrustWithCountryUseCase_Factory(Provider<AuthenticationManager> authenticationManagerProvider, Provider<ProfileEventHandler> profileEventHandlerProvider, Provider<OneTrustHelper> oneTrustHelperProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<EwcsIntegrationCoordinator> ewcsIntegrationCoordinatorProvider) {
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.profileEventHandlerProvider = profileEventHandlerProvider;
        this.oneTrustHelperProvider = oneTrustHelperProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.ewcsIntegrationCoordinatorProvider = ewcsIntegrationCoordinatorProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReinitOneTrustWithCountryUseCase m467get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), this.profileEventHandlerProvider, (OneTrustHelper) this.oneTrustHelperProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (EwcsIntegrationCoordinator) this.ewcsIntegrationCoordinatorProvider.get());
    }

    public static ReinitOneTrustWithCountryUseCase_Factory create(Provider<AuthenticationManager> authenticationManagerProvider, Provider<ProfileEventHandler> profileEventHandlerProvider, Provider<OneTrustHelper> oneTrustHelperProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<EwcsIntegrationCoordinator> ewcsIntegrationCoordinatorProvider) {
        return new ReinitOneTrustWithCountryUseCase_Factory(authenticationManagerProvider, profileEventHandlerProvider, oneTrustHelperProvider, atHomeConfigPreferenceProvider, ewcsIntegrationCoordinatorProvider);
    }

    public static ReinitOneTrustWithCountryUseCase newInstance(AuthenticationManager authenticationManager, javax.inject.Provider<ProfileEventHandler> profileEventHandlerProvider, OneTrustHelper oneTrustHelper, AtHomeConfigPreference atHomeConfigPreference, EwcsIntegrationCoordinator ewcsIntegrationCoordinator) {
        return new ReinitOneTrustWithCountryUseCase(authenticationManager, profileEventHandlerProvider, oneTrustHelper, atHomeConfigPreference, ewcsIntegrationCoordinator);
    }
}
