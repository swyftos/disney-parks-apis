package com.newrelic.agent.android.api.v2;

/* JADX INFO: loaded from: classes4.dex */
public interface TraceMachineInterface {
    long getCurrentThreadId();

    String getCurrentThreadName();

    boolean isUIThread();
}
