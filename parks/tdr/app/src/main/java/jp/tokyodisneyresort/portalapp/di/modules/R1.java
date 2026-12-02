package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassDetailScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassDetailScreenModule_ProvideAsyncFastPassDetailScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class R1 implements p015f7.d<w8.q<D8.i>> {
    private final Q1 a;
    private final p042o7.b<FastPassDetailScreenStoreWrapper> b;

    public R1(Q1 q1, p042o7.b<FastPassDetailScreenStoreWrapper> bVar) {
        this.a = q1;
        this.b = bVar;
    }

    public static R1 a(Q1 q1, p042o7.b<FastPassDetailScreenStoreWrapper> bVar) {
        return new R1(q1, bVar);
    }

    public static w8.q<D8.i> c(Q1 q1, FastPassDetailScreenStoreWrapper fastPassDetailScreenStoreWrapper) {
        return (w8.q) p015f7.g.e(q1.a(fastPassDetailScreenStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.i> get() {
        return c(this.a, this.b.get());
    }
}
