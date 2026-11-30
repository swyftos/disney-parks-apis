package cm;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes33.dex */
public final class h implements jm0.e<com.disney.wdpro.async_messaging.salesforce.repository.n> {
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.a> authManagerProvider;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.b> badgeManagerProvider;
    private final jm0.j<com.disney.wdpro.async_messaging.analytics.b> campaignProvider;
    private final jm0.j<l0> mainDispatcherProvider;
    private final a module;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.l> salesForceClientProvider;

    private h(a aVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.b> jVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.a> jVar2, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.l> jVar3, jm0.j<com.disney.wdpro.async_messaging.analytics.b> jVar4, jm0.j<l0> jVar5) {
        this.module = aVar;
        this.badgeManagerProvider = jVar;
        this.authManagerProvider = jVar2;
        this.salesForceClientProvider = jVar3;
        this.campaignProvider = jVar4;
        this.mainDispatcherProvider = jVar5;
    }

    public static h a(a aVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.b> jVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.a> jVar2, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.l> jVar3, jm0.j<com.disney.wdpro.async_messaging.analytics.b> jVar4, jm0.j<l0> jVar5) {
        return new h(aVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.async_messaging.salesforce.repository.n c(a aVar, com.disney.wdpro.async_messaging.salesforce.repository.b bVar, com.disney.wdpro.async_messaging.salesforce.repository.a aVar2, com.disney.wdpro.async_messaging.salesforce.repository.l lVar, com.disney.wdpro.async_messaging.analytics.b bVar2, l0 l0Var) {
        return (com.disney.wdpro.async_messaging.salesforce.repository.n) jm0.i.e(aVar.g(bVar, aVar2, lVar, bVar2, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.salesforce.repository.n get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.b) this.badgeManagerProvider.get(), (com.disney.wdpro.async_messaging.salesforce.repository.a) this.authManagerProvider.get(), (com.disney.wdpro.async_messaging.salesforce.repository.l) this.salesForceClientProvider.get(), (com.disney.wdpro.async_messaging.analytics.b) this.campaignProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
