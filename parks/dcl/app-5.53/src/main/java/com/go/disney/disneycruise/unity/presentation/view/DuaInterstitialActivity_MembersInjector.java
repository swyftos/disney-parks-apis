package com.go.disney.disneycruise.unity.presentation.view;

import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DuaInterstitialActivity_MembersInjector implements MembersInjector<DuaInterstitialActivity> {
    public static void injectOnboardAnalyticsHelper(DuaInterstitialActivity duaInterstitialActivity, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        duaInterstitialActivity.onboardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public static void injectApiManager(DuaInterstitialActivity duaInterstitialActivity, ContainerApiManager containerApiManager) {
        duaInterstitialActivity.apiManager = containerApiManager;
    }
}
