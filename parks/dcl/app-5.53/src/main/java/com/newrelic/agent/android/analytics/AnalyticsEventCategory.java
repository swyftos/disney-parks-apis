package com.newrelic.agent.android.analytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public enum AnalyticsEventCategory {
    Session,
    Interaction,
    Crash,
    Custom,
    NetworkRequest,
    RequestError,
    Breadcrumb,
    UserAction,
    ApplicationExit;

    public static AnalyticsEventCategory fromString(String str) {
        AnalyticsEventCategory analyticsEventCategory = Custom;
        if (str != null) {
            if (str.equalsIgnoreCase("session")) {
                return Session;
            }
            if (str.equalsIgnoreCase("interaction")) {
                return Interaction;
            }
            if (str.equalsIgnoreCase("crash")) {
                return Crash;
            }
            if (str.equalsIgnoreCase("requesterror")) {
                return RequestError;
            }
            if (str.equalsIgnoreCase("breadcrumb")) {
                return Breadcrumb;
            }
            if (str.equalsIgnoreCase("networkrequest")) {
                return NetworkRequest;
            }
            if (str.equalsIgnoreCase("useraction")) {
                return UserAction;
            }
            if (str.equalsIgnoreCase("applicationexit")) {
                return ApplicationExit;
            }
        }
        return analyticsEventCategory;
    }
}
