package w00;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.Optional;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b2 implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<ep.d> appLifecycleStateProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<c10.c> brazeHelperProvider;
    private final dl0.j<m10.i> cardsProvider;
    private final dl0.j<kotlinx.coroutines.l0> coroutineDispatcherProvider;
    private final dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> dashSecureManagerProvider;
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.g> dashboardHeaderDelegateProvider;
    private final dl0.j<m10.k> dashboardSourcesProvider;
    private final k1 module;
    private final dl0.j<ep.v> performanceTrackingUtilProvider;
    private final dl0.j<a30.o> tutorialUtilsProvider;
    private final dl0.j<com.disney.wdpro.dash.userEvent.h> userEventManagerProvider;
    private final dl0.j<y80.a0> videoPlayerDelegateProvider;

    private b2(k1 k1Var, dl0.j<m10.i> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<ep.v> jVar4, dl0.j<a30.o> jVar5, dl0.j<ep.d> jVar6, dl0.j<c10.c> jVar7, dl0.j<com.disney.wdpro.park.analytics.f> jVar8, dl0.j<com.disney.wdpro.park.dashboard.sources.g> jVar9, dl0.j<kotlinx.coroutines.l0> jVar10, dl0.j<com.disney.wdpro.dash.userEvent.h> jVar11, dl0.j<y80.a0> jVar12, dl0.j<m10.k> jVar13, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar14) {
        this.module = k1Var;
        this.cardsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.performanceTrackingUtilProvider = jVar4;
        this.tutorialUtilsProvider = jVar5;
        this.appLifecycleStateProvider = jVar6;
        this.brazeHelperProvider = jVar7;
        this.analyticsUtilProvider = jVar8;
        this.dashboardHeaderDelegateProvider = jVar9;
        this.coroutineDispatcherProvider = jVar10;
        this.userEventManagerProvider = jVar11;
        this.videoPlayerDelegateProvider = jVar12;
        this.dashboardSourcesProvider = jVar13;
        this.dashSecureManagerProvider = jVar14;
    }

    public static b2 a(k1 k1Var, dl0.j<m10.i> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<ep.v> jVar4, dl0.j<a30.o> jVar5, dl0.j<ep.d> jVar6, dl0.j<c10.c> jVar7, dl0.j<com.disney.wdpro.park.analytics.f> jVar8, dl0.j<com.disney.wdpro.park.dashboard.sources.g> jVar9, dl0.j<kotlinx.coroutines.l0> jVar10, dl0.j<com.disney.wdpro.dash.userEvent.h> jVar11, dl0.j<y80.a0> jVar12, dl0.j<m10.k> jVar13, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar14) {
        return new b2(k1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static androidx.lifecycle.r1 c(k1 k1Var, m10.i iVar, qm.j jVar, AuthenticationManager authenticationManager, ep.v vVar, a30.o oVar, ep.d dVar, c10.c cVar, com.disney.wdpro.park.analytics.f fVar, Provider<com.disney.wdpro.park.dashboard.sources.g> provider, kotlinx.coroutines.l0 l0Var, com.disney.wdpro.dash.userEvent.h hVar, y80.a0 a0Var, m10.k kVar, Optional<com.disney.wdpro.dash.dash_secure.h> optional) {
        return (androidx.lifecycle.r1) dl0.i.e(k1Var.P(iVar, jVar, authenticationManager, vVar, oVar, dVar, cVar, fVar, provider, l0Var, hVar, a0Var, kVar, optional));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (m10.i) this.cardsProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ep.v) this.performanceTrackingUtilProvider.get(), (a30.o) this.tutorialUtilsProvider.get(), (ep.d) this.appLifecycleStateProvider.get(), (c10.c) this.brazeHelperProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), this.dashboardHeaderDelegateProvider, (kotlinx.coroutines.l0) this.coroutineDispatcherProvider.get(), (com.disney.wdpro.dash.userEvent.h) this.userEventManagerProvider.get(), (y80.a0) this.videoPlayerDelegateProvider.get(), (m10.k) this.dashboardSourcesProvider.get(), (Optional) this.dashSecureManagerProvider.get());
    }
}
