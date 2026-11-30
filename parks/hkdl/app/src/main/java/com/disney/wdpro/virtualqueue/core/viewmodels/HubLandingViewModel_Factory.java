package com.disney.wdpro.virtualqueue.core.viewmodels;

import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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
    public HubLandingViewModel m192get() {
        HubLandingViewModel hubLandingViewModelNewInstance = newInstance();
        HubLandingViewModel_MembersInjector.injectVirtualQueueManager(hubLandingViewModelNewInstance, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        HubLandingViewModel_MembersInjector.injectVqThemer(hubLandingViewModelNewInstance, (VirtualQueueThemer) this.vqThemerProvider.get());
        return hubLandingViewModelNewInstance;
    }
}
