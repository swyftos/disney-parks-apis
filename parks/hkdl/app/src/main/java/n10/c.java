package n10;

import android.content.Context;
import com.disney.wdpro.commons.k;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.analytics.i;
import dl0.j;
import ep.v;
import m10.h;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c implements dl0.e<b> {
    private final j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final j<i> appInstanceIdProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<h> diskCacheProvider;
    private final j<i20.b> lobOffersApiClientProvider;
    private final j<l> locationMonitorProvider;
    private final j<k> mapConfigurationProvider;
    private final j<d> mobileOrderManagerProvider;
    private final j<e> packageUtilsWrapperProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<v> performanceTrackingUtilProvider;
    private final j<com.disney.wdpro.commons.h> ticketSalesAvailabilityProvider;

    private c(j<i20.b> jVar, j<d> jVar2, j<l> jVar3, j<n> jVar4, j<k> jVar5, j<e> jVar6, j<Context> jVar7, j<AuthenticationManager> jVar8, j<com.disney.wdpro.commons.h> jVar9, j<i> jVar10, j<v> jVar11, j<h> jVar12, j<com.disney.wdpro.park.analytics.f> jVar13) {
        this.lobOffersApiClientProvider = jVar;
        this.mobileOrderManagerProvider = jVar2;
        this.locationMonitorProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.mapConfigurationProvider = jVar5;
        this.packageUtilsWrapperProvider = jVar6;
        this.contextProvider = jVar7;
        this.authenticationManagerProvider = jVar8;
        this.ticketSalesAvailabilityProvider = jVar9;
        this.appInstanceIdProvider = jVar10;
        this.performanceTrackingUtilProvider = jVar11;
        this.diskCacheProvider = jVar12;
        this.analyticsUtilProvider = jVar13;
    }

    public static c a(j<i20.b> jVar, j<d> jVar2, j<l> jVar3, j<n> jVar4, j<k> jVar5, j<e> jVar6, j<Context> jVar7, j<AuthenticationManager> jVar8, j<com.disney.wdpro.commons.h> jVar9, j<i> jVar10, j<v> jVar11, j<h> jVar12, j<com.disney.wdpro.park.analytics.f> jVar13) {
        return new c(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static b c(i20.b bVar, d dVar, l lVar, n nVar, k kVar, e eVar, Context context, AuthenticationManager authenticationManager, com.disney.wdpro.commons.h hVar, i iVar, v vVar, h hVar2, com.disney.wdpro.park.analytics.f fVar) {
        return new b(bVar, dVar, lVar, nVar, kVar, eVar, context, authenticationManager, hVar, iVar, vVar, hVar2, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((i20.b) this.lobOffersApiClientProvider.get(), (d) this.mobileOrderManagerProvider.get(), (l) this.locationMonitorProvider.get(), (n) this.parkAppConfigurationProvider.get(), (k) this.mapConfigurationProvider.get(), (e) this.packageUtilsWrapperProvider.get(), (Context) this.contextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.h) this.ticketSalesAvailabilityProvider.get(), (i) this.appInstanceIdProvider.get(), (v) this.performanceTrackingUtilProvider.get(), (h) this.diskCacheProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
