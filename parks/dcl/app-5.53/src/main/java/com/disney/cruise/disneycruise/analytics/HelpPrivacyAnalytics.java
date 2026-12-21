package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HelpPrivacyAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public HelpPrivacyAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackAboutThisAppState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState("content/helpcenter/aboutapp");
    }

    public void trackResetApp() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.RESET_LINK_CATEGORY_CONTEXT).trackAction("ResetAppButton");
    }

    public void trackResetAppResetApp() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.RESET_LINK_CATEGORY_CONTEXT).trackAction("ResetAppResetApp");
    }

    public void trackResetAppCancel() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.RESET_LINK_CATEGORY_CONTEXT).trackAction("ResetAppCancel");
    }
}
