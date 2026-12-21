package com.newrelic.agent.android.analytics;

import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ApplicationExitEvent extends AnalyticsEvent {
    public ApplicationExitEvent(String str, Set<AnalyticsAttribute> set) {
        super(str, AnalyticsEventCategory.ApplicationExit, AnalyticsEvent.EVENT_TYPE_MOBILE_APPLICATION_EXIT, set);
    }

    @Override // com.newrelic.agent.android.analytics.AnalyticsEvent
    public boolean isValid() {
        AnalyticsValidator analyticsValidator = AnalyticsEvent.validator;
        return analyticsValidator.isValidEventName(this.name) && analyticsValidator.isValidEventType(this.eventType);
    }
}
