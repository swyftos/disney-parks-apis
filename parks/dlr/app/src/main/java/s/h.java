package s;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f21589a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CancellationSignal f21590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t4.f f21591c;

    class a implements c {
        a() {
        }

        @Override // s.h.c
        public t4.f a() {
            return new t4.f();
        }

        @Override // s.h.c
        public CancellationSignal b() {
            return b.b();
        }
    }

    private static class b {
        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    interface c {
        t4.f a();

        CancellationSignal b();
    }

    h() {
    }

    void a() {
        CancellationSignal cancellationSignal = this.f21590b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException unused) {
            }
            this.f21590b = null;
        }
        t4.f fVar = this.f21591c;
        if (fVar != null) {
            try {
                fVar.a();
            } catch (NullPointerException unused2) {
            }
            this.f21591c = null;
        }
    }

    CancellationSignal b() {
        if (this.f21590b == null) {
            this.f21590b = this.f21589a.b();
        }
        return this.f21590b;
    }

    t4.f c() {
        if (this.f21591c == null) {
            this.f21591c = this.f21589a.a();
        }
        return this.f21591c;
    }
}
