package com.disney.wdpro.park.monitor;

import com.disney.wdpro.dash.couchbase.t;
import com.disney.wdpro.park.adobe.q;

/* JADX INFO: loaded from: classes22.dex */
public final class m implements im0.b<ParkLibMessagingService> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<q> campaignHelperProvider;
    private final jm0.j<fm.c> firebaseDelegateProvider;
    private final jm0.j<com.disney.wdpro.park.adobe.j> firebaseTokenHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigProvider;
    private final jm0.j<t> performanceTrackingUtilProvider;
    private final jm0.j<l60.i> refUnifyMessagingConfigProvider;

    public static void a(ParkLibMessagingService parkLibMessagingService, vm.a aVar) {
        parkLibMessagingService.adobeNotificationTrackingHelper = aVar;
    }

    public static void b(ParkLibMessagingService parkLibMessagingService, com.disney.wdpro.analytics.k kVar) {
        parkLibMessagingService.analyticsHelper = kVar;
    }

    public static void c(ParkLibMessagingService parkLibMessagingService, q qVar) {
        parkLibMessagingService.campaignHelper = qVar;
    }

    public static void d(ParkLibMessagingService parkLibMessagingService, fm.c cVar) {
        parkLibMessagingService.firebaseDelegate = cVar;
    }

    public static void e(ParkLibMessagingService parkLibMessagingService, com.disney.wdpro.park.adobe.j jVar) {
        parkLibMessagingService.firebaseTokenHelper = jVar;
    }

    public static void f(ParkLibMessagingService parkLibMessagingService, com.disney.wdpro.commons.n nVar) {
        parkLibMessagingService.parkAppConfig = nVar;
    }

    public static void g(ParkLibMessagingService parkLibMessagingService, t tVar) {
        parkLibMessagingService.performanceTrackingUtil = tVar;
    }

    public static void h(ParkLibMessagingService parkLibMessagingService, l60.i iVar) {
        parkLibMessagingService.refUnifyMessagingConfig = iVar;
    }
}
