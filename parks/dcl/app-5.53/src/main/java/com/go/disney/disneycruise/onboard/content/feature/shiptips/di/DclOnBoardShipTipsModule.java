package com.go.disney.disneycruise.onboard.content.feature.shiptips.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.analytics.ShipTipsAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.ShipTipsRepository;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.viewmodel.ShipTipsViewModelFactory;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class DclOnBoardShipTipsModule {
    @Provides
    @DclOnBoardShipTipsScope
    ShipTipsRepository provideShipTipsRepository(ContentDatabase contentDatabase) {
        return new ShipTipsRepository(contentDatabase);
    }

    @Provides
    ShipTipsViewModelFactory provideShipTipsViewModelFactory(ShipTipsRepository repository) {
        return new ShipTipsViewModelFactory(repository);
    }

    @Provides
    @DclOnBoardShipTipsScope
    ShipTipsAnalytics provideShipTipsAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new ShipTipsAnalytics(dclOnBoardAnalyticsHelper);
    }
}
