package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PortalFirebaseMessagingModule_ProvidePortalFirebaseMessagingActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3697d5 implements p022b7.d<p296w8.N3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3679b5 f38139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<R7.l> f38140b;

    public C3697d5(C3679b5 c3679b5, p139k7.b<R7.l> bVar) {
        this.f38139a = c3679b5;
        this.f38140b = bVar;
    }

    public static C3697d5 a(C3679b5 c3679b5, p139k7.b<R7.l> bVar) {
        return new C3697d5(c3679b5, bVar);
    }

    public static p296w8.N3 c(C3679b5 c3679b5, R7.l lVar) {
        return (p296w8.N3) p022b7.g.e(c3679b5.b(lVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.N3 get() {
        return c(this.f38139a, this.f38140b.get());
    }
}
