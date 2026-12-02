package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PortalFirebaseMessagingStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PortalFirebaseMessagingModule_ProvidePortalFirebaseMessagingStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1664c5 implements p015f7.d<PortalFirebaseMessagingStoreWrapper> {
    private final Z4 a;

    public C1664c5(Z4 z8) {
        this.a = z8;
    }

    public static C1664c5 a(Z4 z8) {
        return new C1664c5(z8);
    }

    public static PortalFirebaseMessagingStoreWrapper c(Z4 z8) {
        return (PortalFirebaseMessagingStoreWrapper) p015f7.g.e(z8.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PortalFirebaseMessagingStoreWrapper get() {
        return c(this.a);
    }
}
