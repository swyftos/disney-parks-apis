package com.microblink.blinkcard.hardware;

import lh0.l3;

/* JADX INFO: loaded from: classes3.dex */
public class HardwareInfo {
    static {
        l3.a();
    }

    private static native long doCompactNativeMemory();

    private static native String hardwareInfoNativeGet();

    private static native long nativeAllocatedSize();
}
