package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.y7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TicketDetailScreenModule_ProvideTicketDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3887y7 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3860v7 f38381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38382b;

    public C3887y7(C3860v7 c3860v7, p139k7.b<p283v8.d> bVar) {
        this.f38381a = c3860v7;
        this.f38382b = bVar;
    }

    public static C3887y7 a(C3860v7 c3860v7, p139k7.b<p283v8.d> bVar) {
        return new C3887y7(c3860v7, bVar);
    }

    public static androidx.p013lifecycle.I c(C3860v7 c3860v7, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3860v7.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38381a, this.f38382b.get());
    }
}
