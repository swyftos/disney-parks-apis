package com.disney.wdpro.my_plans_ui.presentation.analytics;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class MyPlansNewRelicManager_Factory implements e<MyPlansNewRelicManager> {
    private final j<AuthEnvironment> authEnvironmentProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;

    private MyPlansNewRelicManager_Factory(j<AuthEnvironment> jVar, j<AuthenticationManager> jVar2) {
        this.authEnvironmentProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MyPlansNewRelicManager_Factory create(j<AuthEnvironment> jVar, j<AuthenticationManager> jVar2) {
        return new MyPlansNewRelicManager_Factory(jVar, jVar2);
    }

    public static MyPlansNewRelicManager newInstance(AuthEnvironment authEnvironment, AuthenticationManager authenticationManager) {
        return new MyPlansNewRelicManager(authEnvironment, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansNewRelicManager m270get() {
        return newInstance((AuthEnvironment) this.authEnvironmentProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
