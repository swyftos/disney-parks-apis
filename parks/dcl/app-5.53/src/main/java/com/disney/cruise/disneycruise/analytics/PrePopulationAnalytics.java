package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrePopulationAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/PrePopulationAnalytics;", "", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "trackAuthPrePopulationEvent", "", "match", "", "errorReason", "", "biometricsEnabled", "deviceAuthType", "biometricsAccepted", "deviceAuthSuccess", "(ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PrePopulationAnalytics {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public PrePopulationAnalytics(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public final void trackAuthPrePopulationEvent(boolean match, String errorReason, boolean biometricsEnabled, String deviceAuthType, Boolean biometricsAccepted, Boolean deviceAuthSuccess) {
        Intrinsics.checkNotNullParameter(deviceAuthType, "deviceAuthType");
        HashMap map = new HashMap();
        map.put("atHomeInfoMatch", Boolean.valueOf(match));
        if (errorReason == null) {
            errorReason = "N/A";
        }
        map.put("errorReasons", errorReason);
        map.put("biometricsEnabled", Boolean.valueOf(biometricsEnabled));
        map.put("deviceAuthType", deviceAuthType);
        Object obj = biometricsAccepted;
        if (biometricsAccepted == null) {
            obj = "N/A";
        }
        map.put("biometricsAccepted", obj);
        Object obj2 = deviceAuthSuccess;
        if (deviceAuthSuccess == null) {
            obj2 = "N/A";
        }
        map.put("deviceAuthSuccess", obj2);
        this.appMetricsHelper.recordCustomEvent("AuthPrepopulationEvent", "", map);
    }
}
