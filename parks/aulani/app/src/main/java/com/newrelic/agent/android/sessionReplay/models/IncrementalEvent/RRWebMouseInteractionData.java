package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class RRWebMouseInteractionData extends RRWebIncrementalData {
    public int id;
    public int type;
    public float x;
    public float y;

    public RRWebMouseInteractionData(int i, int i2, float f, float f2) {
        this.source = 2;
        this.type = i;
        this.id = i2;
        this.x = f;
        this.y = f2;
    }
}
