package com.disney.wdpro.async_messaging.salesforce;

import android.content.Context;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class c implements tk0.e<b> {
    private final tk0.j<com.disney.wdpro.async_messaging.analytics.b> adobeProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<l0> ioDispatcherProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;

    private c(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.async_messaging.analytics.b> jVar3, tk0.j<l0> jVar4, tk0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        this.contextProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.adobeProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
        this.locationMonitorProvider = jVar5;
    }

    public static c a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.async_messaging.analytics.b> jVar3, tk0.j<l0> jVar4, tk0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        return new c(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static b c(Context context, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.async_messaging.analytics.b bVar, l0 l0Var, com.disney.wdpro.commons.monitor.l lVar) {
        return new b(context, fVar, bVar, l0Var, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.async_messaging.analytics.b) this.adobeProvider.get(), (l0) this.ioDispatcherProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
    }
}
