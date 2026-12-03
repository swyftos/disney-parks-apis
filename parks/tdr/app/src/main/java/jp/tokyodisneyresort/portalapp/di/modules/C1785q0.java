package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideFilterStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1785q0 implements p015f7.d<FilterStoreWrapper> {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q0$a */
    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideFilterStoreFactory.java */
    private static final class a {
        private static final C1785q0 a = new C1785q0();
    }

    public static C1785q0 a() {
        return a.a;
    }

    public static FilterStoreWrapper c() {
        return (FilterStoreWrapper) p015f7.g.e(C1677e0.INSTANCE.l());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FilterStoreWrapper get() {
        return c();
    }
}
