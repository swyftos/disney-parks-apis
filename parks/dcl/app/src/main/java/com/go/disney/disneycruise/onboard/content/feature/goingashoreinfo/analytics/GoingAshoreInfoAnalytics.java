package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.util.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class GoingAshoreInfoAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public GoingAshoreInfoAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackGoingAshoreState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.GOING_ASHORE_STATE);
    }

    public void trackGoingAshoreSelectArticleAction(String articleName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.INFO_FOR_GOING_ASHORE_CATEGORY_CONTEXT).trackAction(StringUtils.convertToCamelCaseNoSpacing(articleName));
    }

    public void trackGoingAshoreArticleState(String articleName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(String.format(AnalyticsConstants.GOING_ASHORE_ARTICLE_STATE_FORMAT, StringUtils.transformToAnalyticsString(articleName)));
    }
}
