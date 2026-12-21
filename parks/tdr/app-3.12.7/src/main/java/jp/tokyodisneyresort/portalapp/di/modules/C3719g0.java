package jp.tokyodisneyresort.portalapp.di.modules;

import C8.C0756o;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideAsyncFilterDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3719g0 implements p022b7.d<p283v8.r<C0756o>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<FilterStoreWrapper> f38161a;

    public C3719g0(p139k7.b<FilterStoreWrapper> bVar) {
        this.f38161a = bVar;
    }

    public static C3719g0 a(p139k7.b<FilterStoreWrapper> bVar) {
        return new C3719g0(bVar);
    }

    public static p283v8.r<C0756o> c(FilterStoreWrapper filterStoreWrapper) {
        return (p283v8.r) p022b7.g.e(C3701e0.INSTANCE.b(filterStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<C0756o> get() {
        return c(this.f38161a.get());
    }
}
