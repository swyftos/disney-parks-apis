package com.disney.wdpro.park.deeplink;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class g implements jm0.e<f> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.park.adobe.s> mobileAdobeIdentityProvider;
    private final jm0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;

    private g(jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<com.disney.wdpro.park.adobe.s> jVar2, jm0.j<com.disney.wdpro.park.settings.u> jVar3, jm0.j<com.disney.wdpro.dash.couchbase.t> jVar4, jm0.j<Context> jVar5) {
        this.crashHelperProvider = jVar;
        this.mobileAdobeIdentityProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
        this.performanceTrackingUtilProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static g a(jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<com.disney.wdpro.park.adobe.s> jVar2, jm0.j<com.disney.wdpro.park.settings.u> jVar3, jm0.j<com.disney.wdpro.dash.couchbase.t> jVar4, jm0.j<Context> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.adobe.s sVar, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.dash.couchbase.t tVar, Context context) {
        return new f(oVar, sVar, uVar, tVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.park.adobe.s) this.mobileAdobeIdentityProvider.get(), (com.disney.wdpro.park.settings.u) this.parkLibSecretConfigProvider.get(), (com.disney.wdpro.dash.couchbase.t) this.performanceTrackingUtilProvider.get(), (Context) this.contextProvider.get());
    }
}
