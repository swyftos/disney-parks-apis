package com.newrelic.agent.android.background;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface ApplicationStateListener {
    void applicationBackgrounded(ApplicationStateEvent applicationStateEvent);

    void applicationForegrounded(ApplicationStateEvent applicationStateEvent);
}
