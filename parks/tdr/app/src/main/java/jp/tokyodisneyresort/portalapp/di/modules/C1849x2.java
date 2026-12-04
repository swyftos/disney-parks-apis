package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ListModeStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListModeModule_ProvideListModeStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1849x2 implements p015f7.d<ListModeStoreWrapper> {
    private final C1822u2 a;

    public C1849x2(C1822u2 c1822u2) {
        this.a = c1822u2;
    }

    public static C1849x2 a(C1822u2 c1822u2) {
        return new C1849x2(c1822u2);
    }

    public static ListModeStoreWrapper c(C1822u2 c1822u2) {
        return (ListModeStoreWrapper) p015f7.g.e(c1822u2.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ListModeStoreWrapper get() {
        return c(this.a);
    }
}
