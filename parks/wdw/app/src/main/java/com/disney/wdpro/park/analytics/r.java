package com.disney.wdpro.park.analytics;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class r implements jm0.e<q> {
    private final jm0.j<com.disney.wdpro.park.tutorial.a> apptentiveSignInHandlerProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<l> feedbackConfigProvider;
    private final jm0.j<n> feedbackHandlerProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;

    private r(jm0.j<n> jVar, jm0.j<l> jVar2, jm0.j<com.disney.wdpro.park.tutorial.a> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        this.feedbackHandlerProvider = jVar;
        this.feedbackConfigProvider = jVar2;
        this.apptentiveSignInHandlerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.locationMonitorProvider = jVar5;
    }

    public static r a(jm0.j<n> jVar, jm0.j<l> jVar2, jm0.j<com.disney.wdpro.park.tutorial.a> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        return new r(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static q c(n nVar, l lVar, com.disney.wdpro.park.tutorial.a aVar, im0.a<AuthenticationManager> aVar2, com.disney.wdpro.commons.monitor.l lVar2) {
        return new q(nVar, lVar, aVar, aVar2, lVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c((n) this.feedbackHandlerProvider.get(), (l) this.feedbackConfigProvider.get(), (com.disney.wdpro.park.tutorial.a) this.apptentiveSignInHandlerProvider.get(), jm0.d.c(this.authenticationManagerProvider), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
    }
}
