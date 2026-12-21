package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;

/* JADX INFO: compiled from: CancellationSignalProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16606a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CancellationSignal f16607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p106i0.e f16608c;

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    class a implements c {
        a() {
        }

        @Override // androidx.biometric.g.c
        public p106i0.e a() {
            return new p106i0.e();
        }

        @Override // androidx.biometric.g.c
        public CancellationSignal b() {
            return b.b();
        }
    }

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    private static class b {
        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    interface c {
        p106i0.e a();

        CancellationSignal b();
    }

    g() {
    }

    void a() {
        CancellationSignal cancellationSignal = this.f16607b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e10) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e10);
            }
            this.f16607b = null;
        }
        p106i0.e eVar = this.f16608c;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (NullPointerException e11) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e11);
            }
            this.f16608c = null;
        }
    }

    CancellationSignal b() {
        if (this.f16607b == null) {
            this.f16607b = this.f16606a.b();
        }
        return this.f16607b;
    }

    p106i0.e c() {
        if (this.f16608c == null) {
            this.f16608c = this.f16606a.a();
        }
        return this.f16608c;
    }
}
