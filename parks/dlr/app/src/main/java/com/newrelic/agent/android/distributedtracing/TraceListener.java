package com.newrelic.agent.android.distributedtracing;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface TraceListener {
    void onSpanCreated(Map<String, String> map);

    void onTraceCreated(Map<String, String> map);
}
