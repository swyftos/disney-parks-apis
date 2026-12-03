package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ListModeStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListModeModule_ProvideAsyncListModeDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1831v2 implements p015f7.d<w8.q<D8.q>> {
    private final C1822u2 a;
    private final p042o7.b<ListModeStoreWrapper> b;

    public C1831v2(C1822u2 c1822u2, p042o7.b<ListModeStoreWrapper> bVar) {
        this.a = c1822u2;
        this.b = bVar;
    }

    public static C1831v2 a(C1822u2 c1822u2, p042o7.b<ListModeStoreWrapper> bVar) {
        return new C1831v2(c1822u2, bVar);
    }

    public static w8.q<D8.q> c(C1822u2 c1822u2, ListModeStoreWrapper listModeStoreWrapper) {
        return (w8.q) p015f7.g.e(c1822u2.a(listModeStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.q> get() {
        return c(this.a, this.b.get());
    }
}
