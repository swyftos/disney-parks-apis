package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5615x1;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideLocationActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3844u0 implements p022b7.d<C5615x1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<p075f8.f> f38309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<X7.b> f38310b;

    public C3844u0(p139k7.b<p075f8.f> bVar, p139k7.b<X7.b> bVar2) {
        this.f38309a = bVar;
        this.f38310b = bVar2;
    }

    public static C3844u0 a(p139k7.b<p075f8.f> bVar, p139k7.b<X7.b> bVar2) {
        return new C3844u0(bVar, bVar2);
    }

    public static C5615x1 c(p075f8.f fVar, X7.b bVar) {
        return (C5615x1) p022b7.g.e(C3701e0.INSTANCE.p(fVar, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5615x1 get() {
        return c(this.f38309a.get(), this.f38310b.get());
    }
}
