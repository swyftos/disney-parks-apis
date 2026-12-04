package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PushLoadingScreenModule_ProvidePushLoadingScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T5 implements p015f7.d<x8.t3> {
    private final S5 a;
    private final p042o7.b<Z7.e> b;
    private final p042o7.b<e8.n> c;

    public T5(S5 s9, p042o7.b<Z7.e> bVar, p042o7.b<e8.n> bVar2) {
        this.a = s9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static T5 a(S5 s9, p042o7.b<Z7.e> bVar, p042o7.b<e8.n> bVar2) {
        return new T5(s9, bVar, bVar2);
    }

    public static x8.t3 c(S5 s9, Z7.e eVar, e8.n nVar) {
        return (x8.t3) p015f7.g.e(s9.a(eVar, nVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.t3 get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
