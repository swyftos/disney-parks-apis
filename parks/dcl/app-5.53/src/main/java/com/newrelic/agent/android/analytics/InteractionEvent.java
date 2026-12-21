package com.newrelic.agent.android.analytics;

import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class InteractionEvent extends AnalyticsEvent {
    public InteractionEvent(String str, Set<AnalyticsAttribute> set) {
        super(str, AnalyticsEventCategory.Interaction, AnalyticsEvent.EVENT_TYPE_MOBILE, set);
    }
}
