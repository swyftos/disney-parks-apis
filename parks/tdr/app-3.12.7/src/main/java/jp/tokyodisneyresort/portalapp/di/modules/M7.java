package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: Tvc2WebViewScreenModule_ProvideTpsWebViewScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M7 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7 f37926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f37927b;

    public M7(L7 l10, p139k7.b<p283v8.d> bVar) {
        this.f37926a = l10;
        this.f37927b = bVar;
    }

    public static M7 a(L7 l10, p139k7.b<p283v8.d> bVar) {
        return new M7(l10, bVar);
    }

    public static androidx.p013lifecycle.I c(L7 l10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(l10.a(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f37926a, this.f37927b.get());
    }
}
