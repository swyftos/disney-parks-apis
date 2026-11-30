package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.MutateOrderStatusApi;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.MutateOrderStatusApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideMutateOrderStatusApiFactory implements e<MutateOrderStatusApi> {
    private final j<MutateOrderStatusApiImpl> implProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideMutateOrderStatusApiFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<MutateOrderStatusApiImpl> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.implProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideMutateOrderStatusApiFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<MutateOrderStatusApiImpl> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideMutateOrderStatusApiFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static MutateOrderStatusApi provideMutateOrderStatusApi(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, MutateOrderStatusApiImpl mutateOrderStatusApiImpl) {
        return (MutateOrderStatusApi) i.e(wasabiFoodPodOrderDetailModule.provideMutateOrderStatusApi(mutateOrderStatusApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MutateOrderStatusApi m337get() {
        return provideMutateOrderStatusApi(this.module, (MutateOrderStatusApiImpl) this.implProvider.get());
    }
}
