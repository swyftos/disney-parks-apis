package com.go.disney.disneycruise.onboard.content.feature.connectatsea.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.di.DclOnBoardConnectAtSeaScope;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardConnectAtSeaScope
public class ConnectAtSeaAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public ConnectAtSeaAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackConnectAtSeaState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.CONNECT_AT_SEA_STATE);
    }

    public void trackConnectAtSeaTapLearnMoreAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CONNECT_AT_SEA_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.LEARN_MORE_ACTION);
    }
}
