package com.snap.camerakit.internal;

import android.media.AudioRecord;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class gg2 {
    public static final x4.i a = new x4.i(8);

    public static final y56 a() {
        int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2);
        AudioRecord audioRecord = new AudioRecord(1, 44100, 16, 2, minBufferSize);
        if (audioRecord.getState() == 1) {
            return new y56(new ei4(minBufferSize), audioRecord);
        }
        throw new IllegalStateException("Expected AudioRecord state to be initialized");
    }
}
