package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings;

import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.PlayRemoteConfigRepository;
import com.go.disney.disneycruise.onboard.settings.DisneyUnchartedAdventuresSettings;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardPlayRemoteConfigManager_Factory implements Factory<OnboardPlayRemoteConfigManager> {
    private final Provider<PlayRemoteConfigRepository> playRemoteConfigRepositoryProvider;
    private final Provider<PlayReportingEvents> playReportingEventsProvider;
    private final Provider<DisneyUnchartedAdventuresSettings> settingsProvider;

    private OnboardPlayRemoteConfigManager_Factory(Provider<PlayRemoteConfigRepository> playRemoteConfigRepositoryProvider, Provider<DisneyUnchartedAdventuresSettings> settingsProvider, Provider<PlayReportingEvents> playReportingEventsProvider) {
        this.playRemoteConfigRepositoryProvider = playRemoteConfigRepositoryProvider;
        this.settingsProvider = settingsProvider;
        this.playReportingEventsProvider = playReportingEventsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardPlayRemoteConfigManager m1451get() {
        return newInstance((PlayRemoteConfigRepository) this.playRemoteConfigRepositoryProvider.get(), (DisneyUnchartedAdventuresSettings) this.settingsProvider.get(), (PlayReportingEvents) this.playReportingEventsProvider.get());
    }

    public static OnboardPlayRemoteConfigManager_Factory create(Provider<PlayRemoteConfigRepository> playRemoteConfigRepositoryProvider, Provider<DisneyUnchartedAdventuresSettings> settingsProvider, Provider<PlayReportingEvents> playReportingEventsProvider) {
        return new OnboardPlayRemoteConfigManager_Factory(playRemoteConfigRepositoryProvider, settingsProvider, playReportingEventsProvider);
    }

    public static OnboardPlayRemoteConfigManager newInstance(PlayRemoteConfigRepository playRemoteConfigRepository, DisneyUnchartedAdventuresSettings settings, PlayReportingEvents playReportingEvents) {
        return new OnboardPlayRemoteConfigManager(playRemoteConfigRepository, settings, playReportingEvents);
    }
}
