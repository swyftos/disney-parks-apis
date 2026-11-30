package com.disney.wdpro.dine.mvvm.dfm;

import com.disney.wdpro.dine.service.manager.cms.DineCMSManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineDownScreenViewModel_Factory implements e<DineDownScreenViewModel> {
    private final j<DineCMSManager> dineCmsManagerProvider;

    private DineDownScreenViewModel_Factory(j<DineCMSManager> jVar) {
        this.dineCmsManagerProvider = jVar;
    }

    public static DineDownScreenViewModel_Factory create(j<DineCMSManager> jVar) {
        return new DineDownScreenViewModel_Factory(jVar);
    }

    public static DineDownScreenViewModel newInstance(DineCMSManager dineCMSManager) {
        return new DineDownScreenViewModel(dineCMSManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineDownScreenViewModel m285get() {
        return newInstance((DineCMSManager) this.dineCmsManagerProvider.get());
    }
}
