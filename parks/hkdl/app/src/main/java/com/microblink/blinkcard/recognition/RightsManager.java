package com.microblink.blinkcard.recognition;

import com.coroutines.MMEConstants;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class RightsManager {
    public static String a() {
        String strNativeGetLicenseID = nativeGetLicenseID();
        return strNativeGetLicenseID == null ? MMEConstants.EMPTY : strNativeGetLicenseID;
    }

    public static String b() {
        String strNativeGetLicensee = nativeGetLicensee();
        return strNativeGetLicensee == null ? MMEConstants.EMPTY : strNativeGetLicensee;
    }

    public static boolean c() {
        return nativeIsLicenseOk();
    }

    public static boolean d(Right right) {
        return nativeIsRightEnabled(right.llIIlIlIIl());
    }

    public static String[] e() {
        String[] strArrNativeGetApplicationIDs = nativeGetApplicationIDs();
        return strArrNativeGetApplicationIDs == null ? new String[]{MMEConstants.EMPTY} : strArrNativeGetApplicationIDs;
    }

    private static native String[] nativeGetApplicationIDs();

    private static native String nativeGetLicenseID();

    private static native String nativeGetLicensee();

    private static native boolean nativeIsLicenseOk();

    private static native boolean nativeIsRightEnabled(int i);
}
