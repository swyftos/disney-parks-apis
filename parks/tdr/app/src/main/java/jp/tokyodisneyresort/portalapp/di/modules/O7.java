package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: UseDateSelectScreenModule_ProvideUseDateSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O7 implements p015f7.d<x8.P3> {
    private final N7 a;
    private final p042o7.b<p8.q> b;
    private final p042o7.b<n8.e> c;
    private final p042o7.b<J7.c> d;

    public O7(N7 n9, p042o7.b<p8.q> bVar, p042o7.b<n8.e> bVar2, p042o7.b<J7.c> bVar3) {
        this.a = n9;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
    }

    public static O7 a(N7 n9, p042o7.b<p8.q> bVar, p042o7.b<n8.e> bVar2, p042o7.b<J7.c> bVar3) {
        return new O7(n9, bVar, bVar2, bVar3);
    }

    public static x8.P3 c(N7 n9, p8.q qVar, n8.e eVar, J7.c cVar) {
        return (x8.P3) p015f7.g.e(n9.a(qVar, eVar, cVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.P3 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get());
    }
}
