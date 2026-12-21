package com.newrelic.agent.android.analytics;

import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class CustomEvent extends AnalyticsEvent {
    public CustomEvent(String str) {
        super(str, AnalyticsEventCategory.Custom);
    }

    public CustomEvent(String str, Set<AnalyticsAttribute> set) {
        super(str, AnalyticsEventCategory.Custom, null, set);
    }

    public CustomEvent(String str, String str2, Set<AnalyticsAttribute> set) {
        super(str, AnalyticsEventCategory.Custom, str2, set);
    }
}
