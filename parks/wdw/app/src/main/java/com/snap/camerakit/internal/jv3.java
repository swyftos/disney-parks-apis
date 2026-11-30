package com.snap.camerakit.internal;

/* JADX INFO: loaded from: classes31.dex */
public final class jv3 extends Exception {
    public jv3(long j, long j2) {
        super("Unexpected audio track timestamp discontinuity: expected " + j2 + ", got " + j);
    }
}
