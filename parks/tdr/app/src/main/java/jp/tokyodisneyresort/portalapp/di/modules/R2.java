package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvidePlayTabScreenDelegateFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class R2 implements p015f7.d<v9.q> {
    private final C2 a;
    private final p042o7.b<v9.A> b;

    public R2(C2 c2, p042o7.b<v9.A> bVar) {
        this.a = c2;
        this.b = bVar;
    }

    public static R2 a(C2 c2, p042o7.b<v9.A> bVar) {
        return new R2(c2, bVar);
    }

    public static v9.q c(C2 c2, v9.A a) {
        return (v9.q) p015f7.g.e(c2.o(a));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v9.q get() {
        return c(this.a, this.b.get());
    }
}
