package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.HowDoesItWorkAnalytics;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes5.dex */
@Module
public class DclOnBoardHowDoesItWorkModule {
    @DclOnBoardHowDoesItWorkScope
    @Provides
    HowDoesItWorkAnalytics provideHowDoesItWorkAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new HowDoesItWorkAnalytics(dclOnBoardAnalyticsHelper);
    }
}
