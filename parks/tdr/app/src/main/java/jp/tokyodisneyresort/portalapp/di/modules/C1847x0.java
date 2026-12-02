package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideNewsStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1847x0 implements p015f7.d<NewsStoreWrapper> {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x0$a */
    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideNewsStoreFactory.java */
    private static final class a {
        private static final C1847x0 a = new C1847x0();
    }

    public static C1847x0 a() {
        return a.a;
    }

    public static NewsStoreWrapper c() {
        return (NewsStoreWrapper) p015f7.g.e(C1677e0.INSTANCE.s());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NewsStoreWrapper get() {
        return c();
    }
}
