package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.repository.FolioGjeRepository;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeFolioViewModelFactory_Factory implements Factory<AtHomeFolioViewModelFactory> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<CoroutineDispatcher> dispatcherProvider;
    private final Provider<FolioGjeRepository> folioGjeRepositoryProvider;

    private AtHomeFolioViewModelFactory_Factory(Provider<FolioGjeRepository> folioGjeRepositoryProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.folioGjeRepositoryProvider = folioGjeRepositoryProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeFolioViewModelFactory m514get() {
        return newInstance((FolioGjeRepository) this.folioGjeRepositoryProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (CoroutineDispatcher) this.dispatcherProvider.get());
    }

    public static AtHomeFolioViewModelFactory_Factory create(Provider<FolioGjeRepository> folioGjeRepositoryProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new AtHomeFolioViewModelFactory_Factory(folioGjeRepositoryProvider, atHomeConfigPreferenceProvider, dispatcherProvider);
    }

    public static AtHomeFolioViewModelFactory newInstance(FolioGjeRepository folioGjeRepository, AtHomeConfigPreference atHomeConfigPreference, CoroutineDispatcher dispatcher) {
        return new AtHomeFolioViewModelFactory(folioGjeRepository, atHomeConfigPreference, dispatcher);
    }
}
