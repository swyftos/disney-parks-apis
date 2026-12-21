package com.go.disney.disneycruise.athome.ewcs;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class EwcsFetchConsentTokenTriggerUseCase_Factory implements Factory<EwcsFetchConsentTokenTriggerUseCase> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<ConsentTokenStorage> consentTokenStorageProvider;
    private final Provider<EwcsIntegrationCoordinator> coordinatorProvider;

    private EwcsFetchConsentTokenTriggerUseCase_Factory(Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<EwcsIntegrationCoordinator> coordinatorProvider, Provider<ConsentTokenStorage> consentTokenStorageProvider) {
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.coordinatorProvider = coordinatorProvider;
        this.consentTokenStorageProvider = consentTokenStorageProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EwcsFetchConsentTokenTriggerUseCase m317get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (EwcsIntegrationCoordinator) this.coordinatorProvider.get(), (ConsentTokenStorage) this.consentTokenStorageProvider.get());
    }

    public static EwcsFetchConsentTokenTriggerUseCase_Factory create(Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<EwcsIntegrationCoordinator> coordinatorProvider, Provider<ConsentTokenStorage> consentTokenStorageProvider) {
        return new EwcsFetchConsentTokenTriggerUseCase_Factory(authenticationManagerProvider, atHomeConfigPreferenceProvider, coordinatorProvider, consentTokenStorageProvider);
    }

    public static EwcsFetchConsentTokenTriggerUseCase newInstance(AuthenticationManager authenticationManager, AtHomeConfigPreference atHomeConfigPreference, EwcsIntegrationCoordinator coordinator, ConsentTokenStorage consentTokenStorage) {
        return new EwcsFetchConsentTokenTriggerUseCase(authenticationManager, atHomeConfigPreference, coordinator, consentTokenStorage);
    }
}
