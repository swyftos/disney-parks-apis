package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics.PlayReportingEventsImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideReportingEventsFactory implements Factory<PlayReportingEvents> {
    private final DclOnBoardCommonsModule module;
    private final Provider<PlayReportingEventsImpl> playReportingEventsImplProvider;

    private DclOnBoardCommonsModule_ProvideReportingEventsFactory(DclOnBoardCommonsModule module, Provider<PlayReportingEventsImpl> playReportingEventsImplProvider) {
        this.module = module;
        this.playReportingEventsImplProvider = playReportingEventsImplProvider;
    }

    @Override // javax.inject.Provider
    public PlayReportingEvents get() {
        return provideReportingEvents(this.module, this.playReportingEventsImplProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideReportingEventsFactory create(DclOnBoardCommonsModule module, Provider<PlayReportingEventsImpl> playReportingEventsImplProvider) {
        return new DclOnBoardCommonsModule_ProvideReportingEventsFactory(module, playReportingEventsImplProvider);
    }

    public static PlayReportingEvents provideReportingEvents(DclOnBoardCommonsModule instance, PlayReportingEventsImpl playReportingEventsImpl) {
        return (PlayReportingEvents) Preconditions.checkNotNullFromProvides(instance.provideReportingEvents(playReportingEventsImpl));
    }
}
