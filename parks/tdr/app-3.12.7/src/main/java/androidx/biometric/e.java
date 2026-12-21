package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.util.Log;

/* JADX INFO: compiled from: BiometricManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f16574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BiometricManager f16575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p041d0.a f16576c = null;

    /* JADX INFO: compiled from: BiometricManager.java */
    private static class a {
        static BiometricManager a(Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    private static class b {
        static int a(BiometricManager biometricManager, int i10) {
            return biometricManager.canAuthenticate(i10);
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    private static class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f16577a;

        c(Context context) {
            this.f16577a = context.getApplicationContext();
        }

        @Override // androidx.biometric.e.d
        public BiometricManager a() {
            return a.a(this.f16577a);
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    interface d {
        BiometricManager a();
    }

    e(d dVar) {
        this.f16574a = dVar;
        this.f16575b = dVar.a();
    }

    public static e c(Context context) {
        return new e(new c(context));
    }

    @Deprecated
    public int a() {
        return b(255);
    }

    public int b(int i10) {
        BiometricManager biometricManager = this.f16575b;
        if (biometricManager != null) {
            return b.a(biometricManager, i10);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }
}
