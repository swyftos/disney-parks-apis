package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvidePlayRemoteConfigManagerFactory implements Factory<PlayRemoteConfigManager> {
    private final DclOnBoardCommonsModule module;
    private final Provider<OnboardPlayRemoteConfigManager> playRemoteConfigManagerProvider;

    private DclOnBoardCommonsModule_ProvidePlayRemoteConfigManagerFactory(DclOnBoardCommonsModule module, Provider<OnboardPlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        this.module = module;
        this.playRemoteConfigManagerProvider = playRemoteConfigManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlayRemoteConfigManager m1400get() {
        return providePlayRemoteConfigManager(this.module, (OnboardPlayRemoteConfigManager) this.playRemoteConfigManagerProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvidePlayRemoteConfigManagerFactory create(DclOnBoardCommonsModule module, Provider<OnboardPlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        return new DclOnBoardCommonsModule_ProvidePlayRemoteConfigManagerFactory(module, playRemoteConfigManagerProvider);
    }

    public static PlayRemoteConfigManager providePlayRemoteConfigManager(DclOnBoardCommonsModule instance, OnboardPlayRemoteConfigManager playRemoteConfigManager) {
        return (PlayRemoteConfigManager) Preconditions.checkNotNullFromProvides(instance.providePlayRemoteConfigManager(playRemoteConfigManager));
    }
}
