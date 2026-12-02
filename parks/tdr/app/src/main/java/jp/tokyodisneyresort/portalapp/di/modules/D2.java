package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MainMapStoreWrapper;

/* JADX INFO: compiled from: MainMapModule_ProvideAsyncMainMapDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class D2 implements p015f7.d<w8.q<D8.w>> {
    private final C2 a;
    private final p042o7.b<MainMapStoreWrapper> b;

    public D2(C2 c2, p042o7.b<MainMapStoreWrapper> bVar) {
        this.a = c2;
        this.b = bVar;
    }

    public static D2 a(C2 c2, p042o7.b<MainMapStoreWrapper> bVar) {
        return new D2(c2, bVar);
    }

    public static w8.q<D8.w> c(C2 c2, MainMapStoreWrapper mainMapStoreWrapper) {
        return (w8.q) p015f7.g.e(c2.a(mainMapStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.w> get() {
        return c(this.a, this.b.get());
    }
}
