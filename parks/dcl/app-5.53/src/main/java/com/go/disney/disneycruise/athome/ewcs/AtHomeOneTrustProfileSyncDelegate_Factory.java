package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import com.go.disney.disneycruise.util.OneTrustProfileSyncDelegateHolder;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeOneTrustProfileSyncDelegate_Factory implements Factory<AtHomeOneTrustProfileSyncDelegate> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<ConsentTokenStorage> consentTokenStorageProvider;
    private final Provider<EwcsIntegrationCoordinator> coordinatorProvider;
    private final Provider<OneTrustProfileSyncDelegateHolder> delegateHolderProvider;

    private AtHomeOneTrustProfileSyncDelegate_Factory(Provider<EwcsIntegrationCoordinator> coordinatorProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ConsentTokenStorage> consentTokenStorageProvider, Provider<OneTrustProfileSyncDelegateHolder> delegateHolderProvider) {
        this.coordinatorProvider = coordinatorProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.consentTokenStorageProvider = consentTokenStorageProvider;
        this.delegateHolderProvider = delegateHolderProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeOneTrustProfileSyncDelegate m314get() {
        return newInstance((EwcsIntegrationCoordinator) this.coordinatorProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (ConsentTokenStorage) this.consentTokenStorageProvider.get(), (OneTrustProfileSyncDelegateHolder) this.delegateHolderProvider.get());
    }

    public static AtHomeOneTrustProfileSyncDelegate_Factory create(Provider<EwcsIntegrationCoordinator> coordinatorProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ConsentTokenStorage> consentTokenStorageProvider, Provider<OneTrustProfileSyncDelegateHolder> delegateHolderProvider) {
        return new AtHomeOneTrustProfileSyncDelegate_Factory(coordinatorProvider, atHomeConfigPreferenceProvider, consentTokenStorageProvider, delegateHolderProvider);
    }

    public static AtHomeOneTrustProfileSyncDelegate newInstance(EwcsIntegrationCoordinator coordinator, AtHomeConfigPreference atHomeConfigPreference, ConsentTokenStorage consentTokenStorage, OneTrustProfileSyncDelegateHolder delegateHolder) {
        return new AtHomeOneTrustProfileSyncDelegate(coordinator, atHomeConfigPreference, consentTokenStorage, delegateHolder);
    }
}
