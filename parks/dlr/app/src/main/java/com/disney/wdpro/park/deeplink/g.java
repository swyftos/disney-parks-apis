package com.disney.wdpro.park.deeplink;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.park.adobe.s> mobileAdobeIdentityProvider;
    private final tk0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;

    private g(tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<com.disney.wdpro.park.adobe.s> jVar2, tk0.j<com.disney.wdpro.park.settings.u> jVar3, tk0.j<com.disney.wdpro.dash.couchbase.t> jVar4, tk0.j<Context> jVar5) {
        this.crashHelperProvider = jVar;
        this.mobileAdobeIdentityProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
        this.performanceTrackingUtilProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static g a(tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<com.disney.wdpro.park.adobe.s> jVar2, tk0.j<com.disney.wdpro.park.settings.u> jVar3, tk0.j<com.disney.wdpro.dash.couchbase.t> jVar4, tk0.j<Context> jVar5) {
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
