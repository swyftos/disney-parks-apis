package com.newrelic.agent.android.sessionReplay;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayFrame {
    public int height;
    public SessionReplayViewThingyInterface rootThingy;
    public long timestamp;
    public int width;

    public SessionReplayFrame(SessionReplayViewThingyInterface sessionReplayViewThingyInterface, long j, int i, int i2) {
        this.timestamp = j;
        this.rootThingy = sessionReplayViewThingyInterface;
        this.width = i;
        this.height = i2;
    }
}
