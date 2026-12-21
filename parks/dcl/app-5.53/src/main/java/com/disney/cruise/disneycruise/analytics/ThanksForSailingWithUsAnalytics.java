package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThanksForSailingWithUsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/ThanksForSailingWithUsAnalytics;", "", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "adobeAnalyticsHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;)V", "", "trackThanksForSailingWithUsState", "()V", "trackRateTheAppCtaAction", "()Lkotlin/Unit;", "trackNotNowCtaAction", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "getAdobeAnalyticsHelper", "()Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ThanksForSailingWithUsAnalytics {
    private final AdobeAnalyticsHelper adobeAnalyticsHelper;

    @Inject
    public ThanksForSailingWithUsAnalytics(AdobeAnalyticsHelper adobeAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(adobeAnalyticsHelper, "adobeAnalyticsHelper");
        this.adobeAnalyticsHelper = adobeAnalyticsHelper;
    }

    public final void trackThanksForSailingWithUsState() {
        this.adobeAnalyticsHelper.newAnalytics().addContextData("appstate", "Post-Voyage").addContextData("entity.type", "ThanksForSailingWithUs").trackState("content/splash/thanksforsailing");
    }

    public final Unit trackRateTheAppCtaAction() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.adobeAnalyticsHelper.newAnalytics().addContextData("appstate", "Post-Voyage").addContextData(AnalyticsConstants.THANKS_FOR_SAILING_LINK_CATEGORY_CONTEXT);
        if (analyticsBuilderAddContextData == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackAction("RateTheApp");
        return Unit.INSTANCE;
    }

    public final Unit trackNotNowCtaAction() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.adobeAnalyticsHelper.newAnalytics().addContextData("appstate", "Post-Voyage").addContextData(AnalyticsConstants.THANKS_FOR_SAILING_LINK_CATEGORY_CONTEXT);
        if (analyticsBuilderAddContextData == null) {
            return null;
        }
        analyticsBuilderAddContextData.trackAction("NotNow");
        return Unit.INSTANCE;
    }
}
