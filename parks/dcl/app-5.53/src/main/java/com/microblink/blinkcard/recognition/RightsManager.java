package com.microblink.blinkcard.recognition;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class RightsManager {
    public static String IlIllIlIIl() {
        String strNativeGetLicenseID = nativeGetLicenseID();
        return strNativeGetLicenseID == null ? "" : strNativeGetLicenseID;
    }

    public static String IllIIIllII() {
        String strNativeGetLicensee = nativeGetLicensee();
        return strNativeGetLicensee == null ? "" : strNativeGetLicensee;
    }

    public static boolean llIIIlllll() {
        return nativeIsLicenseOk();
    }

    public static boolean llIIlIlIIl(Right right) {
        return nativeIsRightEnabled(right.llIIlIlIIl());
    }

    private static native String[] nativeGetApplicationIDs();

    private static native String nativeGetLicenseID();

    private static native String nativeGetLicensee();

    private static native boolean nativeIsLicenseOk();

    private static native boolean nativeIsRightEnabled(int i);

    public static String[] llIIlIlIIl() {
        String[] strArrNativeGetApplicationIDs = nativeGetApplicationIDs();
        return strArrNativeGetApplicationIDs == null ? new String[]{""} : strArrNativeGetApplicationIDs;
    }
}
