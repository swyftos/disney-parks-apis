package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MessageDetailScreenModule_ProvideMessageDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z2 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X2 f38082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38083b;

    public Z2(X2 x10, p139k7.b<p283v8.d> bVar) {
        this.f38082a = x10;
        this.f38083b = bVar;
    }

    public static Z2 a(X2 x10, p139k7.b<p283v8.d> bVar) {
        return new Z2(x10, bVar);
    }

    public static androidx.p013lifecycle.I c(X2 x10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(x10.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38082a, this.f38083b.get());
    }
}
