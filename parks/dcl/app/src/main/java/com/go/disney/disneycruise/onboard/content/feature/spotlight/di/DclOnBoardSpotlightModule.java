package com.go.disney.disneycruise.onboard.content.feature.spotlight.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.analytics.SpotlightAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter.SpotlightCardsCarouselAdapter;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes5.dex */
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
