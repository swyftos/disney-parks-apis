package androidx.biometric;

import androidx.core.hardware.fingerprint.FingerprintManagerCompat;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class AuthenticationCallbackProvider {
    private android.hardware.biometrics.BiometricPrompt.AuthenticationCallback mBiometricCallback;
    private FingerprintManagerCompat.AuthenticationCallback mFingerprintCallback;
    final Listener mListener;

    private static class Api28Impl {
        private Api28Impl() {
        }

        static android.hardware.biometrics.BiometricPrompt.AuthenticationCallback createCallback(final Listener r1) {
            return new AnonymousClass1(r1);
        }
    }

    private static class Api30Impl {
        private Api30Impl() {
        }

        static int getAuthenticationType(android.hardware.biometrics.BiometricPrompt.AuthenticationResult r0) {
            return r0.getAuthenticationType();
        }
    }

    static class Listener {
        void onError(int r1, CharSequence r2) {
        }

        void onFailure() {
        }

        void onHelp(CharSequence r1) {
        }

        void onSuccess(BiometricPrompt.AuthenticationResult r1) {
        }

        Listener() {
        }
    }

    AuthenticationCallbackProvider(Listener r1) {
        this.mListener = r1;
    }

    android.hardware.biometrics.BiometricPrompt.AuthenticationCallback getBiometricCallback() {
        if (this.mBiometricCallback != null) goto L6;
        this.mBiometricCallback = Api28Impl.createCallback(this.mListener);
    L6:
        return this.mBiometricCallback;
    }

    FingerprintManagerCompat.AuthenticationCallback getFingerprintCallback() {
        if (this.mFingerprintCallback != null) goto L6;
        this.mFingerprintCallback = new AnonymousClass1(this);
    L6:
        return this.mFingerprintCallback;
    }
}
