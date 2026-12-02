package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassCancelScreenModule_ProvideAsyncFastPassCancelScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class N1 implements p015f7.d<w8.q<D8.g>> {
    private final M1 a;
    private final p042o7.b<FastPassCancelScreenStoreWrapper> b;

    public N1(M1 m1, p042o7.b<FastPassCancelScreenStoreWrapper> bVar) {
        this.a = m1;
        this.b = bVar;
    }

    public static N1 a(M1 m1, p042o7.b<FastPassCancelScreenStoreWrapper> bVar) {
        return new N1(m1, bVar);
    }

    public static w8.q<D8.g> c(M1 m1, FastPassCancelScreenStoreWrapper fastPassCancelScreenStoreWrapper) {
        return (w8.q) p015f7.g.e(m1.a(fastPassCancelScreenStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.g> get() {
        return c(this.a, this.b.get());
    }
}
