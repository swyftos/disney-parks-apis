package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideEatTabScreenDelegateFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J2 implements p015f7.d<q9.q> {
    private final C2 a;
    private final p042o7.b<q9.H> b;

    public J2(C2 c2, p042o7.b<q9.H> bVar) {
        this.a = c2;
        this.b = bVar;
    }

    public static J2 a(C2 c2, p042o7.b<q9.H> bVar) {
        return new J2(c2, bVar);
    }

    public static q9.q c(C2 c2, q9.H h) {
        return (q9.q) p015f7.g.e(c2.g(h));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q9.q get() {
        return c(this.a, this.b.get());
    }
}
