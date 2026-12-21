package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;

/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideUserStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C0 implements p022b7.d<UserStoreWrapper> {

    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideUserStoreWrapperFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0 f37796a = new C0();
    }

    public static C0 a() {
        return a.f37796a;
    }

    public static UserStoreWrapper c() {
        return (UserStoreWrapper) p022b7.g.e(C3701e0.INSTANCE.x());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UserStoreWrapper get() {
        return c();
    }
}
