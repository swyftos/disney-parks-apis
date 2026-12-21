package com.newrelic.agent.android.analytics;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class NetworkEventTransformer extends EventTransformAdapter {
    public NetworkEventTransformer(Map<String, String> map) {
        withAttributeTransform(AnalyticsAttribute.REQUEST_URL_ATTRIBUTE, map);
    }

    @Override // com.newrelic.agent.android.analytics.EventTransformAdapter, com.newrelic.agent.android.analytics.EventListener
    public boolean onEventAdded(AnalyticsEvent analyticsEvent) {
        String eventType = analyticsEvent.getEventType();
        eventType.getClass();
        if (eventType.equals(AnalyticsEvent.EVENT_TYPE_MOBILE_REQUEST_ERROR) || eventType.equals(AnalyticsEvent.EVENT_TYPE_MOBILE_REQUEST)) {
            onEventTransform(analyticsEvent);
        }
        return super.onEventAdded(analyticsEvent);
    }
}
