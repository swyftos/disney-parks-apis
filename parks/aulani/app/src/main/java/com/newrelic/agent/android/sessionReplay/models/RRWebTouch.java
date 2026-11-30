package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class RRWebTouch implements RRWebEvent {
    public RRWebTouchData data;
    public long timestamp;
    public int type;

    public RRWebTouch(long j, int i, RRWebTouchData rRWebTouchData) {
        this.timestamp = j;
        this.type = i;
        this.data = rRWebTouchData;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.RRWebEvent
    public long getTimestamp() {
        return this.timestamp;
    }
}
