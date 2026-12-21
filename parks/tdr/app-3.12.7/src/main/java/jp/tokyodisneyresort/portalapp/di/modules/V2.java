package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvidePlayTabScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V2 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2 f38029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38030b;

    public V2(E2 e10, p139k7.b<p283v8.d> bVar) {
        this.f38029a = e10;
        this.f38030b = bVar;
    }

    public static V2 a(E2 e10, p139k7.b<p283v8.d> bVar) {
        return new V2(e10, bVar);
    }

    public static androidx.p013lifecycle.I c(E2 e10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(e10.q(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38029a, this.f38030b.get());
    }
}
