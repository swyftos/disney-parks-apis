package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import gp.y;
import jm0.e;
import jm0.j;
import oo.e0;
import oo.m;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortFacilitiesUIManagerImpl_Factory implements e<ResortFacilitiesUIManagerImpl> {
    private final j<Executor> executorProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final j<y> finderItemSorterProvider;
    private final j<e0> schedulesRepositoryProvider;

    private ResortFacilitiesUIManagerImpl_Factory(j<m> jVar, j<e0> jVar2, j<com.disney.wdpro.facilityui.manager.m> jVar3, j<y> jVar4, j<Executor> jVar5) {
        this.facilityRepositoryProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
        this.facilityTypeContainerProvider = jVar3;
        this.finderItemSorterProvider = jVar4;
        this.executorProvider = jVar5;
    }

    public static ResortFacilitiesUIManagerImpl_Factory create(j<m> jVar, j<e0> jVar2, j<com.disney.wdpro.facilityui.manager.m> jVar3, j<y> jVar4, j<Executor> jVar5) {
        return new ResortFacilitiesUIManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ResortFacilitiesUIManagerImpl newInstance(m mVar, e0 e0Var, com.disney.wdpro.facilityui.manager.m mVar2, y yVar, Executor executor) {
        return new ResortFacilitiesUIManagerImpl(mVar, e0Var, mVar2, yVar, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortFacilitiesUIManagerImpl m334get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (e0) this.schedulesRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get(), (y) this.finderItemSorterProvider.get(), (Executor) this.executorProvider.get());
    }
}
