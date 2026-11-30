package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes23.dex */
public final class LoginAnalytics_Factory implements jm0.e<LoginAnalytics> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;

    private LoginAnalytics_Factory(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<Context> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static LoginAnalytics_Factory create(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<Context> jVar3) {
        return new LoginAnalytics_Factory(jVar, jVar2, jVar3);
    }

    public static LoginAnalytics newInstance(com.disney.wdpro.analytics.k kVar, AuthenticationManager authenticationManager, Context context) {
        return new LoginAnalytics(kVar, authenticationManager, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoginAnalytics m560get() {
        return newInstance((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (Context) this.contextProvider.get());
    }
}
