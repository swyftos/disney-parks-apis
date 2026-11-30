package com.disney.wdpro.park.monitor;

import com.disney.wdpro.dash.couchbase.t;
import com.disney.wdpro.park.adobe.q;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class m implements sk0.b<ParkLibMessagingService> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<q> campaignHelperProvider;
    private final tk0.j<ml.c> firebaseDelegateProvider;
    private final tk0.j<com.disney.wdpro.park.adobe.j> firebaseTokenHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigProvider;
    private final tk0.j<t> performanceTrackingUtilProvider;
    private final tk0.j<z50.i> refUnifyMessagingConfigProvider;

    public static void a(ParkLibMessagingService parkLibMessagingService, cm.a aVar) {
        parkLibMessagingService.adobeNotificationTrackingHelper = aVar;
    }

    public static void b(ParkLibMessagingService parkLibMessagingService, com.disney.wdpro.analytics.k kVar) {
        parkLibMessagingService.analyticsHelper = kVar;
    }

    public static void c(ParkLibMessagingService parkLibMessagingService, q qVar) {
        parkLibMessagingService.campaignHelper = qVar;
    }

    public static void d(ParkLibMessagingService parkLibMessagingService, ml.c cVar) {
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

    public static void h(ParkLibMessagingService parkLibMessagingService, z50.i iVar) {
        parkLibMessagingService.refUnifyMessagingConfig = iVar;
    }
}
