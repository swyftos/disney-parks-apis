package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public interface RRWebEvent {
    public static final int RRWEB_EVENT_FULL_SNAPSHOT = 2;
    public static final int RRWEB_EVENT_INCREMENTAL_SNAPSHOT = 3;
    public static final int RRWE_EVENT_META = 4;

    long getTimestamp();
}
