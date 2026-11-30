package com.looksery.sdk.listener;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface SnapcodeAnalyzerListener {
    void onNewSnapcodeDetected(boolean z, int i, int i2, String str, byte[] bArr);

    void onSnapcodeLost();
}
