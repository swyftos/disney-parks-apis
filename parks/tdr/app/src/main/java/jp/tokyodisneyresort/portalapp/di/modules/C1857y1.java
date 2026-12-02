package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExperienceShareModule_ProvideExperienceShareScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1857y1 implements p015f7.d<x8.U> {
    private final C1821u1 a;
    private final p042o7.b<S7.b> b;
    private final p042o7.b<e8.n> c;
    private final p042o7.b<q8.a> d;

    public C1857y1(C1821u1 c1821u1, p042o7.b<S7.b> bVar, p042o7.b<e8.n> bVar2, p042o7.b<q8.a> bVar3) {
        this.a = c1821u1;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
    }

    public static C1857y1 a(C1821u1 c1821u1, p042o7.b<S7.b> bVar, p042o7.b<e8.n> bVar2, p042o7.b<q8.a> bVar3) {
        return new C1857y1(c1821u1, bVar, bVar2, bVar3);
    }

    public static x8.U c(C1821u1 c1821u1, S7.b bVar, e8.n nVar, q8.a aVar) {
        return (x8.U) p015f7.g.e(c1821u1.a(bVar, nVar, aVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.U get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get());
    }
}
