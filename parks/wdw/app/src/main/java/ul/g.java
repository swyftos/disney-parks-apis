package ul;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.android.mdx.application.n;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.support.badging.u;
import jm0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes33.dex */
public final class g implements jm0.e<f> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<u> badgeCounterViewModelProvider;
    private final j<Context> contextProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<o> crashHelperProvider;
    private final j<DasApi> dasApiProvider;
    private final j<dm.a> dynamicChatActivityProvider;
    private final j<oo.j> experienceRepositoryProvider;
    private final j<zm.a> featureFlagDataHandlerProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<oo.o> moreFeatureMenuRepositoryProvider;
    private final j<n> wdwNavigationEntriesProvider;

    private g(j<Context> jVar, j<n> jVar2, j<LiveConfigurations> jVar3, j<oo.o> jVar4, j<com.disney.wdpro.commons.utils.a> jVar5, j<AuthenticationManager> jVar6, j<ItineraryCacheApiClient> jVar7, j<u> jVar8, j<DasApi> jVar9, j<l0> jVar10, j<oo.j> jVar11, j<o> jVar12, j<dm.a> jVar13, j<zm.a> jVar14) {
        this.contextProvider = jVar;
        this.wdwNavigationEntriesProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.moreFeatureMenuRepositoryProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.itineraryCacheApiClientProvider = jVar7;
        this.badgeCounterViewModelProvider = jVar8;
        this.dasApiProvider = jVar9;
        this.coroutineDispatcherProvider = jVar10;
        this.experienceRepositoryProvider = jVar11;
        this.crashHelperProvider = jVar12;
        this.dynamicChatActivityProvider = jVar13;
        this.featureFlagDataHandlerProvider = jVar14;
    }

    public static g a(j<Context> jVar, j<n> jVar2, j<LiveConfigurations> jVar3, j<oo.o> jVar4, j<com.disney.wdpro.commons.utils.a> jVar5, j<AuthenticationManager> jVar6, j<ItineraryCacheApiClient> jVar7, j<u> jVar8, j<DasApi> jVar9, j<l0> jVar10, j<oo.j> jVar11, j<o> jVar12, j<dm.a> jVar13, j<zm.a> jVar14) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static f c(Context context, n nVar, LiveConfigurations liveConfigurations, oo.o oVar, com.disney.wdpro.commons.utils.a aVar, AuthenticationManager authenticationManager, im0.a<ItineraryCacheApiClient> aVar2, u uVar, DasApi dasApi, l0 l0Var, oo.j jVar, o oVar2, dm.a aVar3) {
        return new f(context, nVar, liveConfigurations, oVar, aVar, authenticationManager, aVar2, uVar, dasApi, l0Var, jVar, oVar2, aVar3);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        f fVarC = c((Context) this.contextProvider.get(), (n) this.wdwNavigationEntriesProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (oo.o) this.moreFeatureMenuRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), jm0.d.c(this.itineraryCacheApiClientProvider), (u) this.badgeCounterViewModelProvider.get(), (DasApi) this.dasApiProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (oo.j) this.experienceRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (dm.a) this.dynamicChatActivityProvider.get());
        com.disney.wdpro.park.morescreen.d.a(fVarC, (zm.a) this.featureFlagDataHandlerProvider.get());
        return fVarC;
    }
}
