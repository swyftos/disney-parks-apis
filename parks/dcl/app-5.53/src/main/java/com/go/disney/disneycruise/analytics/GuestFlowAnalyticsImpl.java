package com.go.disney.disneycruise.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuestFlowAnalyticsImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u001a\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\tH\u0016J$\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/analytics/GuestFlowAnalyticsImpl;", "Lcom/go/disney/disneycruise/analytics/GuestFlowAnalytics;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "trackGuestFlowState", "", "lastView", "", "currentView", "trackGuestFlowAction", "lastAction", "currentAction", "trackCustomEvent", AppMeasurementSdk.ConditionalUserProperty.NAME, "params", "", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class GuestFlowAnalyticsImpl implements GuestFlowAnalytics {
    private final AppMetricsHelper appMetricsHelper;
    public static final int $stable = 8;

    @Inject
    public GuestFlowAnalyticsImpl(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    @Override // com.go.disney.disneycruise.analytics.GuestFlowAnalytics
    public void trackGuestFlowState(String lastView, String currentView) {
        Intrinsics.checkNotNullParameter(currentView, "currentView");
        if (lastView == null || lastView.length() == 0) {
            lastView = "N/A";
        }
        trackCustomEvent("screenFlowEvent", MapsKt.mapOf(new Pair[]{TuplesKt.to("lastView", lastView), TuplesKt.to("currentView", currentView)}));
    }

    @Override // com.go.disney.disneycruise.analytics.GuestFlowAnalytics
    public void trackGuestFlowAction(String lastAction, String currentAction) {
        Intrinsics.checkNotNullParameter(currentAction, "currentAction");
        if (lastAction == null || lastAction.length() == 0) {
            lastAction = "N/A";
        }
        trackCustomEvent("actionFlowEvent", MapsKt.mapOf(new Pair[]{TuplesKt.to("lastAction", lastAction), TuplesKt.to("currentAction", currentAction)}));
    }

    private final void trackCustomEvent(String name, Map<String, String> params) {
        this.appMetricsHelper.recordCustomEvent("GuestFlow", name, params);
    }
}
