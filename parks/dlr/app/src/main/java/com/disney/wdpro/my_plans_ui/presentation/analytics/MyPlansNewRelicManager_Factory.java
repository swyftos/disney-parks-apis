package com.disney.wdpro.my_plans_ui.presentation.analytics;

import com.disney.wdpro.httpclient.authentication.b;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansNewRelicManager_Factory implements e<MyPlansNewRelicManager> {
    private final j<b> authEnvironmentProvider;
    private final j<f> authenticationManagerProvider;

    private MyPlansNewRelicManager_Factory(j<b> jVar, j<f> jVar2) {
        this.authEnvironmentProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MyPlansNewRelicManager_Factory create(j<b> jVar, j<f> jVar2) {
        return new MyPlansNewRelicManager_Factory(jVar, jVar2);
    }

    public static MyPlansNewRelicManager newInstance(b bVar, f fVar) {
        return new MyPlansNewRelicManager(bVar, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansNewRelicManager m270get() {
        return newInstance((b) this.authEnvironmentProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
