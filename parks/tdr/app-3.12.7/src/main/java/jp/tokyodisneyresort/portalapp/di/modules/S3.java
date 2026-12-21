package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NewsDetailScreenModule_ProvideNewsDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class S3 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P3 f37993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f37994b;

    public S3(P3 p10, p139k7.b<p283v8.d> bVar) {
        this.f37993a = p10;
        this.f37994b = bVar;
    }

    public static S3 a(P3 p10, p139k7.b<p283v8.d> bVar) {
        return new S3(p10, bVar);
    }

    public static androidx.p013lifecycle.I c(P3 p10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(p10.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f37993a, this.f37994b.get());
    }
}
