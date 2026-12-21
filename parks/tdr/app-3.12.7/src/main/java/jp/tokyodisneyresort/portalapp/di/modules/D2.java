package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: LoginModule_ProvideLoginScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class D2 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A2 f37814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f37815b;

    public D2(A2 a10, p139k7.b<p283v8.d> bVar) {
        this.f37814a = a10;
        this.f37815b = bVar;
    }

    public static D2 a(A2 a10, p139k7.b<p283v8.d> bVar) {
        return new D2(a10, bVar);
    }

    public static androidx.p013lifecycle.I c(A2 a10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(a10.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f37814a, this.f37815b.get());
    }
}
