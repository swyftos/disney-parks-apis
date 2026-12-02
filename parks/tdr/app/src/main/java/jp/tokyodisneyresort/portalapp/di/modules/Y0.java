package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: DetailScreenModule_ProvideBaseDetailScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Y0 implements p015f7.d<x8.D> {
    private final W0 a;
    private final p042o7.b<T7.f> b;
    private final p042o7.b<J7.c> c;

    public Y0(W0 w0, p042o7.b<T7.f> bVar, p042o7.b<J7.c> bVar2) {
        this.a = w0;
        this.b = bVar;
        this.c = bVar2;
    }

    public static Y0 a(W0 w0, p042o7.b<T7.f> bVar, p042o7.b<J7.c> bVar2) {
        return new Y0(w0, bVar, bVar2);
    }

    public static x8.D c(W0 w0, T7.f fVar, J7.c cVar) {
        return (x8.D) p015f7.g.e(w0.b(fVar, cVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.D get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
