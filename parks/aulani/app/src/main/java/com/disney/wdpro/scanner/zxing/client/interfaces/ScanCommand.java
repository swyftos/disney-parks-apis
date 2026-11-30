package com.disney.wdpro.scanner.zxing.client.interfaces;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ScanCommand {
    void pauseDecoding();

    void restartPreviewAfterDelay(long j);

    void resumeDecoding();

    void setScanAreaManager(ScanAreaManager scanAreaManager);

    void turnTorchOn(boolean z);
}
