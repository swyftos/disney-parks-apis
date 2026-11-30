package com.microblink.blinkcard.entities.recognizers.blinkcard;

import androidx.annotation.Keep;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
