package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPlansMetricsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/MyPlansMetricsAnalytics;", "", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "helper", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "", "trailName", "", "trackDiningRotationState", "(Ljava/lang/String;)V", "trackMyPlansState", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MyPlansMetricsAnalytics {
    private final OnBoardMetricsAnalyticsHelper helper;

    public MyPlansMetricsAnalytics(OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(onBoardMetricsAnalyticsHelper, "helper");
        this.helper = onBoardMetricsAnalyticsHelper;
    }

    public final void trackDiningRotationState(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        this.helper.newAnalytics().setBreadcrumbState("content/mydiningrotation").sendBreadcrumb(trailName);
    }

    public final void trackMyPlansState(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        this.helper.newAnalytics().setBreadcrumbState("content/myplans").sendBreadcrumb(trailName);
    }
}
