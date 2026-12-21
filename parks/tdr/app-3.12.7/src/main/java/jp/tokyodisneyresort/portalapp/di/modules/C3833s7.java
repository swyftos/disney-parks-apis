package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpotLightDetailScreenModule_ProvideSpotLightDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3833s7 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3816q7 f38291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38292b;

    public C3833s7(C3816q7 c3816q7, p139k7.b<p283v8.d> bVar) {
        this.f38291a = c3816q7;
        this.f38292b = bVar;
    }

    public static C3833s7 a(C3816q7 c3816q7, p139k7.b<p283v8.d> bVar) {
        return new C3833s7(c3816q7, bVar);
    }

    public static androidx.p013lifecycle.I c(C3816q7 c3816q7, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3816q7.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38291a, this.f38292b.get());
    }
}
