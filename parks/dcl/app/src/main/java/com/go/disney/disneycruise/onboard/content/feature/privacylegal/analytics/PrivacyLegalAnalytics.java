package com.go.disney.disneycruise.onboard.content.feature.privacylegal.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.util.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class PrivacyLegalAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public PrivacyLegalAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackPrivacyAndLegalState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.PRIVACY_AND_LEGAL_STATE);
    }

    public void trackPrivacyAndLegalArticleAction(String articleName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PRIVACY_AND_LEGAL_LINK_CATEGORY_CONTEXT).trackAction(StringUtils.convertToCamelCaseNoSpacing(articleName));
    }
}
