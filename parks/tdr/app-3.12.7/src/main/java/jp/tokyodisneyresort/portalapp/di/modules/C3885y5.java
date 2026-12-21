package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenModule_ProvidePremierAccessScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3885y5 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3715f5 f38379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38380b;

    public C3885y5(C3715f5 c3715f5, p139k7.b<p283v8.d> bVar) {
        this.f38379a = c3715f5;
        this.f38380b = bVar;
    }

    public static C3885y5 a(C3715f5 c3715f5, p139k7.b<p283v8.d> bVar) {
        return new C3885y5(c3715f5, bVar);
    }

    public static androidx.p013lifecycle.I c(C3715f5 c3715f5, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3715f5.g(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38379a, this.f38380b.get());
    }
}
