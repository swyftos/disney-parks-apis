package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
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
