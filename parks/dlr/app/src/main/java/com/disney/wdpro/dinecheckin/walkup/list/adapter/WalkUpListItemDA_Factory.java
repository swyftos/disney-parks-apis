package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListItemDA_Factory implements e<WalkUpListItemDA> {
    private final j<WalkUpListItemDA.Actions> actionsProvider;
    private final j<DineCheckInCopyProvider> copyProvider;

    private WalkUpListItemDA_Factory(j<DineCheckInCopyProvider> jVar, j<WalkUpListItemDA.Actions> jVar2) {
        this.copyProvider = jVar;
        this.actionsProvider = jVar2;
    }

    public static WalkUpListItemDA_Factory create(j<DineCheckInCopyProvider> jVar, j<WalkUpListItemDA.Actions> jVar2) {
        return new WalkUpListItemDA_Factory(jVar, jVar2);
    }

    public static WalkUpListItemDA newInstance(DineCheckInCopyProvider dineCheckInCopyProvider, WalkUpListItemDA.Actions actions) {
        return new WalkUpListItemDA(dineCheckInCopyProvider, actions);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListItemDA m188get() {
        return newInstance((DineCheckInCopyProvider) this.copyProvider.get(), (WalkUpListItemDA.Actions) this.actionsProvider.get());
    }
}
