package com.disney.wdpro.flutter.commons.services;

import android.app.Application;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class TabBarVisibilityService_Factory implements e<TabBarVisibilityService> {
    private final j<Application> applicationProvider;

    private TabBarVisibilityService_Factory(j<Application> jVar) {
        this.applicationProvider = jVar;
    }

    public static TabBarVisibilityService_Factory create(j<Application> jVar) {
        return new TabBarVisibilityService_Factory(jVar);
    }

    public static TabBarVisibilityService newInstance(Application application) {
        return new TabBarVisibilityService(application);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TabBarVisibilityService m152get() {
        return newInstance((Application) this.applicationProvider.get());
    }
}
