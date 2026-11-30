package p60;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class b implements e<a> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final j<x> httpApiClientProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<c> mobileNotificationEnvironmentProvider;
    private final j<f> secretConfigProvider;

    private b(j<x> jVar, j<AuthenticationManager> jVar2, j<c> jVar3, j<LiveConfigurations> jVar4, j<f> jVar5, j<com.disney.wdpro.commons.i18n.a> jVar6) {
        this.httpApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mobileNotificationEnvironmentProvider = jVar3;
        this.liveConfigurationsProvider = jVar4;
        this.secretConfigProvider = jVar5;
        this.disneyLocaleProvider = jVar6;
    }

    public static b a(j<x> jVar, j<AuthenticationManager> jVar2, j<c> jVar3, j<LiveConfigurations> jVar4, j<f> jVar5, j<com.disney.wdpro.commons.i18n.a> jVar6) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static a c(x xVar, AuthenticationManager authenticationManager, c cVar, LiveConfigurations liveConfigurations, f fVar, com.disney.wdpro.commons.i18n.a aVar) {
        return new a(xVar, authenticationManager, cVar, liveConfigurations, fVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((x) this.httpApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (c) this.mobileNotificationEnvironmentProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (f) this.secretConfigProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get());
    }
}
