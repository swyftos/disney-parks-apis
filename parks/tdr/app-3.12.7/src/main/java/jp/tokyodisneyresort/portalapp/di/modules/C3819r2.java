package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GoodsBarcodeScanScreenModule_ProvideGoodsBarcodeScanScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3819r2 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3793o2 f38253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38254b;

    public C3819r2(C3793o2 c3793o2, p139k7.b<p283v8.d> bVar) {
        this.f38253a = c3793o2;
        this.f38254b = bVar;
    }

    public static C3819r2 a(C3793o2 c3793o2, p139k7.b<p283v8.d> bVar) {
        return new C3819r2(c3793o2, bVar);
    }

    public static androidx.p013lifecycle.I c(C3793o2 c3793o2, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3793o2.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38253a, this.f38254b.get());
    }
}
