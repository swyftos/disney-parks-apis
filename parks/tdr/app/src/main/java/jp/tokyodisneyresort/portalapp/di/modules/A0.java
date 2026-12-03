package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;

/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideUserStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A0 implements p015f7.d<UserStoreWrapper> {

    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideUserStoreWrapperFactory.java */
    private static final class a {
        private static final A0 a = new A0();
    }

    public static A0 a() {
        return a.a;
    }

    public static UserStoreWrapper c() {
        return (UserStoreWrapper) p015f7.g.e(C1677e0.INSTANCE.v());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UserStoreWrapper get() {
        return c();
    }
}
