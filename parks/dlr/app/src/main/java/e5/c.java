package e5;

import x4.i;

/* JADX INFO: loaded from: classes.dex */
public class c extends e5.a<e.a, e, b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i<b> f11336f = new i<>(10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final e5.a.AbstractC0147a<e.a, e, b> f11337g = new a();

    class a extends e5.a.AbstractC0147a<e.a, e, b> {
        a() {
        }

        @Override // e5.a.AbstractC0147a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e.a aVar, e eVar, int i6, b bVar) {
            if (i6 == 1) {
                aVar.b(eVar, bVar.f11338a, bVar.f11339b);
                return;
            }
            if (i6 == 2) {
                aVar.c(eVar, bVar.f11338a, bVar.f11339b);
                return;
            }
            if (i6 == 3) {
                aVar.d(eVar, bVar.f11338a, bVar.f11340c, bVar.f11339b);
            } else if (i6 != 4) {
                aVar.a(eVar);
            } else {
                aVar.e(eVar, bVar.f11338a, bVar.f11339b);
            }
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11340c;

        b() {
        }
    }

    public c() {
        super(f11337g);
    }

    private static b i(int i6, int i7, int i8) {
        b bVarAcquire = f11336f.acquire();
        if (bVarAcquire == null) {
            bVarAcquire = new b();
        }
        bVarAcquire.f11338a = i6;
        bVarAcquire.f11340c = i7;
        bVarAcquire.f11339b = i8;
        return bVarAcquire;
    }

    public synchronized void j(e eVar, int i6, b bVar) {
        super.c(eVar, i6, bVar);
        if (bVar != null) {
            f11336f.a(bVar);
        }
    }

    public void k(e eVar, int i6, int i7) {
        j(eVar, 1, i(i6, 0, i7));
    }

    public void l(e eVar, int i6, int i7) {
        j(eVar, 2, i(i6, 0, i7));
    }

    public void n(e eVar, int i6, int i7) {
        j(eVar, 4, i(i6, 0, i7));
    }
}
