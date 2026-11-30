package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class CancellationSignalProvider {
    private static final String TAG = "CancelSignalProvider";
    private CancellationSignal mBiometricCancellationSignal;
    private androidx.core.os.CancellationSignal mFingerprintCancellationSignal;
    private final Injector mInjector;

    private static class Api16Impl {
        private Api16Impl() {
        }

        static CancellationSignal create() {
            return new CancellationSignal();
        }

        static void cancel(CancellationSignal r0) {
            r0.cancel();
        }
    }

    interface Injector {
        CancellationSignal getBiometricCancellationSignal();

        androidx.core.os.CancellationSignal getFingerprintCancellationSignal();
    }

    CancellationSignalProvider() {
        this.mInjector = new AnonymousClass1(this);
    }

    CancellationSignalProvider(Injector r1) {
        this.mInjector = r1;
    }

    CancellationSignal getBiometricCancellationSignal() {
        if (this.mBiometricCancellationSignal != null) goto L6;
        this.mBiometricCancellationSignal = this.mInjector.getBiometricCancellationSignal();
    L6:
        return this.mBiometricCancellationSignal;
    }

    androidx.core.os.CancellationSignal getFingerprintCancellationSignal() {
        if (this.mFingerprintCancellationSignal != null) goto L6;
        this.mFingerprintCancellationSignal = this.mInjector.getFingerprintCancellationSignal();
    L6:
        return this.mFingerprintCancellationSignal;
    }

    void cancel() {
        CancellationSignal r0 = this.mBiometricCancellationSignal;
        if (r0 != null) goto L19;
    L9:
        androidx.core.os.CancellationSignal r1 = this.mFingerprintCancellationSignal;
        if (r1 == null) goto L21;
        r1.cancel();     // Catch: NullPointerException -> L13
    L15:
        this.mFingerprintCancellationSignal = null;
        return;
    L13:
        e = move-exception;
        Log.e(TAG, "Got NPE while canceling fingerprint authentication.", e);
        goto L15
    L21:
        return;
    L19:
        Api16Impl.cancel(r0);     // Catch: NullPointerException -> L6
    L8:
        this.mBiometricCancellationSignal = null;
    L6:
        e = move-exception;
        Log.e(TAG, "Got NPE while canceling biometric authentication.", e);
        goto L8
    }
}
