package com.disney.wdpro.park.adobe;

/* JADX INFO: loaded from: classes22.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<com.disney.wdpro.park.settings.u> configProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;

    private d(jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.configProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static d a(jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new d(jVar, jVar2);
    }

    public static c c(com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.analytics.o oVar) {
        return new c(uVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((com.disney.wdpro.park.settings.u) this.configProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
