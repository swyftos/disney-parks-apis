package com.go.disney.disneycruise.onboard.content.feature.spotlight.di;

import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter.SpotlightCardsCarouselAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardSpotlightModule_ProvideSpotlightCardsCarouselAdapterFactory implements Factory<SpotlightCardsCarouselAdapter> {
    private final DclOnBoardSpotlightModule module;

    private DclOnBoardSpotlightModule_ProvideSpotlightCardsCarouselAdapterFactory(DclOnBoardSpotlightModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpotlightCardsCarouselAdapter m1317get() {
        return provideSpotlightCardsCarouselAdapter(this.module);
    }

    public static DclOnBoardSpotlightModule_ProvideSpotlightCardsCarouselAdapterFactory create(DclOnBoardSpotlightModule module) {
        return new DclOnBoardSpotlightModule_ProvideSpotlightCardsCarouselAdapterFactory(module);
    }

    public static SpotlightCardsCarouselAdapter provideSpotlightCardsCarouselAdapter(DclOnBoardSpotlightModule instance) {
        return (SpotlightCardsCarouselAdapter) Preconditions.checkNotNullFromProvides(instance.provideSpotlightCardsCarouselAdapter());
    }
}
