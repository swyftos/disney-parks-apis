package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PremierAccessTimeSelectScreenModule_ProvideContentTimeSelectStoreFactoryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C5 implements p022b7.d<D8.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B5 f37808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f37809b;

    public C5(B5 b10, p139k7.b<p283v8.d> bVar) {
        this.f37808a = b10;
        this.f37809b = bVar;
    }

    public static C5 a(B5 b10, p139k7.b<p283v8.d> bVar) {
        return new C5(b10, bVar);
    }

    public static D8.b c(B5 b10, p283v8.d dVar) {
        return (D8.b) p022b7.g.e(b10.a(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public D8.b get() {
        return c(this.f37808a, this.f37809b.get());
    }
}
