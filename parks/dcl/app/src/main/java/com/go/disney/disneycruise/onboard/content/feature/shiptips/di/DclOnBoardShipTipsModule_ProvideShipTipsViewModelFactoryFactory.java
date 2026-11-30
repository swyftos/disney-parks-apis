package com.go.disney.disneycruise.onboard.content.feature.shiptips.di;

import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.ShipTipsRepository;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.viewmodel.ShipTipsViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory implements Factory<ShipTipsViewModelFactory> {
    private final DclOnBoardShipTipsModule module;
    private final Provider<ShipTipsRepository> repositoryProvider;

    private DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory(DclOnBoardShipTipsModule module, Provider<ShipTipsRepository> repositoryProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider
    public ShipTipsViewModelFactory get() {
        return provideShipTipsViewModelFactory(this.module, this.repositoryProvider.get());
    }

    public static DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory create(DclOnBoardShipTipsModule module, Provider<ShipTipsRepository> repositoryProvider) {
        return new DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory(module, repositoryProvider);
    }

    public static ShipTipsViewModelFactory provideShipTipsViewModelFactory(DclOnBoardShipTipsModule instance, ShipTipsRepository repository) {
        return (ShipTipsViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideShipTipsViewModelFactory(repository));
    }
}
