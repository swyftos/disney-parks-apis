package rv;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundTask;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes37.dex */
public final class c implements jm0.e<MAForegroundTask> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<hr.b<lr.a.b.a>> mbpConfigurationRepositoryProvider;
    private final jm0.j<iv.a> minAppVersionEnabledUseCaseProvider;
    private final a module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k> updateTokenCacheUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.token.e> uploadTokensToMbpsUseCaseProvider;

    private c(a aVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<hr.b<lr.a.b.a>> jVar2, jm0.j<Context> jVar3, jm0.j<StickyEventBus> jVar4, jm0.j<AuthenticationManager> jVar5, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k> jVar6, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.token.e> jVar7, jm0.j<iv.a> jVar8) {
        this.module = aVar;
        this.crashHelperProvider = jVar;
        this.mbpConfigurationRepositoryProvider = jVar2;
        this.contextProvider = jVar3;
        this.busProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.updateTokenCacheUseCaseProvider = jVar6;
        this.uploadTokensToMbpsUseCaseProvider = jVar7;
        this.minAppVersionEnabledUseCaseProvider = jVar8;
    }

    public static c a(a aVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<hr.b<lr.a.b.a>> jVar2, jm0.j<Context> jVar3, jm0.j<StickyEventBus> jVar4, jm0.j<AuthenticationManager> jVar5, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k> jVar6, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.token.e> jVar7, jm0.j<iv.a> jVar8) {
        return new c(aVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static MAForegroundTask c(a aVar, com.disney.wdpro.analytics.o oVar, hr.b<lr.a.b.a> bVar, Context context, StickyEventBus stickyEventBus, AuthenticationManager authenticationManager, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k kVar, com.disney.wdpro.hawkeye.domain.media.mbp.token.e eVar, iv.a aVar2) {
        return (MAForegroundTask) jm0.i.e(aVar.b(oVar, bVar, context, stickyEventBus, authenticationManager, kVar, eVar, aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAForegroundTask get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (hr.b) this.mbpConfigurationRepositoryProvider.get(), (Context) this.contextProvider.get(), (StickyEventBus) this.busProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k) this.updateTokenCacheUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.token.e) this.uploadTokensToMbpsUseCaseProvider.get(), (iv.a) this.minAppVersionEnabledUseCaseProvider.get());
    }
}
