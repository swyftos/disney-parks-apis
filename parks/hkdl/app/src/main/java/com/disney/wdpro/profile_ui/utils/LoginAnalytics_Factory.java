package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class LoginAnalytics_Factory implements dl0.e<LoginAnalytics> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<Context> contextProvider;

    private LoginAnalytics_Factory(dl0.j<qm.j> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<Context> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static LoginAnalytics_Factory create(dl0.j<qm.j> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<Context> jVar3) {
        return new LoginAnalytics_Factory(jVar, jVar2, jVar3);
    }

    public static LoginAnalytics newInstance(qm.j jVar, AuthenticationManager authenticationManager, Context context) {
        return new LoginAnalytics(jVar, authenticationManager, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoginAnalytics m74get() {
        return newInstance((qm.j) this.analyticsHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (Context) this.contextProvider.get());
    }
}
