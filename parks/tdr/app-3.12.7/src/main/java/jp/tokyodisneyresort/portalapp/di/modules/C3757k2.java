package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FutureMultiAssignModule_ProvideFutureMultiAssignScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3757k2 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3730h2 f38199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38200b;

    public C3757k2(C3730h2 c3730h2, p139k7.b<p283v8.d> bVar) {
        this.f38199a = c3730h2;
        this.f38200b = bVar;
    }

    public static C3757k2 a(C3730h2 c3730h2, p139k7.b<p283v8.d> bVar) {
        return new C3757k2(c3730h2, bVar);
    }

    public static androidx.p013lifecycle.I c(C3730h2 c3730h2, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3730h2.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38199a, this.f38200b.get());
    }
}
