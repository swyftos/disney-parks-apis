package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class SessionReplayRoot {
    public Data data;
    public long timestamp;
    public int type;

    public SessionReplayRoot(int i, Data data, long j) {
        this.type = i;
        this.data = data;
        this.timestamp = j;
    }

    public Data getData() {
        return this.data;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getType() {
        return this.type;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setType(int i) {
        this.type = i;
    }
}
