package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MainMapStoreWrapper;

/* JADX INFO: compiled from: MainMapModule_ProvideMainMapScreenStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q2 implements p022b7.d<MainMapStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2 f37968a;

    public Q2(E2 e10) {
        this.f37968a = e10;
    }

    public static Q2 a(E2 e10) {
        return new Q2(e10);
    }

    public static MainMapStoreWrapper c(E2 e10) {
        return (MainMapStoreWrapper) p022b7.g.e(e10.l());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MainMapStoreWrapper get() {
        return c(this.f37968a);
    }
}
