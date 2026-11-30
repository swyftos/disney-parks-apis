package com.disney.wdpro.park.analytics;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class r implements tk0.e<q> {
    private final tk0.j<com.disney.wdpro.park.tutorial.a> apptentiveSignInHandlerProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<l> feedbackConfigProvider;
    private final tk0.j<n> feedbackHandlerProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;

    private r(tk0.j<n> jVar, tk0.j<l> jVar2, tk0.j<com.disney.wdpro.park.tutorial.a> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        this.feedbackHandlerProvider = jVar;
        this.feedbackConfigProvider = jVar2;
        this.apptentiveSignInHandlerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.locationMonitorProvider = jVar5;
    }

    public static r a(tk0.j<n> jVar, tk0.j<l> jVar2, tk0.j<com.disney.wdpro.park.tutorial.a> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        return new r(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static q c(n nVar, l lVar, com.disney.wdpro.park.tutorial.a aVar, sk0.a<com.disney.wdpro.httpclient.authentication.f> aVar2, com.disney.wdpro.commons.monitor.l lVar2) {
        return new q(nVar, lVar, aVar, aVar2, lVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c((n) this.feedbackHandlerProvider.get(), (l) this.feedbackConfigProvider.get(), (com.disney.wdpro.park.tutorial.a) this.apptentiveSignInHandlerProvider.get(), tk0.d.c(this.authenticationManagerProvider), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
    }
}
