package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LandingPageAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\r\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\r\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\r\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/LandingPageAnalytics;", "", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "trackLandingPageState", "", "()Lkotlin/Unit;", "trackOnBoardCardClickAction", "trackAtHomeCardClickAction", "trackAppInfoClickAction", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
        if (analyticsBuilderAddContextData2 == null || (analyticsBuilderAddContextData = analyticsBuilderAddContextData2.addContextData("entity.type", AnalyticsConstants.LANDING_PAGE_ENTITY_TYPE)) == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackState(AnalyticsConstants.LANDING_PAGE_STATE);
        return Unit.INSTANCE;
    }

    public final Unit trackOnBoardCardClickAction() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData2 = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage");
        if (analyticsBuilderAddContextData2 == null || (analyticsBuilderAddContextData = analyticsBuilderAddContextData2.addContextData(AnalyticsConstants.LANDING_PAGE_LINK_CATEGORY_CONTEXT)) == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackAction(AnalyticsConstants.LANDING_PAGE_ONBOARD_ACTION);
        return Unit.INSTANCE;
    }

    public final Unit trackAtHomeCardClickAction() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData2 = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage");
        if (analyticsBuilderAddContextData2 == null || (analyticsBuilderAddContextData = analyticsBuilderAddContextData2.addContextData(AnalyticsConstants.LANDING_PAGE_LINK_CATEGORY_CONTEXT)) == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackAction(AnalyticsConstants.LANDING_PAGE_AT_HOME_ACTION);
        return Unit.INSTANCE;
    }

    public final Unit trackAppInfoClickAction() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData2 = this.atHomeAnalytics.createBasicAnalytics().addContextData("appstate", "Pre-Voyage");
        if (analyticsBuilderAddContextData2 == null || (analyticsBuilderAddContextData = analyticsBuilderAddContextData2.addContextData(AnalyticsConstants.LANDING_PAGE_LINK_CATEGORY_CONTEXT)) == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackAction(AnalyticsConstants.APP_INFO_ACTION);
        return Unit.INSTANCE;
    }
}
