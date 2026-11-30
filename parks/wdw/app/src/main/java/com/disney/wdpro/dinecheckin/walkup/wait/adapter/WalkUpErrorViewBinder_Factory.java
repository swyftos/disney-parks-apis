package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpErrorViewBinder_Factory implements jm0.e<WalkUpErrorViewBinder> {
    private final j<WalkUpErrorViewBinder.Actions> actionsProvider;

    private WalkUpErrorViewBinder_Factory(j<WalkUpErrorViewBinder.Actions> jVar) {
        this.actionsProvider = jVar;
    }

    public static WalkUpErrorViewBinder_Factory create(j<WalkUpErrorViewBinder.Actions> jVar) {
        return new WalkUpErrorViewBinder_Factory(jVar);
    }

    public static WalkUpErrorViewBinder newInstance(WalkUpErrorViewBinder.Actions actions) {
        return new WalkUpErrorViewBinder(actions);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpErrorViewBinder m235get() {
        return newInstance((WalkUpErrorViewBinder.Actions) this.actionsProvider.get());
    }
}
