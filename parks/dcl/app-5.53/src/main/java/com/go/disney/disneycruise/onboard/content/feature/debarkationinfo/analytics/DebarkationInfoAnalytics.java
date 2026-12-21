package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.analytics;

import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.di.DclOnBoardDebarkationInfoScope;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDebarkationInfoScope
public class DebarkationInfoAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public DebarkationInfoAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackDebarkationTopicsState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.DEBARKATION_INFO_STATE);
    }

    public void trackDebarkationTopicsSelectArticleAction(String articleName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.DEBARKATION_INFO_CATEGORY_CONTEXT).trackAction(StringUtils.titleWithoutSpecialCharacters(articleName));
    }

    public void trackDebarkationTopicsArticleState(String articleName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(String.format(AnalyticsConstants.DEBARKATION_INFO_ARTICLE_STATE_FORMAT, com.go.disney.disneycruise.util.StringUtils.transformToAnalyticsString(articleName)));
    }
}
