package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideOnlineCheckInScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1856y0 implements p015f7.d<x8.X2> {
    private final p042o7.b<e8.n> a;
    private final p042o7.b<u8.b> b;
    private final p042o7.b<S7.b> c;
    private final p042o7.b<p069w7.U> d;

    public C1856y0(p042o7.b<e8.n> bVar, p042o7.b<u8.b> bVar2, p042o7.b<S7.b> bVar3, p042o7.b<p069w7.U> bVar4) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
    }

    public static C1856y0 a(p042o7.b<e8.n> bVar, p042o7.b<u8.b> bVar2, p042o7.b<S7.b> bVar3, p042o7.b<p069w7.U> bVar4) {
        return new C1856y0(bVar, bVar2, bVar3, bVar4);
    }

    public static x8.X2 c(e8.n nVar, u8.b bVar, S7.b bVar2, p069w7.U u) {
        return (x8.X2) p015f7.g.e(C1677e0.INSTANCE.t(nVar, bVar, bVar2, u));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.X2 get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
