package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunderfulQRScanScreenModule_ProvideFunderfulQRScanScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3721g2 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3703e2 f38164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38165b;

    public C3721g2(C3703e2 c3703e2, p139k7.b<p283v8.d> bVar) {
        this.f38164a = c3703e2;
        this.f38165b = bVar;
    }

    public static C3721g2 a(C3703e2 c3703e2, p139k7.b<p283v8.d> bVar) {
        return new C3721g2(c3703e2, bVar);
    }

    public static androidx.p013lifecycle.I c(C3703e2 c3703e2, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3703e2.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38164a, this.f38165b.get());
    }
}
