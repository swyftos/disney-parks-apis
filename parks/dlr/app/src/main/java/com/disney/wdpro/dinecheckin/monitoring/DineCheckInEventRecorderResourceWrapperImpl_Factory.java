package com.disney.wdpro.dinecheckin.monitoring;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInEventRecorderResourceWrapperImpl_Factory implements e<DineCheckInEventRecorderResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private DineCheckInEventRecorderResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static DineCheckInEventRecorderResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new DineCheckInEventRecorderResourceWrapperImpl_Factory(jVar);
    }

    public static DineCheckInEventRecorderResourceWrapperImpl newInstance(Context context) {
        return new DineCheckInEventRecorderResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInEventRecorderResourceWrapperImpl m141get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
