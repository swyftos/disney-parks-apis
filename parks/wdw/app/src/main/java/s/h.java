package s;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f20918a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CancellationSignal f20919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t4.f f20920c;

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
        CancellationSignal cancellationSignal = this.f20919b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException unused) {
            }
            this.f20919b = null;
        }
        t4.f fVar = this.f20920c;
        if (fVar != null) {
            try {
                fVar.a();
            } catch (NullPointerException unused2) {
            }
            this.f20920c = null;
        }
    }

    CancellationSignal b() {
        if (this.f20919b == null) {
            this.f20919b = this.f20918a.b();
        }
        return this.f20919b;
    }

    t4.f c() {
        if (this.f20920c == null) {
            this.f20920c = this.f20918a.a();
        }
        return this.f20920c;
    }
}
