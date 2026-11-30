package com.disney.wdpro.virtualqueue.core.viewmodels;

import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class HubLandingViewModel_MembersInjector implements b<HubLandingViewModel> {
    private final j<VirtualQueueManager> virtualQueueManagerProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private HubLandingViewModel_MembersInjector(j<VirtualQueueManager> jVar, j<VirtualQueueThemer> jVar2) {
        this.virtualQueueManagerProvider = jVar;
        this.vqThemerProvider = jVar2;
    }

    public static b<HubLandingViewModel> create(j<VirtualQueueManager> jVar, j<VirtualQueueThemer> jVar2) {
        return new HubLandingViewModel_MembersInjector(jVar, jVar2);
    }

    public static void injectVirtualQueueManager(HubLandingViewModel hubLandingViewModel, VirtualQueueManager virtualQueueManager) {
        hubLandingViewModel.virtualQueueManager = virtualQueueManager;
    }

    public static void injectVqThemer(HubLandingViewModel hubLandingViewModel, VirtualQueueThemer virtualQueueThemer) {
        hubLandingViewModel.vqThemer = virtualQueueThemer;
    }

    public void injectMembers(HubLandingViewModel hubLandingViewModel) {
        injectVirtualQueueManager(hubLandingViewModel, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVqThemer(hubLandingViewModel, (VirtualQueueThemer) this.vqThemerProvider.get());
    }
}
