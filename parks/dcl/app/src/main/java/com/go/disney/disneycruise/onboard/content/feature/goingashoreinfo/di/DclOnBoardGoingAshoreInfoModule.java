package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.analytics.GoingAshoreInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.GoingAshoreInfoRepository;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel.GoingAshoreInfoViewModelFactory;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes5.dex */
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
