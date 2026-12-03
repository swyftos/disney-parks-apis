package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PhotoMapScreenModule_ProvidePhotoMapScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F4 implements p015f7.d<x8.g3> {
    private final C4 a;
    private final p042o7.b<T7.f> b;
    private final p042o7.b<a8.c> c;
    private final p042o7.b<g8.f> d;

    public F4(C4 c4, p042o7.b<T7.f> bVar, p042o7.b<a8.c> bVar2, p042o7.b<g8.f> bVar3) {
        this.a = c4;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
    }

    public static F4 a(C4 c4, p042o7.b<T7.f> bVar, p042o7.b<a8.c> bVar2, p042o7.b<g8.f> bVar3) {
        return new F4(c4, bVar, bVar2, bVar3);
    }

    public static x8.g3 c(C4 c4, T7.f fVar, a8.c cVar, g8.f fVar2) {
        return (x8.g3) p015f7.g.e(c4.a(fVar, cVar, fVar2));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.g3 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get());
    }
}
