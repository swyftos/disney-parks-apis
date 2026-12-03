package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideBuyTabScreenDelegateFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F2 implements p015f7.d<p9.u> {
    private final C2 a;
    private final p042o7.b<p9.F> b;

    public F2(C2 c2, p042o7.b<p9.F> bVar) {
        this.a = c2;
        this.b = bVar;
    }

    public static F2 a(C2 c2, p042o7.b<p9.F> bVar) {
        return new F2(c2, bVar);
    }

    public static p9.u c(C2 c2, p9.F f) {
        return (p9.u) p015f7.g.e(c2.c(f));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p9.u get() {
        return c(this.a, this.b.get());
    }
}
