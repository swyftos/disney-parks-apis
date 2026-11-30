package com.microblink.blinkcard.entities.recognizers.blinkcard;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class NativeLivenessStatusCallback {
    LivenessStatusCallback a;

    NativeLivenessStatusCallback(LivenessStatusCallback livenessStatusCallback) {
        this.a = livenessStatusCallback;
    }

    @Keep
    public void onLivenessStatus(int i) {
        this.a.H(LivenessStatus.fromId(i));
    }
}
