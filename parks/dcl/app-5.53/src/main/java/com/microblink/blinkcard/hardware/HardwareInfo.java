package com.microblink.blinkcard.hardware;

import com.microblink.blinkcard.secured.lIlIIllIll;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
