package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapperImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideEventRecordersResourceWrapperFactory implements tk0.e<DineCheckInEventRecorderResourceWrapper> {
    private final j<DineCheckInEventRecorderResourceWrapperImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideEventRecordersResourceWrapperFactory(DineCheckInModule dineCheckInModule, j<DineCheckInEventRecorderResourceWrapperImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvideEventRecordersResourceWrapperFactory create(DineCheckInModule dineCheckInModule, j<DineCheckInEventRecorderResourceWrapperImpl> jVar) {
        return new DineCheckInModule_ProvideEventRecordersResourceWrapperFactory(dineCheckInModule, jVar);
    }

    public static DineCheckInEventRecorderResourceWrapper provideEventRecordersResourceWrapper(DineCheckInModule dineCheckInModule, DineCheckInEventRecorderResourceWrapperImpl dineCheckInEventRecorderResourceWrapperImpl) {
        return (DineCheckInEventRecorderResourceWrapper) i.e(dineCheckInModule.provideEventRecordersResourceWrapper(dineCheckInEventRecorderResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInEventRecorderResourceWrapper m109get() {
        return provideEventRecordersResourceWrapper(this.module, (DineCheckInEventRecorderResourceWrapperImpl) this.implProvider.get());
    }
}
