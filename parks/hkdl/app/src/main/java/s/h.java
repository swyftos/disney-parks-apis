package s;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f21516a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CancellationSignal f21517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p4.f f21518c;

    class a implements c {
        a() {
        }

        @Override // s.h.c
        public p4.f a() {
            return new p4.f();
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
        p4.f a();

        CancellationSignal b();
    }

    h() {
    }

    void a() {
        CancellationSignal cancellationSignal = this.f21517b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException unused) {
            }
            this.f21517b = null;
        }
        p4.f fVar = this.f21518c;
        if (fVar != null) {
            try {
                fVar.a();
            } catch (NullPointerException unused2) {
            }
            this.f21518c = null;
        }
    }

    CancellationSignal b() {
        if (this.f21517b == null) {
            this.f21517b = this.f21516a.b();
        }
        return this.f21517b;
    }

    p4.f c() {
        if (this.f21518c == null) {
            this.f21518c = this.f21516a.a();
        }
        return this.f21518c;
    }
}
