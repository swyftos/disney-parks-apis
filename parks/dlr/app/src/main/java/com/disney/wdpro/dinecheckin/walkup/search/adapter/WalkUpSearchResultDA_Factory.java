package com.disney.wdpro.dinecheckin.walkup.search.adapter;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchResultDA_Factory implements e<WalkUpSearchResultDA> {
    private final j<WalkUpSearchResultDA.ActionListener> actionListenerProvider;
    private final j<DineCheckInCopyProvider> copyProvider;

    private WalkUpSearchResultDA_Factory(j<DineCheckInCopyProvider> jVar, j<WalkUpSearchResultDA.ActionListener> jVar2) {
        this.copyProvider = jVar;
        this.actionListenerProvider = jVar2;
    }

    public static WalkUpSearchResultDA_Factory create(j<DineCheckInCopyProvider> jVar, j<WalkUpSearchResultDA.ActionListener> jVar2) {
        return new WalkUpSearchResultDA_Factory(jVar, jVar2);
    }

    public static WalkUpSearchResultDA newInstance(DineCheckInCopyProvider dineCheckInCopyProvider, WalkUpSearchResultDA.ActionListener actionListener) {
        return new WalkUpSearchResultDA(dineCheckInCopyProvider, actionListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpSearchResultDA m206get() {
        return newInstance((DineCheckInCopyProvider) this.copyProvider.get(), (WalkUpSearchResultDA.ActionListener) this.actionListenerProvider.get());
    }
}
