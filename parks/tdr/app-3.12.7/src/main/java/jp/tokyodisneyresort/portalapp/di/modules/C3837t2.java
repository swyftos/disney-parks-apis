package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdModule_ProvideJoinGroupIdActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3837t2 implements p022b7.d<p296w8.M0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3828s2 f38301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<P7.b> f38302b;

    public C3837t2(C3828s2 c3828s2, p139k7.b<P7.b> bVar) {
        this.f38301a = c3828s2;
        this.f38302b = bVar;
    }

    public static C3837t2 a(C3828s2 c3828s2, p139k7.b<P7.b> bVar) {
        return new C3837t2(c3828s2, bVar);
    }

    public static p296w8.M0 c(C3828s2 c3828s2, P7.b bVar) {
        return (p296w8.M0) p022b7.g.e(c3828s2.a(bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.M0 get() {
        return c(this.f38301a, this.f38302b.get());
    }
}
