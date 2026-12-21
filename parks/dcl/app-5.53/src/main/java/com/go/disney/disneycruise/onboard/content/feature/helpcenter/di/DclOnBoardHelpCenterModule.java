package com.go.disney.disneycruise.onboard.content.feature.helpcenter.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.analytics.HelpCenterAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.HelpCenterRepository;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.viewmodel.HelpCenterViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class DclOnBoardHelpCenterModule {
    @Provides
    @DclOnBoardHelpCenterScope
    HelpCenterRepository provideHelpCenterRepository(ContentDatabase contentDatabase, ResourceProvider resourceProvider, RemoteConfig remoteConfig) {
        return new HelpCenterRepository(contentDatabase, resourceProvider, remoteConfig);
    }

    @Provides
    HelpCenterViewModelFactory provideHelpCenterViewModelFactory(HelpCenterRepository repository) {
        return new HelpCenterViewModelFactory(repository);
    }

    @Provides
    @DclOnBoardHelpCenterScope
    HelpCenterAnalytics provideHelpCenterAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new HelpCenterAnalytics(dclOnBoardAnalyticsHelper);
    }
}
