package com.go.disney.disneycruise.onboard.di;

import com.disney.ix.asset.domain.service.GameAssetsRemoteService;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGameAssetsRemoteServiceFactory implements Factory<GameAssetsRemoteService> {
    private final DclOnBoardCommonsModule module;
    private final Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider;

    private DclOnBoardCommonsModule_ProvideGameAssetsRemoteServiceFactory(DclOnBoardCommonsModule module, Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        this.module = module;
        this.playRemoteConfigManagerProvider = playRemoteConfigManagerProvider;
    }

    @Override // javax.inject.Provider
    public GameAssetsRemoteService get() {
        return provideGameAssetsRemoteService(this.module, this.playRemoteConfigManagerProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGameAssetsRemoteServiceFactory create(DclOnBoardCommonsModule module, Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        return new DclOnBoardCommonsModule_ProvideGameAssetsRemoteServiceFactory(module, playRemoteConfigManagerProvider);
    }

    public static GameAssetsRemoteService provideGameAssetsRemoteService(DclOnBoardCommonsModule instance, PlayRemoteConfigManager playRemoteConfigManager) {
        return (GameAssetsRemoteService) Preconditions.checkNotNullFromProvides(instance.provideGameAssetsRemoteService(playRemoteConfigManager));
    }
}
