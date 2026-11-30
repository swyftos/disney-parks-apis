package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class RRWebFullSnapshotEvent implements RRWebEvent {
    public Data data;
    public long timestamp;
    public int type = 2;

    public RRWebFullSnapshotEvent(long j, Data data) {
        this.timestamp = j;
        this.data = data;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.RRWebEvent
    public long getTimestamp() {
        return this.timestamp;
    }
}
