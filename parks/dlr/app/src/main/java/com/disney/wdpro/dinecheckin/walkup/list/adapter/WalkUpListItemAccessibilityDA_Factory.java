package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListItemAccessibilityDA_Factory implements e<WalkUpListItemAccessibilityDA> {
    private final j<DineCheckInCopyProvider> copyProvider;

    private WalkUpListItemAccessibilityDA_Factory(j<DineCheckInCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static WalkUpListItemAccessibilityDA_Factory create(j<DineCheckInCopyProvider> jVar) {
        return new WalkUpListItemAccessibilityDA_Factory(jVar);
    }

    public static WalkUpListItemAccessibilityDA newInstance(DineCheckInCopyProvider dineCheckInCopyProvider) {
        return new WalkUpListItemAccessibilityDA(dineCheckInCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListItemAccessibilityDA m186get() {
        return newInstance((DineCheckInCopyProvider) this.copyProvider.get());
    }
}
