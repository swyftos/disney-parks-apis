package d60;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class b implements e<a> {
    private final j<f> authenticationManagerProvider;
    private final j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final j<y> httpApiClientProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<c> mobileNotificationEnvironmentProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    private b(j<y> jVar, j<f> jVar2, j<c> jVar3, j<LiveConfigurations> jVar4, j<com.disney.wdpro.commons.settings.f> jVar5, j<com.disney.wdpro.commons.i18n.a> jVar6) {
        this.httpApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mobileNotificationEnvironmentProvider = jVar3;
        this.liveConfigurationsProvider = jVar4;
        this.secretConfigProvider = jVar5;
        this.disneyLocaleProvider = jVar6;
    }

    public static b a(j<y> jVar, j<f> jVar2, j<c> jVar3, j<LiveConfigurations> jVar4, j<com.disney.wdpro.commons.settings.f> jVar5, j<com.disney.wdpro.commons.i18n.a> jVar6) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static a c(y yVar, f fVar, c cVar, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.settings.f fVar2, com.disney.wdpro.commons.i18n.a aVar) {
        return new a(yVar, fVar, cVar, liveConfigurations, fVar2, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((y) this.httpApiClientProvider.get(), (f) this.authenticationManagerProvider.get(), (c) this.mobileNotificationEnvironmentProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get());
    }
}
