package z50;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.LiveConfigurations;
import java.util.Set;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class l implements tk0.e<com.disney.wdpro.ref_unify_messaging.manager.a> {
    private final tk0.j<a60.a> analyticsCacheUiPreferenceProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<l0> coroutineDispatcherProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<d60.a> mobileNotificationApiClientProvider;
    private final k module;
    private final tk0.j<Set<c60.b>> subscriptionListsListenersProvider;

    private l(k kVar, tk0.j<LiveConfigurations> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<d60.a> jVar3, tk0.j<l0> jVar4, tk0.j<a60.a> jVar5, tk0.j<o> jVar6, tk0.j<Set<c60.b>> jVar7) {
        this.module = kVar;
        this.liveConfigurationsProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mobileNotificationApiClientProvider = jVar3;
        this.coroutineDispatcherProvider = jVar4;
        this.analyticsCacheUiPreferenceProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.subscriptionListsListenersProvider = jVar7;
    }

    public static l a(k kVar, tk0.j<LiveConfigurations> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<d60.a> jVar3, tk0.j<l0> jVar4, tk0.j<a60.a> jVar5, tk0.j<o> jVar6, tk0.j<Set<c60.b>> jVar7) {
        return new l(kVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static com.disney.wdpro.ref_unify_messaging.manager.a c(k kVar, LiveConfigurations liveConfigurations, com.disney.wdpro.httpclient.authentication.f fVar, d60.a aVar, l0 l0Var, a60.a aVar2, o oVar, Set<c60.b> set) {
        return (com.disney.wdpro.ref_unify_messaging.manager.a) tk0.i.e(kVar.a(liveConfigurations, fVar, aVar, l0Var, aVar2, oVar, set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.ref_unify_messaging.manager.a get() {
        return c(this.module, (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (d60.a) this.mobileNotificationApiClientProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (a60.a) this.analyticsCacheUiPreferenceProvider.get(), (o) this.crashHelperProvider.get(), (Set) this.subscriptionListsListenersProvider.get());
    }
}
