package com.disney.wdpro.virtualqueue.core.viewmodels;

import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class HubLandingViewModel_Factory implements e<HubLandingViewModel> {
    private final j<VirtualQueueManager> virtualQueueManagerProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private HubLandingViewModel_Factory(j<VirtualQueueManager> jVar, j<VirtualQueueThemer> jVar2) {
        this.virtualQueueManagerProvider = jVar;
        this.vqThemerProvider = jVar2;
    }

    public static HubLandingViewModel_Factory create(j<VirtualQueueManager> jVar, j<VirtualQueueThemer> jVar2) {
        return new HubLandingViewModel_Factory(jVar, jVar2);
    }

    public static HubLandingViewModel newInstance() {
        return new HubLandingViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HubLandingViewModel m175get() {
        HubLandingViewModel hubLandingViewModelNewInstance = newInstance();
        HubLandingViewModel_MembersInjector.injectVirtualQueueManager(hubLandingViewModelNewInstance, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        HubLandingViewModel_MembersInjector.injectVqThemer(hubLandingViewModelNewInstance, (VirtualQueueThemer) this.vqThemerProvider.get());
        return hubLandingViewModelNewInstance;
    }
}
