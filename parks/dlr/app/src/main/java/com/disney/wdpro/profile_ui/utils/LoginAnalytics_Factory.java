package com.disney.wdpro.profile_ui.utils;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LoginAnalytics_Factory implements tk0.e<LoginAnalytics> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;

    private LoginAnalytics_Factory(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<Context> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static LoginAnalytics_Factory create(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<Context> jVar3) {
        return new LoginAnalytics_Factory(jVar, jVar2, jVar3);
    }

    public static LoginAnalytics newInstance(com.disney.wdpro.analytics.k kVar, com.disney.wdpro.httpclient.authentication.f fVar, Context context) {
        return new LoginAnalytics(kVar, fVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoginAnalytics m560get() {
        return newInstance((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (Context) this.contextProvider.get());
    }
}
