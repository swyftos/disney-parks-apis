package com.go.disney.disneycruise.unity.presentation.view;

import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class DuaInterstitialActivity_MembersInjector implements MembersInjector<DuaInterstitialActivity> {
    public static void injectOnboardAnalyticsHelper(DuaInterstitialActivity duaInterstitialActivity, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        duaInterstitialActivity.onboardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public static void injectApiManager(DuaInterstitialActivity duaInterstitialActivity, ContainerApiManager containerApiManager) {
        duaInterstitialActivity.apiManager = containerApiManager;
    }
}
