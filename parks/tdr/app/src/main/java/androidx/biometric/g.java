package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;

/* JADX INFO: compiled from: CancellationSignalProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f7254a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CancellationSignal f7255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p047j0.e f7256c;

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    class a implements c {
        a() {
        }

        @Override // androidx.biometric.g.c
        public p047j0.e a() {
            return new p047j0.e();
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
        p047j0.e a();

        CancellationSignal b();
    }

    g() {
    }

    void a() {
        CancellationSignal cancellationSignal = this.f7255b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e5) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e5);
            }
            this.f7255b = null;
        }
        p047j0.e eVar = this.f7256c;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (NullPointerException e6) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e6);
            }
            this.f7256c = null;
        }
    }

    CancellationSignal b() {
        if (this.f7255b == null) {
            this.f7255b = this.f7254a.b();
        }
        return this.f7255b;
    }

    p047j0.e c() {
        if (this.f7256c == null) {
            this.f7256c = this.f7254a.a();
        }
        return this.f7256c;
    }
}
