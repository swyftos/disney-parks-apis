package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import com.go.disney.disneycruise.util.OneTrustHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class EwcsIntegrationCoordinator_Factory implements Factory<EwcsIntegrationCoordinator> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<EwcsConsentTokenFetcher> consentTokenFetcherProvider;
    private final Provider<ConsentTokenStorage> consentTokenStorageProvider;
    private final Provider<OneTrustHelper> oneTrustHelperProvider;

    private EwcsIntegrationCoordinator_Factory(Provider<EwcsConsentTokenFetcher> consentTokenFetcherProvider, Provider<OneTrustHelper> oneTrustHelperProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ConsentTokenStorage> consentTokenStorageProvider) {
        this.consentTokenFetcherProvider = consentTokenFetcherProvider;
        this.oneTrustHelperProvider = oneTrustHelperProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.consentTokenStorageProvider = consentTokenStorageProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EwcsIntegrationCoordinator m319get() {
        return newInstance((EwcsConsentTokenFetcher) this.consentTokenFetcherProvider.get(), (OneTrustHelper) this.oneTrustHelperProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (ConsentTokenStorage) this.consentTokenStorageProvider.get());
    }

    public static EwcsIntegrationCoordinator_Factory create(Provider<EwcsConsentTokenFetcher> consentTokenFetcherProvider, Provider<OneTrustHelper> oneTrustHelperProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ConsentTokenStorage> consentTokenStorageProvider) {
        return new EwcsIntegrationCoordinator_Factory(consentTokenFetcherProvider, oneTrustHelperProvider, atHomeConfigPreferenceProvider, consentTokenStorageProvider);
    }

    public static EwcsIntegrationCoordinator newInstance(EwcsConsentTokenFetcher consentTokenFetcher, OneTrustHelper oneTrustHelper, AtHomeConfigPreference atHomeConfigPreference, ConsentTokenStorage consentTokenStorage) {
        return new EwcsIntegrationCoordinator(consentTokenFetcher, oneTrustHelper, atHomeConfigPreference, consentTokenStorage);
    }
}
