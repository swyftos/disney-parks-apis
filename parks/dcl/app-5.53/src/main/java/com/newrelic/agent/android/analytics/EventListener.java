package com.newrelic.agent.android.analytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface EventListener {
    boolean onEventAdded(AnalyticsEvent analyticsEvent);

    boolean onEventEvicted(AnalyticsEvent analyticsEvent);

    void onEventFlush();

    boolean onEventOverflow(AnalyticsEvent analyticsEvent);

    void onEventQueueSizeExceeded(int i);

    void onEventQueueTimeExceeded(int i);

    void onShutdown();

    void onStart(EventManager eventManager);
}
