package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassInfoScreenModule_ProvideAsyncFastPassInfoScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class V1 implements p015f7.d<w8.q<D8.k>> {
    private final U1 a;
    private final p042o7.b<FastPassInfoScreenStoreWrapper> b;

    public V1(U1 u1, p042o7.b<FastPassInfoScreenStoreWrapper> bVar) {
        this.a = u1;
        this.b = bVar;
    }

    public static V1 a(U1 u1, p042o7.b<FastPassInfoScreenStoreWrapper> bVar) {
        return new V1(u1, bVar);
    }

    public static w8.q<D8.k> c(U1 u1, FastPassInfoScreenStoreWrapper fastPassInfoScreenStoreWrapper) {
        return (w8.q) p015f7.g.e(u1.a(fastPassInfoScreenStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.k> get() {
        return c(this.a, this.b.get());
    }
}
