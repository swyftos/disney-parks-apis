package com.disney.wdpro.dinecheckin.walkup;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListActivityNavigatorImpl_Factory implements tk0.e<WalkUpListActivityNavigatorImpl> {
    private final j<WalkUpListActivity> activityProvider;
    private final j<NavigatorProvider> navigatorProvider;

    private WalkUpListActivityNavigatorImpl_Factory(j<NavigatorProvider> jVar, j<WalkUpListActivity> jVar2) {
        this.navigatorProvider = jVar;
        this.activityProvider = jVar2;
    }

    public static WalkUpListActivityNavigatorImpl_Factory create(j<NavigatorProvider> jVar, j<WalkUpListActivity> jVar2) {
        return new WalkUpListActivityNavigatorImpl_Factory(jVar, jVar2);
    }

    public static WalkUpListActivityNavigatorImpl newInstance(NavigatorProvider navigatorProvider, WalkUpListActivity walkUpListActivity) {
        return new WalkUpListActivityNavigatorImpl(navigatorProvider, walkUpListActivity);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListActivityNavigatorImpl m173get() {
        return newInstance((NavigatorProvider) this.navigatorProvider.get(), (WalkUpListActivity) this.activityProvider.get());
    }
}
