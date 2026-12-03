package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideLocationDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1820u0 implements p015f7.d<w8.q<D8.u>> {
    private final p042o7.b<LocationStoreWrapper> a;

    public C1820u0(p042o7.b<LocationStoreWrapper> bVar) {
        this.a = bVar;
    }

    public static C1820u0 a(p042o7.b<LocationStoreWrapper> bVar) {
        return new C1820u0(bVar);
    }

    public static w8.q<D8.u> c(LocationStoreWrapper locationStoreWrapper) {
        return (w8.q) p015f7.g.e(C1677e0.INSTANCE.p(locationStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.u> get() {
        return c(this.a.get());
    }
}
