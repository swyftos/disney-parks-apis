package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class EstimatedWaitTimeViewBinder_Factory implements jm0.e<EstimatedWaitTimeViewBinder> {
    private final j<DineCheckInCopyProvider> copyProvider;

    private EstimatedWaitTimeViewBinder_Factory(j<DineCheckInCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static EstimatedWaitTimeViewBinder_Factory create(j<DineCheckInCopyProvider> jVar) {
        return new EstimatedWaitTimeViewBinder_Factory(jVar);
    }

    public static EstimatedWaitTimeViewBinder newInstance(DineCheckInCopyProvider dineCheckInCopyProvider) {
        return new EstimatedWaitTimeViewBinder(dineCheckInCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EstimatedWaitTimeViewBinder m225get() {
        return newInstance((DineCheckInCopyProvider) this.copyProvider.get());
    }
}
