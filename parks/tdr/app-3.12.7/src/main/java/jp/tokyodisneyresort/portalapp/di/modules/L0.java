package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: BrazeRoutingScreenModule_ProvideBrazeRoutingScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class L0 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J0 f37899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f37900b;

    public L0(J0 j10, p139k7.b<p283v8.d> bVar) {
        this.f37899a = j10;
        this.f37900b = bVar;
    }

    public static L0 a(J0 j10, p139k7.b<p283v8.d> bVar) {
        return new L0(j10, bVar);
    }

    public static androidx.p013lifecycle.I c(J0 j10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(j10.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f37899a, this.f37900b.get());
    }
}
