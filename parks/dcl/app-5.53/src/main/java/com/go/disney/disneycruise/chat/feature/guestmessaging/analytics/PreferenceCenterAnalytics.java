package com.go.disney.disneycruise.chat.feature.guestmessaging.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PreferenceCenterAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public PreferenceCenterAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackPreferenceCenterState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.PREFERENCE_CENTER_STATE);
    }

    public void trackPreferenceOptionToggledOnAction(String preferenceOptionLabel) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PREFERENCE_CENTER_CONTEXT).addContextData("assetID", preferenceOptionLabel).trackAction("OptIn");
    }

    public void trackPreferenceOptionToggledOffAction(String preferenceOptionLabel) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PREFERENCE_CENTER_CONTEXT).addContextData("assetID", preferenceOptionLabel).trackAction("OptOut");
    }

    public void trackPreferenceBeginChattingButtonAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PREFERENCE_CENTER_TUTORIAL_BEGIN_CHATTING);
    }

    public void trackPreferenceTutorialPageState(int position) {
        if (position == 0) {
            this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.CHAT_PREFERENCE_TUTORIAL_WELCOME_STATE);
        } else if (position == 1) {
            this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.CHAT_PREFERENCE_TUTORIAL_LETSGETSTARTED_STATE);
        } else {
            if (position != 2) {
                return;
            }
            this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.CHAT_PREFERENCE_TUTORIAL_BEGINCHATTING_STATE);
        }
    }
}
