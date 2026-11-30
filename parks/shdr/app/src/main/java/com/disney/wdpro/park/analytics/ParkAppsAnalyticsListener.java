package com.disney.wdpro.park.analytics;

import com.disney.wdpro.analytics.AnalyticsListener;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0017\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0016J$\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0016J$\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/analytics/ParkAppsAnalyticsListener;", "Lcom/disney/wdpro/analytics/AnalyticsListener;", "<init>", "()V", "onTrackAction", "", "actionName", "", "context", "", "", "onTrackState", "stateName", "sendFeedbackEvent", HybridActionConstants.ACTION_TRACK_ACTION, "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ParkAppsAnalyticsListener implements AnalyticsListener {
    @Inject
    public ParkAppsAnalyticsListener() {
    }

    private final void sendFeedbackEvent(String trackAction, Map<String, ? extends Object> context) {
    }

    @Override // com.disney.wdpro.analytics.AnalyticsListener
    public void onTrackAction(String actionName, Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(context, "context");
        sendFeedbackEvent(actionName, context);
    }

    @Override // com.disney.wdpro.analytics.AnalyticsListener
    public void onTrackState(String stateName, Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(stateName, "stateName");
        Intrinsics.checkNotNullParameter(context, "context");
        sendFeedbackEvent(stateName, context);
    }
}
