package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule_ProvideFastPassScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3815q6 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3689c6 f38249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38250b;

    public C3815q6(C3689c6 c3689c6, p139k7.b<p283v8.d> bVar) {
        this.f38249a = c3689c6;
        this.f38250b = bVar;
    }

    public static C3815q6 a(C3689c6 c3689c6, p139k7.b<p283v8.d> bVar) {
        return new C3815q6(c3689c6, bVar);
    }

    public static androidx.p013lifecycle.I c(C3689c6 c3689c6, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3689c6.g(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38249a, this.f38250b.get());
    }
}
