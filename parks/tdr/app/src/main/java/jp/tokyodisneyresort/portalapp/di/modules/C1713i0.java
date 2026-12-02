package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideAsyncUserDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1713i0 implements p015f7.d<w8.q<D8.O>> {
    private final p042o7.b<UserStoreWrapper> a;

    public C1713i0(p042o7.b<UserStoreWrapper> bVar) {
        this.a = bVar;
    }

    public static C1713i0 a(p042o7.b<UserStoreWrapper> bVar) {
        return new C1713i0(bVar);
    }

    public static w8.q<D8.O> c(UserStoreWrapper userStoreWrapper) {
        return (w8.q) p015f7.g.e(C1677e0.INSTANCE.d(userStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.O> get() {
        return c(this.a.get());
    }
}
