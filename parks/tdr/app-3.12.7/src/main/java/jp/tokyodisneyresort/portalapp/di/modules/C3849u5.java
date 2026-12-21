package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenModule_ProvideCoroutineDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3849u5 implements p022b7.d<p283v8.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3715f5 f38319a;

    public C3849u5(C3715f5 c3715f5) {
        this.f38319a = c3715f5;
    }

    public static C3849u5 a(C3715f5 c3715f5) {
        return new C3849u5(c3715f5);
    }

    public static p283v8.d c(C3715f5 c3715f5) {
        return (p283v8.d) p022b7.g.e(c3715f5.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.d get() {
        return c(this.f38319a);
    }
}
