package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule_ProvideContentTimeSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3761k6 implements p022b7.d<p322y8.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3689c6 f38201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p296w8.V3> f38202b;

    public C3761k6(C3689c6 c3689c6, p139k7.b<p296w8.V3> bVar) {
        this.f38201a = c3689c6;
        this.f38202b = bVar;
    }

    public static C3761k6 a(C3689c6 c3689c6, p139k7.b<p296w8.V3> bVar) {
        return new C3761k6(c3689c6, bVar);
    }

    public static p322y8.b c(C3689c6 c3689c6, p296w8.V3 v10) {
        return (p322y8.b) p022b7.g.e(c3689c6.a(v10));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p322y8.b get() {
        return c(this.f38201a, this.f38202b.get());
    }
}
