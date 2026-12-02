package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: TpsTicketSelectModule_ProvideTicketSelectActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C7 implements p015f7.d<x8.H3> {
    private final B7 a;
    private final p042o7.b<p8.q> b;
    private final p042o7.b<q8.a> c;

    public C7(B7 b9, p042o7.b<p8.q> bVar, p042o7.b<q8.a> bVar2) {
        this.a = b9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C7 a(B7 b9, p042o7.b<p8.q> bVar, p042o7.b<q8.a> bVar2) {
        return new C7(b9, bVar, bVar2);
    }

    public static x8.H3 c(B7 b9, p8.q qVar, q8.a aVar) {
        return (x8.H3) p015f7.g.e(b9.a(qVar, aVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.H3 get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
