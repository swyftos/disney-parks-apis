package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RRWebMetaEvent implements RRWebEvent {
    public RRWebMetaEventData data;
    public long timestamp;
    public int type = 4;

    public static class RRWebMetaEventData {
        public int height;
        public String href;
        public int width;

        public RRWebMetaEventData(String str, int i, int i2) {
            this.href = str;
            this.width = i;
            this.height = i2;
        }
    }

    public RRWebMetaEvent(RRWebMetaEventData rRWebMetaEventData, long j) {
        this.data = rRWebMetaEventData;
        this.timestamp = j;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.RRWebEvent
    public long getTimestamp() {
        return this.timestamp;
    }
}
