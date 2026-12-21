package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderModule_ProvideMobileOrderScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3749j3 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3722g3 f38193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38194b;

    public C3749j3(C3722g3 c3722g3, p139k7.b<p283v8.d> bVar) {
        this.f38193a = c3722g3;
        this.f38194b = bVar;
    }

    public static C3749j3 a(C3722g3 c3722g3, p139k7.b<p283v8.d> bVar) {
        return new C3749j3(c3722g3, bVar);
    }

    public static androidx.p013lifecycle.I c(C3722g3 c3722g3, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3722g3.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38193a, this.f38194b.get());
    }
}
