package w00;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class y1 implements dl0.e<m10.i> {
    private final dl0.j<AuthenticationManager> authMgrProvider;
    private final dl0.j<bp.e> commonLocationUtilsProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<m10.k> dashboardSourcesProvider;
    private final dl0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<uo.a> localeMgrProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final dl0.j<com.disney.wdpro.commons.k> mapConfigurationProvider;
    private final k1 module;

    private y1(k1 k1Var, dl0.j<Context> jVar, dl0.j<uo.a> jVar2, dl0.j<com.disney.wdpro.commons.monitor.l> jVar3, dl0.j<com.disney.wdpro.commons.k> jVar4, dl0.j<AuthenticationManager> jVar5, dl0.j<LiveConfigurations> jVar6, dl0.j<kotlinx.coroutines.l0> jVar7, dl0.j<bp.e> jVar8, dl0.j<m10.k> jVar9) {
        this.module = k1Var;
        this.contextProvider = jVar;
        this.localeMgrProvider = jVar2;
        this.locationMonitorProvider = jVar3;
        this.mapConfigurationProvider = jVar4;
        this.authMgrProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
        this.ioDispatcherProvider = jVar7;
        this.commonLocationUtilsProvider = jVar8;
        this.dashboardSourcesProvider = jVar9;
    }

    public static y1 a(k1 k1Var, dl0.j<Context> jVar, dl0.j<uo.a> jVar2, dl0.j<com.disney.wdpro.commons.monitor.l> jVar3, dl0.j<com.disney.wdpro.commons.k> jVar4, dl0.j<AuthenticationManager> jVar5, dl0.j<LiveConfigurations> jVar6, dl0.j<kotlinx.coroutines.l0> jVar7, dl0.j<bp.e> jVar8, dl0.j<m10.k> jVar9) {
        return new y1(k1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static m10.i c(k1 k1Var, Context context, uo.a aVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar, AuthenticationManager authenticationManager, LiveConfigurations liveConfigurations, kotlinx.coroutines.l0 l0Var, bp.e eVar, m10.k kVar2) {
        return (m10.i) dl0.i.e(k1Var.M(context, aVar, lVar, kVar, authenticationManager, liveConfigurations, l0Var, eVar, kVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m10.i get() {
        return c(this.module, (Context) this.contextProvider.get(), (uo.a) this.localeMgrProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.commons.k) this.mapConfigurationProvider.get(), (AuthenticationManager) this.authMgrProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get(), (bp.e) this.commonLocationUtilsProvider.get(), (m10.k) this.dashboardSourcesProvider.get());
    }
}
