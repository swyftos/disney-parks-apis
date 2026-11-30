package com.microblink.blinkcard.hardware;

import dg0.l3;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class HardwareInfo {
    static {
        l3.a();
    }

    private static native long doCompactNativeMemory();

    private static native String hardwareInfoNativeGet();

    private static native long nativeAllocatedSize();
}
