package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: ExperienceShareModule_ProvideExperienceShareScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3863w1 f37797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f37798b;

    public C1(C3863w1 c3863w1, p139k7.b<p283v8.d> bVar) {
        this.f37797a = c3863w1;
        this.f37798b = bVar;
    }

    public static C1 a(C3863w1 c3863w1, p139k7.b<p283v8.d> bVar) {
        return new C1(c3863w1, bVar);
    }

    public static androidx.p013lifecycle.I c(C3863w1 c3863w1, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3863w1.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f37797a, this.f37798b.get());
    }
}
