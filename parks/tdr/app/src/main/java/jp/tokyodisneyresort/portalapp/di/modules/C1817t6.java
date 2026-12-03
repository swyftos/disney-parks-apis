package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReservationDetailScreenModule_ProvideReservationDetailScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1817t6 implements p015f7.d<x8.z3> {
    private final C1799r6 a;
    private final p042o7.b<n8.e> b;
    private final p042o7.b<e8.n> c;

    public C1817t6(C1799r6 c1799r6, p042o7.b<n8.e> bVar, p042o7.b<e8.n> bVar2) {
        this.a = c1799r6;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1817t6 a(C1799r6 c1799r6, p042o7.b<n8.e> bVar, p042o7.b<e8.n> bVar2) {
        return new C1817t6(c1799r6, bVar, bVar2);
    }

    public static x8.z3 c(C1799r6 c1799r6, n8.e eVar, e8.n nVar) {
        return (x8.z3) p015f7.g.e(c1799r6.b(eVar, nVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.z3 get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
