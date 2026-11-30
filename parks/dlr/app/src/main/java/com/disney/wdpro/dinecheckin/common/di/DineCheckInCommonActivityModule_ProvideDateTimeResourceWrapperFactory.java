package com.disney.wdpro.dinecheckin.common.di;

import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInCommonActivityModule_ProvideDateTimeResourceWrapperFactory implements e<DateTimeResourceWrapper> {
    private final j<DateTimeResourceWrapperImpl> dateTimeResourceWrapperImplProvider;
    private final DineCheckInCommonActivityModule module;

    private DineCheckInCommonActivityModule_ProvideDateTimeResourceWrapperFactory(DineCheckInCommonActivityModule dineCheckInCommonActivityModule, j<DateTimeResourceWrapperImpl> jVar) {
        this.module = dineCheckInCommonActivityModule;
        this.dateTimeResourceWrapperImplProvider = jVar;
    }

    public static DineCheckInCommonActivityModule_ProvideDateTimeResourceWrapperFactory create(DineCheckInCommonActivityModule dineCheckInCommonActivityModule, j<DateTimeResourceWrapperImpl> jVar) {
        return new DineCheckInCommonActivityModule_ProvideDateTimeResourceWrapperFactory(dineCheckInCommonActivityModule, jVar);
    }

    public static DateTimeResourceWrapper provideDateTimeResourceWrapper(DineCheckInCommonActivityModule dineCheckInCommonActivityModule, DateTimeResourceWrapperImpl dateTimeResourceWrapperImpl) {
        return (DateTimeResourceWrapper) i.e(dineCheckInCommonActivityModule.provideDateTimeResourceWrapper(dateTimeResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateTimeResourceWrapper m26get() {
        return provideDateTimeResourceWrapper(this.module, (DateTimeResourceWrapperImpl) this.dateTimeResourceWrapperImplProvider.get());
    }
}
