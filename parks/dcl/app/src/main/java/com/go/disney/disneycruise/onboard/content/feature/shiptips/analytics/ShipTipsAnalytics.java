package com.go.disney.disneycruise.onboard.content.feature.shiptips.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.util.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class ShipTipsAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public ShipTipsAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackShipTipsState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.SHIP_TIPS_STATE);
    }

    public void trackShipTipsSelectArticleAction(String articleName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.SHIP_TIPS_CATEGORY_CONTEXT).trackAction(StringUtils.convertToCamelCaseNoSpacing(articleName));
    }

    public void trackShipTipsArticleState(String articleName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(String.format(AnalyticsConstants.SHIP_TIPS_ARTICLE_STATE_FORMAT, StringUtils.transformToAnalyticsString(articleName)));
    }
}
