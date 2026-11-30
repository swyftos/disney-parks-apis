package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.repository.FolioGjeRepository;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeFolioViewModel_Factory implements Factory<AtHomeFolioViewModel> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<CoroutineDispatcher> dispatcherProvider;
    private final Provider<FolioGjeRepository> folioGjeRepositoryProvider;

    private AtHomeFolioViewModel_Factory(Provider<FolioGjeRepository> folioGjeRepositoryProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.folioGjeRepositoryProvider = folioGjeRepositoryProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeFolioViewModel get() {
        return newInstance(this.folioGjeRepositoryProvider.get(), this.atHomeConfigPreferenceProvider.get(), this.dispatcherProvider.get());
    }

    public static AtHomeFolioViewModel_Factory create(Provider<FolioGjeRepository> folioGjeRepositoryProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new AtHomeFolioViewModel_Factory(folioGjeRepositoryProvider, atHomeConfigPreferenceProvider, dispatcherProvider);
    }

    public static AtHomeFolioViewModel newInstance(FolioGjeRepository folioGjeRepository, AtHomeConfigPreference atHomeConfigPreference, CoroutineDispatcher dispatcher) {
        return new AtHomeFolioViewModel(folioGjeRepository, atHomeConfigPreference, dispatcher);
    }
}
