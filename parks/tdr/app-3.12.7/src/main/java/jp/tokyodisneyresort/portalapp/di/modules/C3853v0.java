package jp.tokyodisneyresort.portalapp.di.modules;

import C8.LocationState;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideLocationDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3853v0 implements p022b7.d<p283v8.r<LocationState>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<LocationStoreWrapper> f38326a;

    public C3853v0(p139k7.b<LocationStoreWrapper> bVar) {
        this.f38326a = bVar;
    }

    public static C3853v0 a(p139k7.b<LocationStoreWrapper> bVar) {
        return new C3853v0(bVar);
    }

    public static p283v8.r<LocationState> c(LocationStoreWrapper locationStoreWrapper) {
        return (p283v8.r) p022b7.g.e(C3701e0.INSTANCE.q(locationStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<LocationState> get() {
        return c(this.f38326a.get());
    }
}
