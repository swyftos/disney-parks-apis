package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PurchaseHistoryModule_ProvidePurchaseHistoryViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T5 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R5 f38007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38008b;

    public T5(R5 r10, p139k7.b<p283v8.d> bVar) {
        this.f38007a = r10;
        this.f38008b = bVar;
    }

    public static T5 a(R5 r10, p139k7.b<p283v8.d> bVar) {
        return new T5(r10, bVar);
    }

    public static androidx.p013lifecycle.I c(R5 r10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(r10.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38007a, this.f38008b.get());
    }
}
