package com.go.disney.disneycruise.onboard.content.feature.spotlight.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.analytics.SpotlightAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter.SpotlightCardsCarouselAdapter;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class DclOnBoardSpotlightModule {
    @Provides
    SpotlightCardsCarouselAdapter provideSpotlightCardsCarouselAdapter() {
        return new SpotlightCardsCarouselAdapter();
    }

    @Provides
    @DclOnBoardSpotlightScope
    SpotlightAnalytics provideSpotlightAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new SpotlightAnalytics(dclOnBoardAnalyticsHelper);
    }
}
