package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvidePriorityPassScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O5 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E5 f37952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f37953b;

    public O5(E5 e10, p139k7.b<p283v8.d> bVar) {
        this.f37952a = e10;
        this.f37953b = bVar;
    }

    public static O5 a(E5 e10, p139k7.b<p283v8.d> bVar) {
        return new O5(e10, bVar);
    }

    public static androidx.p013lifecycle.I c(E5 e10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(e10.e(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f37952a, this.f37953b.get());
    }
}
