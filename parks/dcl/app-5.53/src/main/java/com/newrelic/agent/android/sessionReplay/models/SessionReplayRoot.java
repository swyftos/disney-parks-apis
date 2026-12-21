package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayRoot {
    public Data data;
    public long timestamp;
    public int type;

    public SessionReplayRoot(int i, Data data, long j) {
        this.type = i;
        this.data = data;
        this.timestamp = j;
    }

    public int getType() {
        return this.type;
    }

    public Data getData() {
        return this.data;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }
}
