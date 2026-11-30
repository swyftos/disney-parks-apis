package com.newrelic.agent.android.analytics;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;

/* JADX INFO: loaded from: classes6.dex */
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
            if (str.equalsIgnoreCase(TextModalViewModel.CODE_POINT_INTERACTION)) {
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
