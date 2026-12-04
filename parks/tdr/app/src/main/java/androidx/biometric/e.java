package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.util.Log;

/* JADX INFO: compiled from: BiometricManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f7222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BiometricManager f7223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p022e0.a f7224c = null;

    /* JADX INFO: compiled from: BiometricManager.java */
    private static class a {
        static BiometricManager a(Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    private static class b {
        static int a(BiometricManager biometricManager, int i5) {
            return biometricManager.canAuthenticate(i5);
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    private static class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7225a;

        c(Context context) {
            this.f7225a = context.getApplicationContext();
        }

        @Override // androidx.biometric.e.d
        public BiometricManager a() {
            return a.a(this.f7225a);
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    interface d {
        BiometricManager a();
    }

    e(d dVar) {
        this.f7222a = dVar;
        this.f7223b = dVar.a();
    }

    public static e c(Context context) {
        return new e(new c(context));
    }

    @Deprecated
    public int a() {
        return b(255);
    }

    public int b(int i5) {
        BiometricManager biometricManager = this.f7223b;
        if (biometricManager != null) {
            return b.a(biometricManager, i5);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }
}
