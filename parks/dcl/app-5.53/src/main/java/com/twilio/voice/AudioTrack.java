package com.twilio.voice;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
abstract class AudioTrack implements Track {
    private boolean isEnabled;
    private final String name;

    AudioTrack(boolean z, String str) {
        this.isEnabled = z;
        this.name = str;
    }

    @Override // com.twilio.voice.Track
    public boolean isEnabled() {
        return this.isEnabled;
    }

    @Override // com.twilio.voice.Track
    public String getName() {
        return this.name;
    }

    void setEnabled(boolean z) {
        this.isEnabled = z;
    }
}
