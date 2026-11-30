package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes5.dex */
@Module
public class DclOnBoardVacationPlanningModule {
    @Provides
    @DclOnBoardVacationPlanningScope
    VacationPlanningAnalytics provideVacationPlanningAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new VacationPlanningAnalytics(dclOnBoardAnalyticsHelper);
    }
}
