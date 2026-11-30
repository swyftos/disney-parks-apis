package com.disney.wdpro.async_messaging.salesforce;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements jm0.e<b> {
    private final jm0.j<com.disney.wdpro.async_messaging.analytics.b> adobeProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;

    private c(jm0.j<Context> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.async_messaging.analytics.b> jVar3, jm0.j<l0> jVar4, jm0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        this.contextProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.adobeProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
        this.locationMonitorProvider = jVar5;
    }

    public static c a(jm0.j<Context> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.async_messaging.analytics.b> jVar3, jm0.j<l0> jVar4, jm0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        return new c(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static b c(Context context, AuthenticationManager authenticationManager, com.disney.wdpro.async_messaging.analytics.b bVar, l0 l0Var, com.disney.wdpro.commons.monitor.l lVar) {
        return new b(context, authenticationManager, bVar, l0Var, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((Context) this.contextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.async_messaging.analytics.b) this.adobeProvider.get(), (l0) this.ioDispatcherProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
    }
}
