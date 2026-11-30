package com.disney.wdpro.scanner.zxing.client.interfaces;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ErrorHandler {
    void reportCameraHardwareError(Throwable th);

    void reportTimeOut();

    void reportUnknownError(Throwable th);
}
