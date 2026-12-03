package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: AvatarSelectModule_ProvideAvatarSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E0 implements p015f7.d<x8.a> {
    private final D0 a;
    private final p042o7.b<L7.b> b;
    private final p042o7.b<t8.f> c;

    public E0(D0 d0, p042o7.b<L7.b> bVar, p042o7.b<t8.f> bVar2) {
        this.a = d0;
        this.b = bVar;
        this.c = bVar2;
    }

    public static E0 a(D0 d0, p042o7.b<L7.b> bVar, p042o7.b<t8.f> bVar2) {
        return new E0(d0, bVar, bVar2);
    }

    public static x8.a c(D0 d0, L7.b bVar, t8.f fVar) {
        return (x8.a) p015f7.g.e(d0.a(bVar, fVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.a get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
