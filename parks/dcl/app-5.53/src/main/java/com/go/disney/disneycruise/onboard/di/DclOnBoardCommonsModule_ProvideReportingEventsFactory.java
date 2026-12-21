package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics.PlayReportingEventsImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideReportingEventsFactory implements Factory<PlayReportingEvents> {
    private final DclOnBoardCommonsModule module;
    private final Provider<PlayReportingEventsImpl> playReportingEventsImplProvider;

    private DclOnBoardCommonsModule_ProvideReportingEventsFactory(DclOnBoardCommonsModule module, Provider<PlayReportingEventsImpl> playReportingEventsImplProvider) {
        this.module = module;
        this.playReportingEventsImplProvider = playReportingEventsImplProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlayReportingEvents m1402get() {
        return provideReportingEvents(this.module, (PlayReportingEventsImpl) this.playReportingEventsImplProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideReportingEventsFactory create(DclOnBoardCommonsModule module, Provider<PlayReportingEventsImpl> playReportingEventsImplProvider) {
        return new DclOnBoardCommonsModule_ProvideReportingEventsFactory(module, playReportingEventsImplProvider);
    }

    public static PlayReportingEvents provideReportingEvents(DclOnBoardCommonsModule instance, PlayReportingEventsImpl playReportingEventsImpl) {
        return (PlayReportingEvents) Preconditions.checkNotNullFromProvides(instance.provideReportingEvents(playReportingEventsImpl));
    }
}
