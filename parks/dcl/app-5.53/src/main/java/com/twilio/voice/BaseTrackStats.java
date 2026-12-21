package com.twilio.voice;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class BaseTrackStats {
    public final String codec;
    public final int packetsLost;
    public final String ssrc;
    public final double timestamp;
    public final String trackId;

    BaseTrackStats(String str, int i, String str2, String str3, double d) {
        this.trackId = str;
        this.packetsLost = i;
        this.codec = str2;
        this.ssrc = str3;
        this.timestamp = d;
    }
}
