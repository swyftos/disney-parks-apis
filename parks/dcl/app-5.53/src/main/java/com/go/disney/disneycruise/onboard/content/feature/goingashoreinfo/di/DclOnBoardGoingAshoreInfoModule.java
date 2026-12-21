package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.analytics.GoingAshoreInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.GoingAshoreInfoRepository;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel.GoingAshoreInfoViewModelFactory;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class DclOnBoardGoingAshoreInfoModule {
    @DclOnBoardGoingAshoreInfoScope
    @Provides
    GoingAshoreInfoRepository provideGoingAshoreInfoRepository(ContentDatabase contentDatabase) {
        return new GoingAshoreInfoRepository(contentDatabase);
    }

    @Provides
    GoingAshoreInfoViewModelFactory provideGoingAshoreInfoViewModelFactory(GoingAshoreInfoRepository repository) {
        return new GoingAshoreInfoViewModelFactory(repository);
    }

    @DclOnBoardGoingAshoreInfoScope
    @Provides
    GoingAshoreInfoAnalytics provideGoingAshoreInfoAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new GoingAshoreInfoAnalytics(dclOnBoardAnalyticsHelper);
    }
}
