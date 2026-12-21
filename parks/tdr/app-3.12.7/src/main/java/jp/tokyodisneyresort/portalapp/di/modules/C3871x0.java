package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5584r3;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideNewsActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3871x0 implements p022b7.d<C5584r3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<p036c8.i> f38352a;

    public C3871x0(p139k7.b<p036c8.i> bVar) {
        this.f38352a = bVar;
    }

    public static C3871x0 a(p139k7.b<p036c8.i> bVar) {
        return new C3871x0(bVar);
    }

    public static C5584r3 c(p036c8.i iVar) {
        return (C5584r3) p022b7.g.e(C3701e0.INSTANCE.s(iVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5584r3 get() {
        return c(this.f38352a.get());
    }
}
