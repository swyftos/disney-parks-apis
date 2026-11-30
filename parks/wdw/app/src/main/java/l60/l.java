package l60;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.Set;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes26.dex */
public final class l implements jm0.e<com.disney.wdpro.ref_unify_messaging.manager.a> {
    private final jm0.j<m60.a> analyticsCacheUiPreferenceProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<l0> coroutineDispatcherProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<p60.a> mobileNotificationApiClientProvider;
    private final k module;
    private final jm0.j<Set<o60.b>> subscriptionListsListenersProvider;

    private l(k kVar, jm0.j<LiveConfigurations> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<p60.a> jVar3, jm0.j<l0> jVar4, jm0.j<m60.a> jVar5, jm0.j<o> jVar6, jm0.j<Set<o60.b>> jVar7) {
        this.module = kVar;
        this.liveConfigurationsProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mobileNotificationApiClientProvider = jVar3;
        this.coroutineDispatcherProvider = jVar4;
        this.analyticsCacheUiPreferenceProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.subscriptionListsListenersProvider = jVar7;
    }

    public static l a(k kVar, jm0.j<LiveConfigurations> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<p60.a> jVar3, jm0.j<l0> jVar4, jm0.j<m60.a> jVar5, jm0.j<o> jVar6, jm0.j<Set<o60.b>> jVar7) {
        return new l(kVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static com.disney.wdpro.ref_unify_messaging.manager.a c(k kVar, LiveConfigurations liveConfigurations, AuthenticationManager authenticationManager, p60.a aVar, l0 l0Var, m60.a aVar2, o oVar, Set<o60.b> set) {
        return (com.disney.wdpro.ref_unify_messaging.manager.a) jm0.i.e(kVar.a(liveConfigurations, authenticationManager, aVar, l0Var, aVar2, oVar, set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.ref_unify_messaging.manager.a get() {
        return c(this.module, (LiveConfigurations) this.liveConfigurationsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (p60.a) this.mobileNotificationApiClientProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (m60.a) this.analyticsCacheUiPreferenceProvider.get(), (o) this.crashHelperProvider.get(), (Set) this.subscriptionListsListenersProvider.get());
    }
}
