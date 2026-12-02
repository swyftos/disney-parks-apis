package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassNonStandardDetailModule_ProvideAsyncFastPassNonStandardDetailScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z1 implements p015f7.d<w8.q<D8.m>> {
    private final Y1 a;
    private final p042o7.b<FastPassNonStandardDetailScreenStoreWrapper> b;

    public Z1(Y1 y1, p042o7.b<FastPassNonStandardDetailScreenStoreWrapper> bVar) {
        this.a = y1;
        this.b = bVar;
    }

    public static Z1 a(Y1 y1, p042o7.b<FastPassNonStandardDetailScreenStoreWrapper> bVar) {
        return new Z1(y1, bVar);
    }

    public static w8.q<D8.m> c(Y1 y1, FastPassNonStandardDetailScreenStoreWrapper fastPassNonStandardDetailScreenStoreWrapper) {
        return (w8.q) p015f7.g.e(y1.a(fastPassNonStandardDetailScreenStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.m> get() {
        return c(this.a, this.b.get());
    }
}
