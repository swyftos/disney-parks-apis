package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineCommonActivityModule_ProvideDineDateTimeResourceWrapperFactory implements e<DineDateTimeResourceWrapper> {
    private final j<DineDateTimeResourceWrapperImpl> dineDateTimeResourceWrapperImplProvider;
    private final DineCommonActivityModule module;

    private DineCommonActivityModule_ProvideDineDateTimeResourceWrapperFactory(DineCommonActivityModule dineCommonActivityModule, j<DineDateTimeResourceWrapperImpl> jVar) {
        this.module = dineCommonActivityModule;
        this.dineDateTimeResourceWrapperImplProvider = jVar;
    }

    public static DineCommonActivityModule_ProvideDineDateTimeResourceWrapperFactory create(DineCommonActivityModule dineCommonActivityModule, j<DineDateTimeResourceWrapperImpl> jVar) {
        return new DineCommonActivityModule_ProvideDineDateTimeResourceWrapperFactory(dineCommonActivityModule, jVar);
    }

    public static DineDateTimeResourceWrapper provideDineDateTimeResourceWrapper(DineCommonActivityModule dineCommonActivityModule, DineDateTimeResourceWrapperImpl dineDateTimeResourceWrapperImpl) {
        return (DineDateTimeResourceWrapper) i.e(dineCommonActivityModule.provideDineDateTimeResourceWrapper(dineDateTimeResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineDateTimeResourceWrapper m324get() {
        return provideDineDateTimeResourceWrapper(this.module, (DineDateTimeResourceWrapperImpl) this.dineDateTimeResourceWrapperImplProvider.get());
    }
}
