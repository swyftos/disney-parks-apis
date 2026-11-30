package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.repository.FolioGjeRepository;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeFolioViewModelFactory_Factory implements Factory<AtHomeFolioViewModelFactory> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<CoroutineDispatcher> dispatcherProvider;
    private final Provider<FolioGjeRepository> folioGjeRepositoryProvider;

    private AtHomeFolioViewModelFactory_Factory(Provider<FolioGjeRepository> folioGjeRepositoryProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.folioGjeRepositoryProvider = folioGjeRepositoryProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeFolioViewModelFactory get() {
        return newInstance(this.folioGjeRepositoryProvider.get(), this.atHomeConfigPreferenceProvider.get(), this.dispatcherProvider.get());
    }

    public static AtHomeFolioViewModelFactory_Factory create(Provider<FolioGjeRepository> folioGjeRepositoryProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new AtHomeFolioViewModelFactory_Factory(folioGjeRepositoryProvider, atHomeConfigPreferenceProvider, dispatcherProvider);
    }

    public static AtHomeFolioViewModelFactory newInstance(FolioGjeRepository folioGjeRepository, AtHomeConfigPreference atHomeConfigPreference, CoroutineDispatcher dispatcher) {
        return new AtHomeFolioViewModelFactory(folioGjeRepository, atHomeConfigPreference, dispatcher);
    }
}
