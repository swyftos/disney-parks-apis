package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: CreditInfoScreenModule_ProvideCreditInfoScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M0 implements p015f7.d<x8.w> {
    private final K0 a;
    private final p042o7.b<N7.a> b;

    public M0(K0 k0, p042o7.b<N7.a> bVar) {
        this.a = k0;
        this.b = bVar;
    }

    public static M0 a(K0 k0, p042o7.b<N7.a> bVar) {
        return new M0(k0, bVar);
    }

    public static x8.w c(K0 k0, N7.a aVar) {
        return (x8.w) p015f7.g.e(k0.b(aVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.w get() {
        return c(this.a, this.b.get());
    }
}
