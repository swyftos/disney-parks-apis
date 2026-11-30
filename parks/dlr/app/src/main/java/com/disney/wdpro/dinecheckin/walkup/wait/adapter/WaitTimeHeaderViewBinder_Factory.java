package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeHeaderViewBinder_Factory implements tk0.e<WaitTimeHeaderViewBinder> {
    private final j<WaitTimeHeaderViewBinder.Actions> actionsProvider;

    private WaitTimeHeaderViewBinder_Factory(j<WaitTimeHeaderViewBinder.Actions> jVar) {
        this.actionsProvider = jVar;
    }

    public static WaitTimeHeaderViewBinder_Factory create(j<WaitTimeHeaderViewBinder.Actions> jVar) {
        return new WaitTimeHeaderViewBinder_Factory(jVar);
    }

    public static WaitTimeHeaderViewBinder newInstance(WaitTimeHeaderViewBinder.Actions actions) {
        return new WaitTimeHeaderViewBinder(actions);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaitTimeHeaderViewBinder m233get() {
        return newInstance((WaitTimeHeaderViewBinder.Actions) this.actionsProvider.get());
    }
}
