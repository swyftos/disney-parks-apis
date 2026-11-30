package x20;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<so.a> disneyLocaleProvider;
    private final dl0.j<IdentityClient> identityClientProvider;
    private final dl0.j<l0> ioDispatcherProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<o80.b> mapFeatureToggleProvider;
    private final dl0.j<p80.b> oneTrustFeatureToggleProvider;
    private final dl0.j<f> oneTrustSdkFactoryProvider;
    private final dl0.j<i> oneTrustSyncFeatureToggleProvider;
    private final dl0.j<l> oneTrustTokenApiProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private b(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<LiveConfigurations> jVar3, dl0.j<p80.b> jVar4, dl0.j<o80.b> jVar5, dl0.j<qm.j> jVar6, dl0.j<l> jVar7, dl0.j<i> jVar8, dl0.j<AuthenticationManager> jVar9, dl0.j<f> jVar10, dl0.j<l0> jVar11, dl0.j<so.a> jVar12, dl0.j<IdentityClient> jVar13) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.oneTrustFeatureToggleProvider = jVar4;
        this.mapFeatureToggleProvider = jVar5;
        this.analyticsHelperProvider = jVar6;
        this.oneTrustTokenApiProvider = jVar7;
        this.oneTrustSyncFeatureToggleProvider = jVar8;
        this.authenticationManagerProvider = jVar9;
        this.oneTrustSdkFactoryProvider = jVar10;
        this.ioDispatcherProvider = jVar11;
        this.disneyLocaleProvider = jVar12;
        this.identityClientProvider = jVar13;
    }

    public static b a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<LiveConfigurations> jVar3, dl0.j<p80.b> jVar4, dl0.j<o80.b> jVar5, dl0.j<qm.j> jVar6, dl0.j<l> jVar7, dl0.j<i> jVar8, dl0.j<AuthenticationManager> jVar9, dl0.j<f> jVar10, dl0.j<l0> jVar11, dl0.j<so.a> jVar12, dl0.j<IdentityClient> jVar13) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static a c(Context context, com.disney.wdpro.commons.n nVar, LiveConfigurations liveConfigurations, p80.b bVar, o80.b bVar2, qm.j jVar, l lVar, i iVar, AuthenticationManager authenticationManager, f fVar, l0 l0Var, so.a aVar, IdentityClient identityClient) {
        return new a(context, nVar, liveConfigurations, bVar, bVar2, jVar, lVar, iVar, authenticationManager, fVar, l0Var, aVar, identityClient);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (p80.b) this.oneTrustFeatureToggleProvider.get(), (o80.b) this.mapFeatureToggleProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (l) this.oneTrustTokenApiProvider.get(), (i) this.oneTrustSyncFeatureToggleProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (f) this.oneTrustSdkFactoryProvider.get(), (l0) this.ioDispatcherProvider.get(), (so.a) this.disneyLocaleProvider.get(), (IdentityClient) this.identityClientProvider.get());
    }
}
