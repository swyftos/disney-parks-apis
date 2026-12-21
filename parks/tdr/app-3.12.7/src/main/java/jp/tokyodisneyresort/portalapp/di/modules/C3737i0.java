package jp.tokyodisneyresort.portalapp.di.modules;

import C8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideAsyncUserDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3737i0 implements p022b7.d<p283v8.r<User>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<UserStoreWrapper> f38179a;

    public C3737i0(p139k7.b<UserStoreWrapper> bVar) {
        this.f38179a = bVar;
    }

    public static C3737i0 a(p139k7.b<UserStoreWrapper> bVar) {
        return new C3737i0(bVar);
    }

    public static p283v8.r<User> c(UserStoreWrapper userStoreWrapper) {
        return (p283v8.r) p022b7.g.e(C3701e0.INSTANCE.d(userStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<User> get() {
        return c(this.f38179a.get());
    }
}
