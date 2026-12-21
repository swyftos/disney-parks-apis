package com.go.disney.disneycruise.onboard.content.feature.shiptips.di;

import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.ShipTipsRepository;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.viewmodel.ShipTipsViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory implements Factory<ShipTipsViewModelFactory> {
    private final DclOnBoardShipTipsModule module;
    private final Provider<ShipTipsRepository> repositoryProvider;

    private DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory(DclOnBoardShipTipsModule module, Provider<ShipTipsRepository> repositoryProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipTipsViewModelFactory m1315get() {
        return provideShipTipsViewModelFactory(this.module, (ShipTipsRepository) this.repositoryProvider.get());
    }

    public static DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory create(DclOnBoardShipTipsModule module, Provider<ShipTipsRepository> repositoryProvider) {
        return new DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory(module, repositoryProvider);
    }

    public static ShipTipsViewModelFactory provideShipTipsViewModelFactory(DclOnBoardShipTipsModule instance, ShipTipsRepository repository) {
        return (ShipTipsViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideShipTipsViewModelFactory(repository));
    }
}
