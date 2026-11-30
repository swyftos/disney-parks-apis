package com.disney.wdpro.scanner.zxing.client.interfaces;

/* JADX INFO: loaded from: classes27.dex */
public interface ErrorHandler {
    void reportCameraHardwareError(Throwable th);

    void reportTimeOut();

    void reportUnknownError(Throwable th);
}
