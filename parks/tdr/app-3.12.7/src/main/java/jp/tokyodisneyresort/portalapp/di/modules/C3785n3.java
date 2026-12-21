package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectScreenModule_ProvideMobileOrderTicketSelectScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3785n3 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3758k3 f38215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38216b;

    public C3785n3(C3758k3 c3758k3, p139k7.b<p283v8.d> bVar) {
        this.f38215a = c3758k3;
        this.f38216b = bVar;
    }

    public static C3785n3 a(C3758k3 c3758k3, p139k7.b<p283v8.d> bVar) {
        return new C3785n3(c3758k3, bVar);
    }

    public static androidx.p013lifecycle.I c(C3758k3 c3758k3, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3758k3.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38215a, this.f38216b.get());
    }
}
