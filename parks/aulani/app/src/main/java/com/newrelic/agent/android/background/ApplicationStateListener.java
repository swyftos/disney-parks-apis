package com.newrelic.agent.android.background;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface ApplicationStateListener {
    void applicationBackgrounded(ApplicationStateEvent applicationStateEvent);

    void applicationForegrounded(ApplicationStateEvent applicationStateEvent);
}
