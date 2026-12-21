package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LandingPageAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\r\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\r\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\r\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/LandingPageAnalytics;", "", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "trackLandingPageState", "", "()Lkotlin/Unit;", "trackOnBoardCardClickAction", "trackAtHomeCardClickAction", "trackAppInfoClickAction", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LandingPageAnalytics {
    private final AtHomeAnalytics atHomeAnalytics;

    @Inject
    public LandingPageAnalytics(AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public final Unit trackLandingPageState() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData2 = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage");
        if (analyticsBuilderAddContextData2 == null || (analyticsBuilderAddContextData = analyticsBuilderAddContextData2.addContextData("entity.type", "LandingPage")) == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackState("content/splash/landing");
        return Unit.INSTANCE;
    }

    public final Unit trackOnBoardCardClickAction() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData2 = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage");
        if (analyticsBuilderAddContextData2 == null || (analyticsBuilderAddContextData = analyticsBuilderAddContextData2.addContextData(AnalyticsConstants.LANDING_PAGE_LINK_CATEGORY_CONTEXT)) == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackAction("OnBoard_WiFiConnect_Click");
        return Unit.INSTANCE;
    }

    public final Unit trackAtHomeCardClickAction() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData2 = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage");
        if (analyticsBuilderAddContextData2 == null || (analyticsBuilderAddContextData = analyticsBuilderAddContextData2.addContextData(AnalyticsConstants.LANDING_PAGE_LINK_CATEGORY_CONTEXT)) == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackAction("AtHome");
        return Unit.INSTANCE;
    }

    public final Unit trackAppInfoClickAction() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData2 = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage");
        if (analyticsBuilderAddContextData2 == null || (analyticsBuilderAddContextData = analyticsBuilderAddContextData2.addContextData(AnalyticsConstants.LANDING_PAGE_LINK_CATEGORY_CONTEXT)) == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackAction("AppInfo");
        return Unit.INSTANCE;
    }
}
