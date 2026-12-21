package com.go.disney.disneycruise.onboard.di;

import com.disney.ix.asset.domain.service.GameAssetsRemoteService;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGameAssetsRemoteServiceFactory implements Factory<GameAssetsRemoteService> {
    private final DclOnBoardCommonsModule module;
    private final Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider;

    private DclOnBoardCommonsModule_ProvideGameAssetsRemoteServiceFactory(DclOnBoardCommonsModule module, Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        this.module = module;
        this.playRemoteConfigManagerProvider = playRemoteConfigManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GameAssetsRemoteService m1383get() {
        return provideGameAssetsRemoteService(this.module, (PlayRemoteConfigManager) this.playRemoteConfigManagerProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGameAssetsRemoteServiceFactory create(DclOnBoardCommonsModule module, Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        return new DclOnBoardCommonsModule_ProvideGameAssetsRemoteServiceFactory(module, playRemoteConfigManagerProvider);
    }

    public static GameAssetsRemoteService provideGameAssetsRemoteService(DclOnBoardCommonsModule instance, PlayRemoteConfigManager playRemoteConfigManager) {
        return (GameAssetsRemoteService) Preconditions.checkNotNullFromProvides(instance.provideGameAssetsRemoteService(playRemoteConfigManager));
    }
}
