package com.disney.wdpro.scanner.zxing.client.interfaces;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public interface ScanCommand {
    void pauseDecoding();

    void restartPreviewAfterDelay(long j);

    void resumeDecoding();

    void setScanAreaManager(ScanAreaManager scanAreaManager);

    void turnTorchOn(boolean z);
}
