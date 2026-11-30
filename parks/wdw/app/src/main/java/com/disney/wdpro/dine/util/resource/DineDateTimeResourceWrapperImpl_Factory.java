package com.disney.wdpro.dine.util.resource;

import com.disney.wdpro.commons.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class DineDateTimeResourceWrapperImpl_Factory implements e<DineDateTimeResourceWrapperImpl> {
    private final j<DineDateTimeResourceContextWrapper> contextWrapperProvider;
    private final j<x> timeProvider;

    private DineDateTimeResourceWrapperImpl_Factory(j<DineDateTimeResourceContextWrapper> jVar, j<x> jVar2) {
        this.contextWrapperProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static DineDateTimeResourceWrapperImpl_Factory create(j<DineDateTimeResourceContextWrapper> jVar, j<x> jVar2) {
        return new DineDateTimeResourceWrapperImpl_Factory(jVar, jVar2);
    }

    public static DineDateTimeResourceWrapperImpl newInstance(DineDateTimeResourceContextWrapper dineDateTimeResourceContextWrapper, x xVar) {
        return new DineDateTimeResourceWrapperImpl(dineDateTimeResourceContextWrapper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineDateTimeResourceWrapperImpl m161get() {
        return newInstance((DineDateTimeResourceContextWrapper) this.contextWrapperProvider.get(), (x) this.timeProvider.get());
    }
}
