package com.newrelic.agent.android.sessionReplay;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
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
