package com.go.disney.disneycruise.onboard.legacyfolio.data.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;

/* JADX INFO: loaded from: classes5.dex */
public class FolioAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalytics;

    public FolioAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalytics) {
        this.dclOnBoardAnalytics = dclOnBoardAnalytics;
    }

    public void trackFolioState(Folio folio) {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.FOLIO_BALANCE, String.valueOf(folio.getTotalBalance())).addContextData(AnalyticsConstants.TOTAL_PARTYSIZE, String.valueOf(folio.getBuyers().size())).trackState(AnalyticsConstants.FOLIO_STATE);
    }
}
