package com.microblink.blinkcard.recognition;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
