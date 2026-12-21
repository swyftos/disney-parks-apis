package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PortalFirebaseMessagingStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PortalFirebaseMessagingModule_ProvidePortalFirebaseMessagingStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3706e5 implements p022b7.d<PortalFirebaseMessagingStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3679b5 f38150a;

    public C3706e5(C3679b5 c3679b5) {
        this.f38150a = c3679b5;
    }

    public static C3706e5 a(C3679b5 c3679b5) {
        return new C3706e5(c3679b5);
    }

    public static PortalFirebaseMessagingStoreWrapper c(C3679b5 c3679b5) {
        return (PortalFirebaseMessagingStoreWrapper) p022b7.g.e(c3679b5.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PortalFirebaseMessagingStoreWrapper get() {
        return c(this.f38150a);
    }
}
