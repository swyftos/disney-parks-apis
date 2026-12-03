package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DetailScreenStoreWrapper;

/* JADX INFO: compiled from: DetailScreenModule_ProvideAsyncBaseDetailScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X0 implements p015f7.d<w8.q<D8.e>> {
    private final W0 a;
    private final p042o7.b<DetailScreenStoreWrapper> b;

    public X0(W0 w0, p042o7.b<DetailScreenStoreWrapper> bVar) {
        this.a = w0;
        this.b = bVar;
    }

    public static X0 a(W0 w0, p042o7.b<DetailScreenStoreWrapper> bVar) {
        return new X0(w0, bVar);
    }

    public static w8.q<D8.e> c(W0 w0, DetailScreenStoreWrapper detailScreenStoreWrapper) {
        return (w8.q) p015f7.g.e(w0.a(detailScreenStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.e> get() {
        return c(this.a, this.b.get());
    }
}
