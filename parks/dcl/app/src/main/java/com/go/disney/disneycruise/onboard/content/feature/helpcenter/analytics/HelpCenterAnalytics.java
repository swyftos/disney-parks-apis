package com.go.disney.disneycruise.onboard.content.feature.helpcenter.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.util.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class HelpCenterAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public HelpCenterAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackHelpCenterState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState("content/helpcenter");
    }

    public void trackHelpCenterSelectArticleAction(String articleName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.HELP_LINK_CATEGORY_CONTEXT).trackAction(StringUtils.convertToCamelCaseNoSpacing(articleName));
    }

    public void trackHelpCenterArticleState(String articleName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(String.format(AnalyticsConstants.HELP_CENTER_ARTICLE_STATE_FORMAT, StringUtils.transformToAnalyticsString(articleName)));
    }
}
