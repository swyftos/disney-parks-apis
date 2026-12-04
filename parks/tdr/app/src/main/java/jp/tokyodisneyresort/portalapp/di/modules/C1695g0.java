package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideAsyncFilterDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1695g0 implements p015f7.d<w8.q<D8.o>> {
    private final p042o7.b<FilterStoreWrapper> a;

    public C1695g0(p042o7.b<FilterStoreWrapper> bVar) {
        this.a = bVar;
    }

    public static C1695g0 a(p042o7.b<FilterStoreWrapper> bVar) {
        return new C1695g0(bVar);
    }

    public static w8.q<D8.o> c(FilterStoreWrapper filterStoreWrapper) {
        return (w8.q) p015f7.g.e(C1677e0.INSTANCE.b(filterStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.o> get() {
        return c(this.a.get());
    }
}
