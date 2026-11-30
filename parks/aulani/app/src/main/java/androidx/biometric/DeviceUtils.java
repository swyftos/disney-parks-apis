package androidx.biometric;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class DeviceUtils {
    static boolean canAssumeStrongBiometrics(Context r0, String r1) {
        return false;
    }

    static boolean shouldDelayShowingPrompt(Context r0, String r1) {
        return false;
    }

    static boolean shouldHideFingerprintDialog(Context r0, String r1) {
        return false;
    }

    static boolean shouldUseFingerprintForCrypto(Context r0, String r1, String r2) {
        return false;
    }

    private DeviceUtils() {
    }

    private static boolean isVendorInList(Context r3, String r4, int r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String[] r6 = r3.getResources().getStringArray(r5);
        int r7 = r6.length;
        int r1 = 0;
    L6:
        if (r1 >= r7) goto L12;
        if (r4.equalsIgnoreCase(r6[r1]) == true) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    private static boolean isModelInPrefixList(Context r3, String r4, int r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String[] r6 = r3.getResources().getStringArray(r5);
        int r7 = r6.length;
        int r1 = 0;
    L6:
        if (r1 >= r7) goto L12;
        if (r4.startsWith(r6[r1]) == true) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    private static boolean isModelInList(Context r3, String r4, int r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String[] r6 = r3.getResources().getStringArray(r5);
        int r7 = r6.length;
        int r1 = 0;
    L6:
        if (r1 >= r7) goto L12;
        if (r4.equals(r6[r1]) == true) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }
}
