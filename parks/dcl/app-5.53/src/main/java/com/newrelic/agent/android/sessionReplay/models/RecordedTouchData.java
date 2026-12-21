package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RecordedTouchData {
    public int actionType;
    public int originatingViewId;
    public long timestamp;
    public float xCoordinate;
    public float yCoordinate;

    public RecordedTouchData(int i, int i2, float f, float f2, long j) {
        this.actionType = i;
        this.originatingViewId = i2;
        this.xCoordinate = f;
        this.yCoordinate = f2;
        this.timestamp = j;
    }
}
