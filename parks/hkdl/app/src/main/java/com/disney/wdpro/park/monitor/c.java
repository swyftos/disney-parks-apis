package com.disney.wdpro.park.monitor;

import a10.g;
import a10.n;
import ep.v;
import n60.f;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c implements bl0.b<ParkLibMessagingService> {
    public static void a(ParkLibMessagingService parkLibMessagingService, ko.a aVar) {
        parkLibMessagingService.adobeNotificationTrackingHelper = aVar;
    }

    public static void b(ParkLibMessagingService parkLibMessagingService, j jVar) {
        parkLibMessagingService.analyticsHelper = jVar;
    }

    public static void c(ParkLibMessagingService parkLibMessagingService, n nVar) {
        parkLibMessagingService.campaignHelper = nVar;
    }

    public static void d(ParkLibMessagingService parkLibMessagingService, xm.a aVar) {
        parkLibMessagingService.firebaseDelegate = aVar;
    }

    public static void e(ParkLibMessagingService parkLibMessagingService, g gVar) {
        parkLibMessagingService.firebaseTokenHelper = gVar;
    }

    public static void f(ParkLibMessagingService parkLibMessagingService, com.disney.wdpro.commons.n nVar) {
        parkLibMessagingService.parkAppConfig = nVar;
    }

    public static void g(ParkLibMessagingService parkLibMessagingService, v vVar) {
        parkLibMessagingService.performanceTrackingUtil = vVar;
    }

    public static void h(ParkLibMessagingService parkLibMessagingService, f fVar) {
        parkLibMessagingService.refUnifyMessagingConfig = fVar;
    }
}
