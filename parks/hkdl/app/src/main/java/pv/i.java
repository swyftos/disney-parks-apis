package pv;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i implements dl0.e<h> {
    private final dl0.j<a30.a> apptentiveSignInHandlerProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<rv.b> brazeCustomEventsProvider;
    private final dl0.j<com.disney.wdpro.park.analytics.l> feedbackConfigProvider;
    private final dl0.j<com.disney.wdpro.park.analytics.n> feedbackHandlerProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;

    private i(dl0.j<com.disney.wdpro.park.analytics.n> jVar, dl0.j<com.disney.wdpro.park.analytics.l> jVar2, dl0.j<a30.a> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<com.disney.wdpro.commons.monitor.l> jVar5, dl0.j<rv.b> jVar6) {
        this.feedbackHandlerProvider = jVar;
        this.feedbackConfigProvider = jVar2;
        this.apptentiveSignInHandlerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.locationMonitorProvider = jVar5;
        this.brazeCustomEventsProvider = jVar6;
    }

    public static i a(dl0.j<com.disney.wdpro.park.analytics.n> jVar, dl0.j<com.disney.wdpro.park.analytics.l> jVar2, dl0.j<a30.a> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<com.disney.wdpro.commons.monitor.l> jVar5, dl0.j<rv.b> jVar6) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static h c(com.disney.wdpro.park.analytics.n nVar, com.disney.wdpro.park.analytics.l lVar, a30.a aVar, bl0.a<AuthenticationManager> aVar2, com.disney.wdpro.commons.monitor.l lVar2, rv.b bVar) {
        return new h(nVar, lVar, aVar, aVar2, lVar2, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((com.disney.wdpro.park.analytics.n) this.feedbackHandlerProvider.get(), (com.disney.wdpro.park.analytics.l) this.feedbackConfigProvider.get(), (a30.a) this.apptentiveSignInHandlerProvider.get(), dl0.d.b(this.authenticationManagerProvider), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (rv.b) this.brazeCustomEventsProvider.get());
    }
}
