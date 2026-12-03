package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PortalFirebaseMessagingStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PortalFirebaseMessagingModule_ProvideAsyncPortalFirebaseMessagingStoreDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1646a5 implements p015f7.d<w8.q<D8.I>> {
    private final Z4 a;
    private final p042o7.b<PortalFirebaseMessagingStoreWrapper> b;

    public C1646a5(Z4 z8, p042o7.b<PortalFirebaseMessagingStoreWrapper> bVar) {
        this.a = z8;
        this.b = bVar;
    }

    public static C1646a5 a(Z4 z8, p042o7.b<PortalFirebaseMessagingStoreWrapper> bVar) {
        return new C1646a5(z8, bVar);
    }

    public static w8.q<D8.I> c(Z4 z8, PortalFirebaseMessagingStoreWrapper portalFirebaseMessagingStoreWrapper) {
        return (w8.q) p015f7.g.e(z8.a(portalFirebaseMessagingStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.I> get() {
        return c(this.a, this.b.get());
    }
}
