package androidx.biometric;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class BiometricErrorData {
    private final int mErrorCode;
    private final CharSequence mErrorMessage;

    BiometricErrorData(int r1, CharSequence r2) {
        this.mErrorCode = r1;
        this.mErrorMessage = r2;
    }

    int getErrorCode() {
        return this.mErrorCode;
    }

    CharSequence getErrorMessage() {
        return this.mErrorMessage;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.mErrorCode), convertToString(this.mErrorMessage)});
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof BiometricErrorData) == false) goto L10;
        BiometricErrorData r5 = (BiometricErrorData) r4;
        if (this.mErrorCode != r5.mErrorCode) goto L10;
        if (isErrorMessageEqualTo(r5.mErrorMessage) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private boolean isErrorMessageEqualTo(CharSequence r1) {
        String r0 = convertToString(this.mErrorMessage);
        String r2 = convertToString(r1);
        if (r0 != null) goto L5;
        if (r2 != null) goto L5;
        return true;
    L5:
        if (r0 != null) goto L7;
        return false;
    L7:
        if (r0.equals(r2) == false) goto L13;
        return true;
    L13:
        return false;
    }

    private static String convertToString(CharSequence r0) {
        if (r0 != null) goto L4;
        return null;
    L4:
        return r0.toString();
    }
}
