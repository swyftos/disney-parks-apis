package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
