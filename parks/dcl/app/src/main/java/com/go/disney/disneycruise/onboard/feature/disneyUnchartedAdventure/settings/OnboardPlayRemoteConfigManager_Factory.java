package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings;

import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.PlayRemoteConfigRepository;
import com.go.disney.disneycruise.onboard.settings.DisneyUnchartedAdventuresSettings;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardPlayRemoteConfigManager_Factory implements Factory<OnboardPlayRemoteConfigManager> {
    private final Provider<PlayRemoteConfigRepository> playRemoteConfigRepositoryProvider;
    private final Provider<PlayReportingEvents> playReportingEventsProvider;
    private final Provider<DisneyUnchartedAdventuresSettings> settingsProvider;

    private OnboardPlayRemoteConfigManager_Factory(Provider<PlayRemoteConfigRepository> playRemoteConfigRepositoryProvider, Provider<DisneyUnchartedAdventuresSettings> settingsProvider, Provider<PlayReportingEvents> playReportingEventsProvider) {
        this.playRemoteConfigRepositoryProvider = playRemoteConfigRepositoryProvider;
        this.settingsProvider = settingsProvider;
        this.playReportingEventsProvider = playReportingEventsProvider;
    }

    @Override // javax.inject.Provider
    public OnboardPlayRemoteConfigManager get() {
        return newInstance(this.playRemoteConfigRepositoryProvider.get(), this.settingsProvider.get(), this.playReportingEventsProvider.get());
    }

    public static OnboardPlayRemoteConfigManager_Factory create(Provider<PlayRemoteConfigRepository> playRemoteConfigRepositoryProvider, Provider<DisneyUnchartedAdventuresSettings> settingsProvider, Provider<PlayReportingEvents> playReportingEventsProvider) {
        return new OnboardPlayRemoteConfigManager_Factory(playRemoteConfigRepositoryProvider, settingsProvider, playReportingEventsProvider);
    }

    public static OnboardPlayRemoteConfigManager newInstance(PlayRemoteConfigRepository playRemoteConfigRepository, DisneyUnchartedAdventuresSettings settings, PlayReportingEvents playReportingEvents) {
        return new OnboardPlayRemoteConfigManager(playRemoteConfigRepository, settings, playReportingEvents);
    }
}
