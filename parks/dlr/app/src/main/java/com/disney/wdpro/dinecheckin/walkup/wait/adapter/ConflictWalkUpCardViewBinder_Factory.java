package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ConflictWalkUpCardViewBinder_Factory implements tk0.e<ConflictWalkUpCardViewBinder> {
    private final j<ConflictWalkUpCardViewBinder.Actions> actionsProvider;
    private final j<DineCheckInCopyProvider> copyProvider;

    private ConflictWalkUpCardViewBinder_Factory(j<DineCheckInCopyProvider> jVar, j<ConflictWalkUpCardViewBinder.Actions> jVar2) {
        this.copyProvider = jVar;
        this.actionsProvider = jVar2;
    }

    public static ConflictWalkUpCardViewBinder_Factory create(j<DineCheckInCopyProvider> jVar, j<ConflictWalkUpCardViewBinder.Actions> jVar2) {
        return new ConflictWalkUpCardViewBinder_Factory(jVar, jVar2);
    }

    public static ConflictWalkUpCardViewBinder newInstance(DineCheckInCopyProvider dineCheckInCopyProvider, ConflictWalkUpCardViewBinder.Actions actions) {
        return new ConflictWalkUpCardViewBinder(dineCheckInCopyProvider, actions);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictWalkUpCardViewBinder m223get() {
        return newInstance((DineCheckInCopyProvider) this.copyProvider.get(), (ConflictWalkUpCardViewBinder.Actions) this.actionsProvider.get());
    }
}
