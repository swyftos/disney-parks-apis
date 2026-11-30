package com.go.disney.disneycruise.onboard.di;

import com.disney.ix.asset.AssetManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.onboard.settings.DisneyUnchartedAdventuresSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideDuaAssetManagerFactory implements Factory<DuaAssetManager> {
    private final Provider<AssetManager> assetManagerProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<PlayReportingEvents> playReportingEventsProvider;
    private final Provider<DisneyUnchartedAdventuresSettings> settingsProvider;

    private DclOnBoardCommonsModule_ProvideDuaAssetManagerFactory(DclOnBoardCommonsModule module, Provider<AssetManager> assetManagerProvider, Provider<DisneyUnchartedAdventuresSettings> settingsProvider, Provider<PlayReportingEvents> playReportingEventsProvider) {
        this.module = module;
        this.assetManagerProvider = assetManagerProvider;
        this.settingsProvider = settingsProvider;
        this.playReportingEventsProvider = playReportingEventsProvider;
    }

    @Override // javax.inject.Provider
    public DuaAssetManager get() {
        return provideDuaAssetManager(this.module, this.assetManagerProvider.get(), this.settingsProvider.get(), this.playReportingEventsProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideDuaAssetManagerFactory create(DclOnBoardCommonsModule module, Provider<AssetManager> assetManagerProvider, Provider<DisneyUnchartedAdventuresSettings> settingsProvider, Provider<PlayReportingEvents> playReportingEventsProvider) {
        return new DclOnBoardCommonsModule_ProvideDuaAssetManagerFactory(module, assetManagerProvider, settingsProvider, playReportingEventsProvider);
    }

    public static DuaAssetManager provideDuaAssetManager(DclOnBoardCommonsModule instance, AssetManager assetManager, DisneyUnchartedAdventuresSettings settings, PlayReportingEvents playReportingEvents) {
        return (DuaAssetManager) Preconditions.checkNotNullFromProvides(instance.provideDuaAssetManager(assetManager, settings, playReportingEvents));
    }
}
