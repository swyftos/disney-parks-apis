package androidx.biometric;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class BiometricManager {
    public static final int BIOMETRIC_ERROR_HW_UNAVAILABLE = 1;
    public static final int BIOMETRIC_ERROR_NONE_ENROLLED = 11;
    public static final int BIOMETRIC_ERROR_NO_HARDWARE = 12;
    public static final int BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED = 15;
    public static final int BIOMETRIC_ERROR_UNSUPPORTED = -2;
    public static final int BIOMETRIC_STATUS_UNKNOWN = -1;
    public static final int BIOMETRIC_SUCCESS = 0;
    private static final String TAG = "BiometricManager";
    private final android.hardware.biometrics.BiometricManager mBiometricManager;
    private final FingerprintManagerCompat mFingerprintManager;
    private final Injector mInjector;

    private static class Api29Impl {
        private Api29Impl() {
        }

        static android.hardware.biometrics.BiometricManager create(Context r1) {
            return (android.hardware.biometrics.BiometricManager) r1.getSystemService(android.hardware.biometrics.BiometricManager.class);
        }

        static int canAuthenticate(android.hardware.biometrics.BiometricManager r0) {
            return r0.canAuthenticate();
        }

        static Method getCanAuthenticateWithCryptoMethod() {
            return android.hardware.biometrics.BiometricManager.class.getMethod("canAuthenticate", new Class[]{android.hardware.biometrics.BiometricPrompt.CryptoObject.class});
        L4:
            return null;
        }
    }

    private static class Api30Impl {
        private Api30Impl() {
        }

        static int canAuthenticate(android.hardware.biometrics.BiometricManager r0, int r1) {
            return r0.canAuthenticate(r1);
        }
    }

    public interface Authenticators {
        public static final int BIOMETRIC_STRONG = 15;
        public static final int BIOMETRIC_WEAK = 255;
        public static final int DEVICE_CREDENTIAL = 32768;
    }

    private static class DefaultInjector implements Injector {
        private final Context mContext;

        DefaultInjector(Context r1) {
            this.mContext = r1.getApplicationContext();
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public android.hardware.biometrics.BiometricManager getBiometricManager() {
            return Api29Impl.create(this.mContext);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public FingerprintManagerCompat getFingerprintManager() {
            return FingerprintManagerCompat.from(this.mContext);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public boolean isDeviceSecurable() {
            if (KeyguardUtils.getKeyguardManager(this.mContext) == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public boolean isDeviceSecuredWithCredential() {
            return KeyguardUtils.isDeviceSecuredWithCredential(this.mContext);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public boolean isFingerprintHardwarePresent() {
            return PackageUtils.hasSystemFeatureFingerprint(this.mContext);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public boolean isStrongBiometricGuaranteed() {
            return DeviceUtils.canAssumeStrongBiometrics(this.mContext, Build.MODEL);
        }
    }

    interface Injector {
        android.hardware.biometrics.BiometricManager getBiometricManager();

        FingerprintManagerCompat getFingerprintManager();

        boolean isDeviceSecurable();

        boolean isDeviceSecuredWithCredential();

        boolean isFingerprintHardwarePresent();

        boolean isStrongBiometricGuaranteed();
    }

    public static BiometricManager from(Context r2) {
        return new BiometricManager(new DefaultInjector(r2));
    }

    BiometricManager(Injector r1) {
        this.mInjector = r1;
        this.mBiometricManager = r1.getBiometricManager();
        this.mFingerprintManager = null;
    }

    @Deprecated
    public int canAuthenticate() {
        return canAuthenticate(255);
    }

    public int canAuthenticate(int r1) {
        android.hardware.biometrics.BiometricManager r0 = this.mBiometricManager;
        if (r0 != null) goto L7;
        Log.e(TAG, "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    L7:
        return Api30Impl.canAuthenticate(r0, r1);
    }

    private int canAuthenticateCompat(int r3) {
        if (AuthenticatorUtils.isSupportedCombination(r3) == true) goto L7;
        return -2;
    L7:
        if (r3 != 0) goto L10;
        return 12;
    L10:
        if (this.mInjector.isDeviceSecurable() == true) goto L13;
        return 12;
    L13:
        if (AuthenticatorUtils.isDeviceCredentialAllowed(r3) == false) goto L21;
        if (this.mInjector.isDeviceSecuredWithCredential() == false) goto L18;
        return 0;
    L18:
        return 11;
    L21:
        return canAuthenticateWithFingerprint();
    }

    private int canAuthenticateWithStrongBiometricOnApi29() {
        Method r1 = Api29Impl.getCanAuthenticateWithCryptoMethod();
        if (r1 == null) goto L14;
        android.hardware.biometrics.BiometricPrompt.CryptoObject r2 = CryptoObjectUtils.wrapForBiometricPrompt(CryptoObjectUtils.createFakeCryptoObject());
        if (r2 == null) goto L14;
        Object r3 = r1.invoke(this.mBiometricManager, new Object[]{r2});     // Catch: Throwable -> L12
        if ((r3 instanceof Integer) == true) goto L9;
        Log.w(TAG, "Invalid return type for canAuthenticate(CryptoObject).");     // Catch: Throwable -> L12
        goto L14
    L9:
        return ((Integer) r3).intValue();
    L12:
        e = move-exception;
        Log.w(TAG, "Failed to invoke canAuthenticate(CryptoObject).", e);
    L14:
        int r0 = canAuthenticateWithWeakBiometricOnApi29();
        if (this.mInjector.isStrongBiometricGuaranteed() == true) goto L20;
        if (r0 != 0) goto L20;
        return canAuthenticateWithFingerprintOrUnknownBiometric();
    L20:
        return r0;
    }

    private int canAuthenticateWithWeakBiometricOnApi29() {
        android.hardware.biometrics.BiometricManager r1 = this.mBiometricManager;
        if (r1 != null) goto L7;
        Log.e(TAG, "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    L7:
        return Api29Impl.canAuthenticate(r1);
    }

    private int canAuthenticateWithFingerprintOrUnknownBiometric() {
        if (this.mInjector.isDeviceSecuredWithCredential() == true) goto L7;
        return canAuthenticateWithFingerprint();
    L7:
        if (canAuthenticateWithFingerprint() != 0) goto L10;
        return 0;
    L10:
        return -1;
    }

    private int canAuthenticateWithFingerprint() {
        FingerprintManagerCompat r0 = this.mFingerprintManager;
        if (r0 != null) goto L7;
        Log.e(TAG, "Failure in canAuthenticate(). FingerprintManager was null.");
        return 1;
    L7:
        if (r0.isHardwareDetected() == true) goto L11;
        return 12;
    L11:
        if (this.mFingerprintManager.hasEnrolledFingerprints() == true) goto L14;
        return 11;
    L14:
        return 0;
    }
}
