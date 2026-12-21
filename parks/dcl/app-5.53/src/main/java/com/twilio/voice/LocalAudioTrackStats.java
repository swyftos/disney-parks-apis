package com.twilio.voice;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class LocalAudioTrackStats extends LocalTrackStats {
    public final int audioLevel;
    public final int jitter;

    LocalAudioTrackStats(String str, int i, String str2, String str3, double d, long j, int i2, long j2, int i3, int i4) {
        super(str, i, str2, str3, d, j, i2, j2);
        this.audioLevel = i3;
        this.jitter = i4;
    }
}
