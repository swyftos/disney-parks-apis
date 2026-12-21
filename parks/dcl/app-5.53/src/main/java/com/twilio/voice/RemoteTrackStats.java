package com.twilio.voice;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class RemoteTrackStats extends BaseTrackStats {
    public final long bytesReceived;
    public final int packetsReceived;

    protected RemoteTrackStats(String str, int i, String str2, String str3, double d, long j, int i2) {
        super(str, i, str2, str3, d);
        this.bytesReceived = j;
        this.packetsReceived = i2;
    }
}
