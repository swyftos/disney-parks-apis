package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: TicketQRScanScreenModule_ProvideTicketQRScanScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C7 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3896z7 f37810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f37811b;

    public C7(C3896z7 c3896z7, p139k7.b<p283v8.d> bVar) {
        this.f37810a = c3896z7;
        this.f37811b = bVar;
    }

    public static C7 a(C3896z7 c3896z7, p139k7.b<p283v8.d> bVar) {
        return new C7(c3896z7, bVar);
    }

    public static androidx.p013lifecycle.I c(C3896z7 c3896z7, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3896z7.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f37810a, this.f37811b.get());
    }
}
