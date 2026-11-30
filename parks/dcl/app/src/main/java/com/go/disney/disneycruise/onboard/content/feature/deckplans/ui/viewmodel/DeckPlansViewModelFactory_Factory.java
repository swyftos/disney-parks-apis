package com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.viewmodel;

import com.go.disney.disneycruise.onboard.content.feature.deckplans.data.DeckPlansRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DeckPlansViewModelFactory_Factory implements Factory<DeckPlansViewModelFactory> {
    private final Provider<DeckPlansRepository> repositoryProvider;

    private DeckPlansViewModelFactory_Factory(Provider<DeckPlansRepository> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider
    public DeckPlansViewModelFactory get() {
        return newInstance(this.repositoryProvider.get());
    }

    public static DeckPlansViewModelFactory_Factory create(Provider<DeckPlansRepository> repositoryProvider) {
        return new DeckPlansViewModelFactory_Factory(repositoryProvider);
    }

    public static DeckPlansViewModelFactory newInstance(DeckPlansRepository repository) {
        return new DeckPlansViewModelFactory(repository);
    }
}
