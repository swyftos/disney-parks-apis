package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DetailScreenModule_ProvideBaseDetailScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3666a1 implements p022b7.d<p296w8.D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y0 f38097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Q7.f> f38098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<G7.d> f38099c;

    public C3666a1(Y0 y10, p139k7.b<Q7.f> bVar, p139k7.b<G7.d> bVar2) {
        this.f38097a = y10;
        this.f38098b = bVar;
        this.f38099c = bVar2;
    }

    public static C3666a1 a(Y0 y10, p139k7.b<Q7.f> bVar, p139k7.b<G7.d> bVar2) {
        return new C3666a1(y10, bVar, bVar2);
    }

    public static p296w8.D c(Y0 y10, Q7.f fVar, G7.d dVar) {
        return (p296w8.D) p022b7.g.e(y10.b(fVar, dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.D get() {
        return c(this.f38097a, this.f38098b.get(), this.f38099c.get());
    }
}
