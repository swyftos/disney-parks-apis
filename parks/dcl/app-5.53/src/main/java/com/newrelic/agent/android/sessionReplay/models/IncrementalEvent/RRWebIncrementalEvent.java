package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

import com.newrelic.agent.android.sessionReplay.models.RRWebEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
