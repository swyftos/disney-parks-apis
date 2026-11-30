package androidx.biometric;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class AuthenticatorUtils {
    private static final int BIOMETRIC_CLASS_MASK = 32767;

    static boolean isDeviceCredentialAllowed(int r1) {
        if ((r1 & 32768) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean isSomeBiometricAllowed(int r0) {
        if ((r0 & BIOMETRIC_CLASS_MASK) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean isSupportedCombination(int r2) {
        if (r2 != 15) goto L5;
    L16:
        return true;
    L5:
        if (r2 == 255) goto L16;
        if (r2 == 32768) goto L16;
        if (r2 == 32783) goto L16;
        if (r2 == 33023) goto L16;
        if (r2 != 0) goto L14;
        return true;
    L14:
        return false;
    }

    static boolean isWeakBiometricAllowed(int r1) {
        if ((r1 & 255) != 255) goto L6;
        return true;
    L6:
        return false;
    }

    private AuthenticatorUtils() {
    }

    static String convertToString(int r1) {
        if (r1 != 15) goto L5;
        return "BIOMETRIC_STRONG";
    L5:
        if (r1 != 255) goto L7;
        return "BIOMETRIC_WEAK";
    L7:
        if (r1 != 32768) goto L9;
        return "DEVICE_CREDENTIAL";
    L9:
        if (r1 != 32783) goto L11;
        return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
    L11:
        if (r1 != 33023) goto L13;
        return "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
    L13:
        return String.valueOf(r1);
    }

    static int getConsolidatedAuthenticators(BiometricPrompt.PromptInfo r1, BiometricPrompt.CryptoObject r2) {
        if (r1.getAllowedAuthenticators() != 0) goto L5;
        if (r2 == null) goto L8;
        int r3 = 15;
    L10:
        if (r1.isDeviceCredentialAllowed() == true) goto L12;
        return r3;
    L12:
        return 32768 | r3;
    L8:
        r3 = 255;
        goto L10
    L5:
        return r1.getAllowedAuthenticators();
    }
}
