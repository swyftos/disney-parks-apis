package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.utils.AnalyticsUtils;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OBBookableWebViewAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bJ&\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bJ\u0006\u0010\u000e\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/OBBookableWebViewAnalytics;", "", "helper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackAction", "", "actionName", "", "values", "", "trackState", "stateName", "trackLoadSDUI", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OBBookableWebViewAnalytics {
    private final DclOnBoardAnalyticsHelper helper;

    @Inject
    public OBBookableWebViewAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "helper");
        this.helper = dclOnBoardAnalyticsHelper;
    }

    public final void trackAction(String actionName, Map<String, Object> values) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        if (values != null && !values.isEmpty()) {
            AnalyticsUtils.Companion companion = AnalyticsUtils.INSTANCE;
            analyticsBuilderNewAnalytics.addContextData(companion.buildAnalyticsHashMap(companion.transformCamelMapKeysToDotSeparated(values)));
        }
        if (actionName == null) {
            actionName = "";
        }
        analyticsBuilderNewAnalytics.trackAction(actionName);
    }

    public final void trackState(String stateName, Map<String, Object> values) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        if (values != null && !values.isEmpty()) {
            AnalyticsUtils.Companion companion = AnalyticsUtils.INSTANCE;
            analyticsBuilderNewAnalytics.addContextData(companion.buildAnalyticsHashMap(companion.transformCamelMapKeysToDotSeparated(values)));
        }
        if (stateName == null) {
            stateName = "";
        }
        analyticsBuilderNewAnalytics.trackState(stateName);
    }

    public final void trackLoadSDUI() {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        analyticsBuilderNewAnalytics.addContextData("page.variant", "Offline");
        analyticsBuilderNewAnalytics.addContextData("entity.type", "My Plans");
        analyticsBuilderNewAnalytics.trackState("content/myplans");
    }
}
