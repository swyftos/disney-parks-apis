package jp.tokyodisneyresort.portalapp.di.modules;

import C8.MainMapScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.MainMapStoreWrapper;

/* JADX INFO: compiled from: MainMapModule_ProvideAsyncMainMapDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F2 implements p022b7.d<p283v8.r<MainMapScreen>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2 f37833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<MainMapStoreWrapper> f37834b;

    public F2(E2 e10, p139k7.b<MainMapStoreWrapper> bVar) {
        this.f37833a = e10;
        this.f37834b = bVar;
    }

    public static F2 a(E2 e10, p139k7.b<MainMapStoreWrapper> bVar) {
        return new F2(e10, bVar);
    }

    public static p283v8.r<MainMapScreen> c(E2 e10, MainMapStoreWrapper mainMapStoreWrapper) {
        return (p283v8.r) p022b7.g.e(e10.a(mainMapStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<MainMapScreen> get() {
        return c(this.f37833a, this.f37834b.get());
    }
}
