package com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.viewmodel;

import com.go.disney.disneycruise.onboard.content.feature.deckplans.data.DeckPlansRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeckPlansViewModelFactory_Factory implements Factory<DeckPlansViewModelFactory> {
    private final Provider<DeckPlansRepository> repositoryProvider;

    private DeckPlansViewModelFactory_Factory(Provider<DeckPlansRepository> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeckPlansViewModelFactory m1278get() {
        return newInstance((DeckPlansRepository) this.repositoryProvider.get());
    }

    public static DeckPlansViewModelFactory_Factory create(Provider<DeckPlansRepository> repositoryProvider) {
        return new DeckPlansViewModelFactory_Factory(repositoryProvider);
    }

    public static DeckPlansViewModelFactory newInstance(DeckPlansRepository repository) {
        return new DeckPlansViewModelFactory(repository);
    }
}
