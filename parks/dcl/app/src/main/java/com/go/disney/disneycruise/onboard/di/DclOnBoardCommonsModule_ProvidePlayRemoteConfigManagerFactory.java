package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvidePlayRemoteConfigManagerFactory implements Factory<PlayRemoteConfigManager> {
    private final DclOnBoardCommonsModule module;
    private final Provider<OnboardPlayRemoteConfigManager> playRemoteConfigManagerProvider;

    private DclOnBoardCommonsModule_ProvidePlayRemoteConfigManagerFactory(DclOnBoardCommonsModule module, Provider<OnboardPlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        this.module = module;
        this.playRemoteConfigManagerProvider = playRemoteConfigManagerProvider;
    }

    @Override // javax.inject.Provider
    public PlayRemoteConfigManager get() {
        return providePlayRemoteConfigManager(this.module, this.playRemoteConfigManagerProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvidePlayRemoteConfigManagerFactory create(DclOnBoardCommonsModule module, Provider<OnboardPlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        return new DclOnBoardCommonsModule_ProvidePlayRemoteConfigManagerFactory(module, playRemoteConfigManagerProvider);
    }

    public static PlayRemoteConfigManager providePlayRemoteConfigManager(DclOnBoardCommonsModule instance, OnboardPlayRemoteConfigManager playRemoteConfigManager) {
        return (PlayRemoteConfigManager) Preconditions.checkNotNullFromProvides(instance.providePlayRemoteConfigManager(playRemoteConfigManager));
    }
}
