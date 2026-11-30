package com.microblink.blinkcard.recognition;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class RightsManager {
    public static String a() {
        String strNativeGetLicenseID = nativeGetLicenseID();
        return strNativeGetLicenseID == null ? "" : strNativeGetLicenseID;
    }

    public static String b() {
        String strNativeGetLicensee = nativeGetLicensee();
        return strNativeGetLicensee == null ? "" : strNativeGetLicensee;
    }

    public static boolean c() {
        return nativeIsLicenseOk();
    }

    public static boolean d(Right right) {
        return nativeIsRightEnabled(right.llIIlIlIIl());
    }

    public static String[] e() {
        String[] strArrNativeGetApplicationIDs = nativeGetApplicationIDs();
        return strArrNativeGetApplicationIDs == null ? new String[]{""} : strArrNativeGetApplicationIDs;
    }

    private static native String[] nativeGetApplicationIDs();

    private static native String nativeGetLicenseID();

    private static native String nativeGetLicensee();

    private static native boolean nativeIsLicenseOk();

    private static native boolean nativeIsRightEnabled(int i);
}
