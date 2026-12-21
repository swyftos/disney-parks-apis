package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OnlineCheckInScreenModule_ProvideOnlineCheckInScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3821r4 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3714f4 f38257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38258b;

    public C3821r4(C3714f4 c3714f4, p139k7.b<p283v8.d> bVar) {
        this.f38257a = c3714f4;
        this.f38258b = bVar;
    }

    public static C3821r4 a(C3714f4 c3714f4, p139k7.b<p283v8.d> bVar) {
        return new C3821r4(c3714f4, bVar);
    }

    public static androidx.p013lifecycle.I c(C3714f4 c3714f4, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3714f4.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38257a, this.f38258b.get());
    }
}
