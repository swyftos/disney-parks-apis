package e20;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import w00.r6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class i implements dl0.e<h> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.f> dashboardRepositoryProvider;
    private final dl0.j<s10.a> healthCheckApiClientProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final dl0.j<com.disney.wdpro.commons.k> mapConfigurationProvider;
    private final dl0.j<com.google.common.base.m<r6>> resortProvider;

    private i(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.monitor.l> jVar2, dl0.j<com.disney.wdpro.commons.k> jVar3, dl0.j<js.f> jVar4, dl0.j<AuthenticationManager> jVar5, dl0.j<com.google.common.base.m<r6>> jVar6, dl0.j<s10.a> jVar7) {
        this.contextProvider = jVar;
        this.locationMonitorProvider = jVar2;
        this.mapConfigurationProvider = jVar3;
        this.dashboardRepositoryProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.resortProvider = jVar6;
        this.healthCheckApiClientProvider = jVar7;
    }

    public static i a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.monitor.l> jVar2, dl0.j<com.disney.wdpro.commons.k> jVar3, dl0.j<js.f> jVar4, dl0.j<AuthenticationManager> jVar5, dl0.j<com.google.common.base.m<r6>> jVar6, dl0.j<s10.a> jVar7) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static h c(Context context, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar, js.f fVar, AuthenticationManager authenticationManager, com.google.common.base.m<r6> mVar, s10.a aVar) {
        return new h(context, lVar, kVar, fVar, authenticationManager, mVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.commons.k) this.mapConfigurationProvider.get(), (js.f) this.dashboardRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.google.common.base.m) this.resortProvider.get(), (s10.a) this.healthCheckApiClientProvider.get());
    }
}
