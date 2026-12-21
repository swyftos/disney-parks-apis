package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RRWebRRWebTouchUpDownData implements RRWebTouchData {
    public int id;
    public int source;
    public int type;
    public float x;
    public float y;

    public RRWebRRWebTouchUpDownData(int i, int i2, int i3, float f, float f2) {
        this.source = i;
        this.type = i2;
        this.id = i3;
        this.x = f;
        this.y = f2;
    }
}
