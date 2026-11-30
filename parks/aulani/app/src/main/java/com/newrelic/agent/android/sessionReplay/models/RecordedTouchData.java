package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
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
