package com.go.disney.disneycruise.onboard.content.feature.spotlight.di;

import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter.SpotlightCardsCarouselAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardSpotlightModule_ProvideSpotlightCardsCarouselAdapterFactory implements Factory<SpotlightCardsCarouselAdapter> {
    private final DclOnBoardSpotlightModule module;

    private DclOnBoardSpotlightModule_ProvideSpotlightCardsCarouselAdapterFactory(DclOnBoardSpotlightModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public SpotlightCardsCarouselAdapter get() {
        return provideSpotlightCardsCarouselAdapter(this.module);
    }

    public static DclOnBoardSpotlightModule_ProvideSpotlightCardsCarouselAdapterFactory create(DclOnBoardSpotlightModule module) {
        return new DclOnBoardSpotlightModule_ProvideSpotlightCardsCarouselAdapterFactory(module);
    }

    public static SpotlightCardsCarouselAdapter provideSpotlightCardsCarouselAdapter(DclOnBoardSpotlightModule instance) {
        return (SpotlightCardsCarouselAdapter) Preconditions.checkNotNullFromProvides(instance.provideSpotlightCardsCarouselAdapter());
    }
}
