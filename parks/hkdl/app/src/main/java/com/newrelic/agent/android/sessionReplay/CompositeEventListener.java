package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.analytics.EventListener;
import com.newrelic.agent.android.analytics.EventManager;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class CompositeEventListener implements EventListener {
    private final EventListener sessionReplayListener;
    private volatile EventListener userListener = null;

    public CompositeEventListener(EventListener eventListener) {
        this.sessionReplayListener = eventListener;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventAdded(AnalyticsEvent analyticsEvent) {
        EventListener eventListener = this.sessionReplayListener;
        return (eventListener != null ? eventListener.onEventAdded(analyticsEvent) : true) && (this.userListener != null ? this.userListener.onEventAdded(analyticsEvent) : true);
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventEvicted(AnalyticsEvent analyticsEvent) {
        EventListener eventListener = this.sessionReplayListener;
        return (eventListener != null ? eventListener.onEventEvicted(analyticsEvent) : true) && (this.userListener != null ? this.userListener.onEventEvicted(analyticsEvent) : true);
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventFlush() {
        EventListener eventListener = this.sessionReplayListener;
        if (eventListener != null) {
            eventListener.onEventFlush();
        }
        if (this.userListener != null) {
            this.userListener.onEventFlush();
        }
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventOverflow(AnalyticsEvent analyticsEvent) {
        EventListener eventListener = this.sessionReplayListener;
        return (eventListener != null ? eventListener.onEventOverflow(analyticsEvent) : true) && (this.userListener != null ? this.userListener.onEventOverflow(analyticsEvent) : true);
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventQueueSizeExceeded(int i) {
        EventListener eventListener = this.sessionReplayListener;
        if (eventListener != null) {
            eventListener.onEventQueueSizeExceeded(i);
        }
        if (this.userListener != null) {
            this.userListener.onEventQueueSizeExceeded(i);
        }
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventQueueTimeExceeded(int i) {
        EventListener eventListener = this.sessionReplayListener;
        if (eventListener != null) {
            eventListener.onEventQueueTimeExceeded(i);
        }
        if (this.userListener != null) {
            this.userListener.onEventQueueTimeExceeded(i);
        }
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onShutdown() {
        EventListener eventListener = this.sessionReplayListener;
        if (eventListener != null) {
            eventListener.onShutdown();
        }
        if (this.userListener != null) {
            this.userListener.onShutdown();
        }
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onStart(EventManager eventManager) {
        EventListener eventListener = this.sessionReplayListener;
        if (eventListener != null) {
            eventListener.onStart(eventManager);
        }
        if (this.userListener != null) {
            this.userListener.onStart(eventManager);
        }
    }

    public void setSessionReplayListener(EventListener eventListener) {
    }

    public void setUserListener(EventListener eventListener) {
        this.userListener = eventListener;
    }
}
