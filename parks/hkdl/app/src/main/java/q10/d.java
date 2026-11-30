package q10;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.k;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.analytics.i;
import dl0.j;
import qm.n;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d implements dl0.e<c> {
    private final j<i> appInstanceIdProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<bp.e> commonsLocationUtilsProvider;
    private final j<n> crashHelperProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<l> locationMonitorProvider;
    private final j<k> mapConfigurationProvider;
    private final j<u> parkLibSecretConfigProvider;
    private final j<v> reachabilityMonitorProvider;

    private d(j<n> jVar, j<i> jVar2, j<v> jVar3, j<LiveConfigurations> jVar4, j<AuthenticationManager> jVar5, j<u> jVar6, j<l> jVar7, j<k> jVar8, j<bp.e> jVar9) {
        this.crashHelperProvider = jVar;
        this.appInstanceIdProvider = jVar2;
        this.reachabilityMonitorProvider = jVar3;
        this.liveConfigurationsProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.parkLibSecretConfigProvider = jVar6;
        this.locationMonitorProvider = jVar7;
        this.mapConfigurationProvider = jVar8;
        this.commonsLocationUtilsProvider = jVar9;
    }

    public static d a(j<n> jVar, j<i> jVar2, j<v> jVar3, j<LiveConfigurations> jVar4, j<AuthenticationManager> jVar5, j<u> jVar6, j<l> jVar7, j<k> jVar8, j<bp.e> jVar9) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static c c(n nVar, i iVar, v vVar, LiveConfigurations liveConfigurations, AuthenticationManager authenticationManager, u uVar, l lVar, k kVar, bp.e eVar) {
        return new c(nVar, iVar, vVar, liveConfigurations, authenticationManager, uVar, lVar, kVar, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((n) this.crashHelperProvider.get(), (i) this.appInstanceIdProvider.get(), (v) this.reachabilityMonitorProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (u) this.parkLibSecretConfigProvider.get(), (l) this.locationMonitorProvider.get(), (k) this.mapConfigurationProvider.get(), (bp.e) this.commonsLocationUtilsProvider.get());
    }
}
