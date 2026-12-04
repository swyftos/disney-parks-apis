package p017g9;

import D8.PortalFirebaseMessagingScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.PortalFirebaseMessagingStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService;
import p066w8.q;
import p070x8.C1797n3;

/* JADX INFO: compiled from: PortalFirebaseMessagingService_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a {
    public static void a(PortalFirebaseMessagingService portalFirebaseMessagingService, C1797n3 c1797n3) {
        portalFirebaseMessagingService.actionCreator = c1797n3;
    }

    public static void b(PortalFirebaseMessagingService portalFirebaseMessagingService, q<PortalFirebaseMessagingScreen> qVar) {
        portalFirebaseMessagingService.asyncDispatcher = qVar;
    }

    public static void c(PortalFirebaseMessagingService portalFirebaseMessagingService, PortalFirebaseMessagingStoreWrapper portalFirebaseMessagingStoreWrapper) {
        portalFirebaseMessagingService.storeWrapper = portalFirebaseMessagingStoreWrapper;
    }
}
