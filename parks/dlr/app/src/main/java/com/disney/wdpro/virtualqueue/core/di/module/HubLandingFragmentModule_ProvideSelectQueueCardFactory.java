package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCard;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class HubLandingFragmentModule_ProvideSelectQueueCardFactory implements e<SelectQueueCard> {
    private final HubLandingFragmentModule module;

    private HubLandingFragmentModule_ProvideSelectQueueCardFactory(HubLandingFragmentModule hubLandingFragmentModule) {
        this.module = hubLandingFragmentModule;
    }

    public static HubLandingFragmentModule_ProvideSelectQueueCardFactory create(HubLandingFragmentModule hubLandingFragmentModule) {
        return new HubLandingFragmentModule_ProvideSelectQueueCardFactory(hubLandingFragmentModule);
    }

    public static SelectQueueCard provideSelectQueueCard(HubLandingFragmentModule hubLandingFragmentModule) {
        return (SelectQueueCard) i.e(hubLandingFragmentModule.provideSelectQueueCard());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectQueueCard m129get() {
        return provideSelectQueueCard(this.module);
    }
}
