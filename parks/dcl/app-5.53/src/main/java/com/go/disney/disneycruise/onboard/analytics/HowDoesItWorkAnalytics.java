package com.go.disney.disneycruise.onboard.analytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class HowDoesItWorkAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public HowDoesItWorkAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackHowDoesItWorkState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.HOW_DOES_IT_WORK_STATE);
    }

    public void trackDismissAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.HOW_DOES_IT_WORK_CONTEXT).trackAction("Dismiss");
    }

    public void trackBackButtonAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.HOW_DOES_IT_WORK_CONTEXT).trackAction("Back");
    }

    public void trackReservePlaceholderAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.HOW_DOES_IT_WORK_CONTEXT).addContextData(AnalyticsConstants.HOW_DOES_IT_WORK_SELF_SERVICE_TYPE).addContextData(AnalyticsConstants.GENERAL_SELF_SERVICE_INITIATED).trackAction("ReservePlaceholder");
    }
}
