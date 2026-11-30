package hw;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dl0.j;
import java.util.Set;
import kotlinx.coroutines.l0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<c> {
    private final j<o60.a> analyticsCacheUiPreferenceProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<n> crashHelperProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<t60.a> mobileNotificationApiClientProvider;
    private final j<Set<q60.b>> subscriptionListsListenersProvider;

    private d(j<LiveConfigurations> jVar, j<AuthenticationManager> jVar2, j<t60.a> jVar3, j<l0> jVar4, j<o60.a> jVar5, j<n> jVar6, j<Set<q60.b>> jVar7) {
        this.liveConfigurationsProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mobileNotificationApiClientProvider = jVar3;
        this.coroutineDispatcherProvider = jVar4;
        this.analyticsCacheUiPreferenceProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.subscriptionListsListenersProvider = jVar7;
    }

    public static d a(j<LiveConfigurations> jVar, j<AuthenticationManager> jVar2, j<t60.a> jVar3, j<l0> jVar4, j<o60.a> jVar5, j<n> jVar6, j<Set<q60.b>> jVar7) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static c c(LiveConfigurations liveConfigurations, AuthenticationManager authenticationManager, t60.a aVar, l0 l0Var, o60.a aVar2, n nVar, Set<q60.b> set) {
        return new c(liveConfigurations, authenticationManager, aVar, l0Var, aVar2, nVar, set);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((LiveConfigurations) this.liveConfigurationsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (t60.a) this.mobileNotificationApiClientProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (o60.a) this.analyticsCacheUiPreferenceProvider.get(), (n) this.crashHelperProvider.get(), (Set) this.subscriptionListsListenersProvider.get());
    }
}
