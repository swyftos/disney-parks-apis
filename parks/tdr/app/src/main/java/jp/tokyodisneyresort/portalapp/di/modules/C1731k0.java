package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.BaseFastPassStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideBaseFastPassStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1731k0 implements p015f7.d<BaseFastPassStoreWrapper> {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k0$a */
    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideBaseFastPassStoreFactory.java */
    private static final class a {
        private static final C1731k0 a = new C1731k0();
    }

    public static C1731k0 a() {
        return a.a;
    }

    public static BaseFastPassStoreWrapper c() {
        return (BaseFastPassStoreWrapper) p015f7.g.e(C1677e0.INSTANCE.f());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BaseFastPassStoreWrapper get() {
        return c();
    }
}
