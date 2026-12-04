package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideLocationStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1829v0 implements p015f7.d<LocationStoreWrapper> {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v0$a */
    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideLocationStoreWrapperFactory.java */
    private static final class a {
        private static final C1829v0 a = new C1829v0();
    }

    public static C1829v0 a() {
        return a.a;
    }

    public static LocationStoreWrapper c() {
        return (LocationStoreWrapper) p015f7.g.e(C1677e0.INSTANCE.q());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationStoreWrapper get() {
        return c();
    }
}
