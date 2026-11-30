package com.go.disney.disneycruise.onboard.content.feature.spotlight.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.util.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class SpotlightAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public SpotlightAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackSpotlightDetailsState(SpotlightItem spotlightItem) {
        String strTransformToAnalyticsString = StringUtils.transformToAnalyticsString(spotlightItem.getName());
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("assetid", strTransformToAnalyticsString).trackState(String.format(AnalyticsConstants.SPOTLIGHT_STATE_FORMAT, strTransformToAnalyticsString));
    }
}
