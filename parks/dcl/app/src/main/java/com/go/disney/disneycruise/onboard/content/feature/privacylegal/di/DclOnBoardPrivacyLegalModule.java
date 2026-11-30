package com.go.disney.disneycruise.onboard.content.feature.privacylegal.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.analytics.PrivacyLegalAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.data.PrivacyLegalRepository;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel.PrivacyLegalViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes5.dex */
@Module
public class DclOnBoardPrivacyLegalModule {
    @Provides
    @DclOnBoardPrivacyLegalScope
    PrivacyLegalRepository providePrivacyLegalRepository(RemoteConfig remoteConfig) {
        return new PrivacyLegalRepository(remoteConfig);
    }

    @Provides
    PrivacyLegalViewModelFactory providePrivacyLegalViewModelFactory(PrivacyLegalRepository repository) {
        return new PrivacyLegalViewModelFactory(repository);
    }

    @Provides
    @DclOnBoardPrivacyLegalScope
    PrivacyLegalAnalytics providePrivacyLegalAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new PrivacyLegalAnalytics(dclOnBoardAnalyticsHelper);
    }
}
