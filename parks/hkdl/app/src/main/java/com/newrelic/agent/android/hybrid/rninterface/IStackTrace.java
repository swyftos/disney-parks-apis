package com.newrelic.agent.android.hybrid.rninterface;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public interface IStackTrace {
    String getBuildId();

    Map<String, Object> getCustomAttributes();

    String getStackId();

    IStackTraceException getStackTraceException();

    String getStackType();

    IStack[] getStacks();

    boolean isFatal();
}
