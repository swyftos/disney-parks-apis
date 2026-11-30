package e5;

import x4.i;

/* JADX INFO: loaded from: classes.dex */
public class c extends e5.a<f.a, f, b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i<b> f11098a = new i<>(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e5.a.AbstractC0147a<f.a, f, b> f11099b = new a();

    class a extends e5.a.AbstractC0147a<f.a, f, b> {
        a() {
        }

        @Override // e5.a.AbstractC0147a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f.a aVar, f fVar, int i6, b bVar) {
            if (i6 == 1) {
                aVar.b(fVar, bVar.f11100a, bVar.f11101b);
                return;
            }
            if (i6 == 2) {
                aVar.c(fVar, bVar.f11100a, bVar.f11101b);
                return;
            }
            if (i6 == 3) {
                aVar.d(fVar, bVar.f11100a, bVar.f11102c, bVar.f11101b);
            } else if (i6 != 4) {
                aVar.a(fVar);
            } else {
                aVar.e(fVar, bVar.f11100a, bVar.f11101b);
            }
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11102c;

        b() {
        }
    }

    public c() {
        super(f11099b);
    }

    private static b m(int i6, int i7, int i8) {
        b bVarAcquire = f11098a.acquire();
        if (bVarAcquire == null) {
            bVarAcquire = new b();
        }
        bVarAcquire.f11100a = i6;
        bVarAcquire.f11102c = i7;
        bVarAcquire.f11101b = i8;
        return bVarAcquire;
    }

    public synchronized void n(f fVar, int i6, b bVar) {
        super.d(fVar, i6, bVar);
        if (bVar != null) {
            f11098a.a(bVar);
        }
    }

    public void o(f fVar, int i6, int i7) {
        n(fVar, 1, m(i6, 0, i7));
    }

    public void p(f fVar, int i6, int i7) {
        n(fVar, 2, m(i6, 0, i7));
    }

    public void r(f fVar, int i6, int i7) {
        n(fVar, 4, m(i6, 0, i7));
    }
}
