package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: DetailMapScreenModule_ProvideDetailMapScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class X0 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U0 f38052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38053b;

    public X0(U0 u10, p139k7.b<p283v8.d> bVar) {
        this.f38052a = u10;
        this.f38053b = bVar;
    }

    public static X0 a(U0 u10, p139k7.b<p283v8.d> bVar) {
        return new X0(u10, bVar);
    }

    public static androidx.p013lifecycle.I c(U0 u10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(u10.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38052a, this.f38053b.get());
    }
}
