package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideEatTabContentActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I2 implements p015f7.d<x8.E> {
    private final C2 a;
    private final p042o7.b<T7.f> b;
    private final p042o7.b<l8.b> c;

    public I2(C2 c2, p042o7.b<T7.f> bVar, p042o7.b<l8.b> bVar2) {
        this.a = c2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static I2 a(C2 c2, p042o7.b<T7.f> bVar, p042o7.b<l8.b> bVar2) {
        return new I2(c2, bVar, bVar2);
    }

    public static x8.E c(C2 c2, T7.f fVar, l8.b bVar) {
        return (x8.E) p015f7.g.e(c2.f(fVar, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.E get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
