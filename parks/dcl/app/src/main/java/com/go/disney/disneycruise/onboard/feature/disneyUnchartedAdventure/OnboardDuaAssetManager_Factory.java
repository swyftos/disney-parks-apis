package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure;

import com.disney.ix.asset.AssetManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.onboard.settings.DisneyUnchartedAdventuresSettings;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardDuaAssetManager_Factory implements Factory<OnboardDuaAssetManager> {
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<PlayReportingEvents> playReportingEventsProvider;
    private final Provider<DisneyUnchartedAdventuresSettings> settingsProvider;

    private OnboardDuaAssetManager_Factory(Provider<AssetManager> assetManagerProvider, Provider<DisneyUnchartedAdventuresSettings> settingsProvider, Provider<PlayReportingEvents> playReportingEventsProvider) {
        this.assetManagerProvider = assetManagerProvider;
        this.settingsProvider = settingsProvider;
        this.playReportingEventsProvider = playReportingEventsProvider;
    }

    @Override // javax.inject.Provider
    public OnboardDuaAssetManager get() {
        return newInstance(this.assetManagerProvider.get(), this.settingsProvider.get(), this.playReportingEventsProvider.get());
    }

    public static OnboardDuaAssetManager_Factory create(Provider<AssetManager> assetManagerProvider, Provider<DisneyUnchartedAdventuresSettings> settingsProvider, Provider<PlayReportingEvents> playReportingEventsProvider) {
        return new OnboardDuaAssetManager_Factory(assetManagerProvider, settingsProvider, playReportingEventsProvider);
    }

    public static OnboardDuaAssetManager newInstance(AssetManager assetManager, DisneyUnchartedAdventuresSettings settings, PlayReportingEvents playReportingEvents) {
        return new OnboardDuaAssetManager(assetManager, settings, playReportingEvents);
    }
}
