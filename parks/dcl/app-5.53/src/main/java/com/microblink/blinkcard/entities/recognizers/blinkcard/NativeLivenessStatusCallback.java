package com.microblink.blinkcard.entities.recognizers.blinkcard;

import androidx.annotation.Keep;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class NativeLivenessStatusCallback {
    LivenessStatusCallback llIIlIlIIl;

    NativeLivenessStatusCallback(LivenessStatusCallback livenessStatusCallback) {
        this.llIIlIlIIl = livenessStatusCallback;
    }

    @Keep
    public void onLivenessStatus(int i) {
        this.llIIlIlIIl.onLivenessStatus(LivenessStatus.fromId(i));
    }
}
