package jp.tokyodisneyresort.portalapp.di.modules;

import C8.PortalFirebaseMessagingScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.PortalFirebaseMessagingStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PortalFirebaseMessagingModule_ProvideAsyncPortalFirebaseMessagingStoreDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3688c5 implements p022b7.d<p283v8.r<PortalFirebaseMessagingScreen>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3679b5 f38128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<PortalFirebaseMessagingStoreWrapper> f38129b;

    public C3688c5(C3679b5 c3679b5, p139k7.b<PortalFirebaseMessagingStoreWrapper> bVar) {
        this.f38128a = c3679b5;
        this.f38129b = bVar;
    }

    public static C3688c5 a(C3679b5 c3679b5, p139k7.b<PortalFirebaseMessagingStoreWrapper> bVar) {
        return new C3688c5(c3679b5, bVar);
    }

    public static p283v8.r<PortalFirebaseMessagingScreen> c(C3679b5 c3679b5, PortalFirebaseMessagingStoreWrapper portalFirebaseMessagingStoreWrapper) {
        return (p283v8.r) p022b7.g.e(c3679b5.a(portalFirebaseMessagingStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<PortalFirebaseMessagingScreen> get() {
        return c(this.f38128a, this.f38129b.get());
    }
}
