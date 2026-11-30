package t60;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.y;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b implements e<a> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<so.a> disneyLocaleProvider;
    private final j<y> httpApiClientProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<c> mobileNotificationEnvironmentProvider;
    private final j<SecretConfig> secretConfigProvider;

    private b(j<y> jVar, j<AuthenticationManager> jVar2, j<c> jVar3, j<LiveConfigurations> jVar4, j<SecretConfig> jVar5, j<so.a> jVar6) {
        this.httpApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mobileNotificationEnvironmentProvider = jVar3;
        this.liveConfigurationsProvider = jVar4;
        this.secretConfigProvider = jVar5;
        this.disneyLocaleProvider = jVar6;
    }

    public static b a(j<y> jVar, j<AuthenticationManager> jVar2, j<c> jVar3, j<LiveConfigurations> jVar4, j<SecretConfig> jVar5, j<so.a> jVar6) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static a c(y yVar, AuthenticationManager authenticationManager, c cVar, LiveConfigurations liveConfigurations, SecretConfig secretConfig, so.a aVar) {
        return new a(yVar, authenticationManager, cVar, liveConfigurations, secretConfig, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((y) this.httpApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (c) this.mobileNotificationEnvironmentProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (SecretConfig) this.secretConfigProvider.get(), (so.a) this.disneyLocaleProvider.get());
    }
}
