package com.disney.ix.asset.domain.repository;

import com.disney.ix.asset.domain.service.GameAssetsRemoteService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class GameAssetsRepository_Factory implements Factory<GameAssetsRepository> {
    private final Provider<GameAssetsRemoteService> gameAssetsRemoteServiceProvider;

    private GameAssetsRepository_Factory(Provider<GameAssetsRemoteService> provider) {
        this.gameAssetsRemoteServiceProvider = provider;
    }

    @Override // javax.inject.Provider
    public GameAssetsRepository get() {
        return newInstance(this.gameAssetsRemoteServiceProvider.get());
    }

    public static GameAssetsRepository_Factory create(Provider<GameAssetsRemoteService> provider) {
        return new GameAssetsRepository_Factory(provider);
    }

    public static GameAssetsRepository newInstance(GameAssetsRemoteService gameAssetsRemoteService) {
        return new GameAssetsRepository(gameAssetsRemoteService);
    }
}
