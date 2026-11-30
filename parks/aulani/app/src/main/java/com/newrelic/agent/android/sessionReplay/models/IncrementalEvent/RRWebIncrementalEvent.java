package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

import com.newrelic.agent.android.sessionReplay.models.RRWebEvent;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class RRWebIncrementalEvent implements RRWebEvent {
    public RRWebIncrementalData data;
    public long timestamp;
    public int type = 3;

    public RRWebIncrementalEvent(long j, RRWebIncrementalData rRWebIncrementalData) {
        this.timestamp = j;
        this.data = rRWebIncrementalData;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.RRWebEvent
    public long getTimestamp() {
        return this.timestamp;
    }
}
