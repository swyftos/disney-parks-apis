package com.go.disney.disneycruise.onboard.legacyfolio.data.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalytics;

    public FolioAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalytics) {
        this.dclOnBoardAnalytics = dclOnBoardAnalytics;
    }

    public void trackFolioState(Folio folio) {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.FOLIO_BALANCE, String.valueOf(folio.getTotalBalance())).addContextData(AnalyticsConstants.TOTAL_PARTYSIZE, String.valueOf(folio.getBuyers().size())).trackState(AnalyticsConstants.FOLIO_STATE);
    }
}
