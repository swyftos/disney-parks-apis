package p076f9;

import C8.PortalFirebaseMessagingScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.PortalFirebaseMessagingStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService;
import p283v8.r;
import p296w8.N3;

/* JADX INFO: compiled from: PortalFirebaseMessagingService_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a {
    public static void a(PortalFirebaseMessagingService portalFirebaseMessagingService, N3 n10) {
        portalFirebaseMessagingService.actionCreator = n10;
    }

    public static void b(PortalFirebaseMessagingService portalFirebaseMessagingService, r<PortalFirebaseMessagingScreen> rVar) {
        portalFirebaseMessagingService.asyncDispatcher = rVar;
    }

    public static void c(PortalFirebaseMessagingService portalFirebaseMessagingService, PortalFirebaseMessagingStoreWrapper portalFirebaseMessagingStoreWrapper) {
        portalFirebaseMessagingService.storeWrapper = portalFirebaseMessagingStoreWrapper;
    }
}
