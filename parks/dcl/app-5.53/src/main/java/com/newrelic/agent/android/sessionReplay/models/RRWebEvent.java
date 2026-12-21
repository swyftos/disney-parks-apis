package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface RRWebEvent {
    public static final int RRWEB_EVENT_FULL_SNAPSHOT = 2;
    public static final int RRWEB_EVENT_INCREMENTAL_SNAPSHOT = 3;
    public static final int RRWE_EVENT_META = 4;

    long getTimestamp();
}
