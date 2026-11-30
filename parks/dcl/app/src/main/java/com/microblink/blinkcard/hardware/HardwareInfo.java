package com.microblink.blinkcard.hardware;

import com.microblink.blinkcard.secured.lIlIIllIll;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public class HardwareInfo {
    static {
        lIlIIllIll.IlIllIlIIl();
    }

    public static long allocatedMLSize() {
        return nativeAllocatedSize();
    }

    public static long compactMLNativeMemory() {
        return doCompactNativeMemory();
    }

    private static native long doCompactNativeMemory();

    public static String getHardwareInfo() {
        return hardwareInfoNativeGet();
    }

    private static native String hardwareInfoNativeGet();

    private static native long nativeAllocatedSize();
}
