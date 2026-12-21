package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideLocationStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3862w0 implements p022b7.d<LocationStoreWrapper> {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w0$a */
    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideLocationStoreWrapperFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C3862w0 f38341a = new C3862w0();
    }

    public static C3862w0 a() {
        return a.f38341a;
    }

    public static LocationStoreWrapper c() {
        return (LocationStoreWrapper) p022b7.g.e(C3701e0.INSTANCE.r());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationStoreWrapper get() {
        return c();
    }
}
