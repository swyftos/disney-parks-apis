package com.microblink.blinkcard.entities.recognizers.blinkcard;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
final class NativeLivenessStatusCallback {
    LivenessStatusCallback a;

    NativeLivenessStatusCallback(LivenessStatusCallback livenessStatusCallback) {
        this.a = livenessStatusCallback;
    }

    @Keep
    public void onLivenessStatus(int i) {
        this.a.X(LivenessStatus.fromId(i));
    }
}
