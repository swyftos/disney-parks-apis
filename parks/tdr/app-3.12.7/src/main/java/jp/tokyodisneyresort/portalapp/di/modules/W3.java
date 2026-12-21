package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NewsListScreenModule_ProvideNewsListScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class W3 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T3 f38044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38045b;

    public W3(T3 t10, p139k7.b<p283v8.d> bVar) {
        this.f38044a = t10;
        this.f38045b = bVar;
    }

    public static W3 a(T3 t10, p139k7.b<p283v8.d> bVar) {
        return new W3(t10, bVar);
    }

    public static androidx.p013lifecycle.I c(T3 t10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(t10.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38044a, this.f38045b.get());
    }
}
