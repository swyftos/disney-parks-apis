package com.go.disney.disneycruise.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformanceMetricsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/analytics/PerformanceMetricsAnalytics;", "", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "trackBatteryUsage", "", "batteryUsagePerMinute", "", "trackAvgLunchTime", "eventName", "", "duration", "", "launchType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PerformanceMetricsAnalytics {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public PerformanceMetricsAnalytics(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public final void trackBatteryUsage(float batteryUsagePerMinute) {
        HashMap map = new HashMap();
        map.put("batteryUsagePerMinute", Float.valueOf(batteryUsagePerMinute));
        this.appMetricsHelper.recordCustomEvent("batteryUsage", "batteryLevel", map);
    }

    public final void trackAvgLunchTime(String eventName, long duration, String launchType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(duration));
        map.put("launchType", launchType);
        this.appMetricsHelper.recordCustomEvent("lifeCycle", eventName, map);
    }
}
