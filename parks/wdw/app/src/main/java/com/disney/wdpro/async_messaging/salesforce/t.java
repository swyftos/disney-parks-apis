package com.disney.wdpro.async_messaging.salesforce;

/* JADX INFO: loaded from: classes33.dex */
public final class t implements jm0.e<s> {
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a> hiddenPreChatProvider;
    private final jm0.j<com.disney.wdpro.async_messaging.analytics.d> liveChatAnalyticsProvider;
    private final jm0.j<em.d> preferenceStorageProvider;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> salesForceRepositoryProvider;
    private final jm0.j<p> salesForceSdeSenderProvider;

    private t(jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar, jm0.j<com.disney.wdpro.async_messaging.analytics.d> jVar2, jm0.j<com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a> jVar3, jm0.j<p> jVar4, jm0.j<em.d> jVar5) {
        this.salesForceRepositoryProvider = jVar;
        this.liveChatAnalyticsProvider = jVar2;
        this.hiddenPreChatProvider = jVar3;
        this.salesForceSdeSenderProvider = jVar4;
        this.preferenceStorageProvider = jVar5;
    }

    public static t a(jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar, jm0.j<com.disney.wdpro.async_messaging.analytics.d> jVar2, jm0.j<com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a> jVar3, jm0.j<p> jVar4, jm0.j<em.d> jVar5) {
        return new t(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static s c(com.disney.wdpro.async_messaging.salesforce.repository.n nVar, com.disney.wdpro.async_messaging.analytics.d dVar, com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a aVar, p pVar, em.d dVar2) {
        return new s(nVar, dVar, aVar, pVar, dVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((com.disney.wdpro.async_messaging.salesforce.repository.n) this.salesForceRepositoryProvider.get(), (com.disney.wdpro.async_messaging.analytics.d) this.liveChatAnalyticsProvider.get(), (com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a) this.hiddenPreChatProvider.get(), (p) this.salesForceSdeSenderProvider.get(), (em.d) this.preferenceStorageProvider.get());
    }
}
