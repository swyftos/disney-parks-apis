package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueContentProviderImpl_Factory implements e<VirtualQueueContentProviderImpl> {
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueContentProviderImpl_Factory(j<VirtualQueueThemer> jVar) {
        this.vqThemerProvider = jVar;
    }

    public static VirtualQueueContentProviderImpl_Factory create(j<VirtualQueueThemer> jVar) {
        return new VirtualQueueContentProviderImpl_Factory(jVar);
    }

    public static VirtualQueueContentProviderImpl newInstance(VirtualQueueThemer virtualQueueThemer) {
        return new VirtualQueueContentProviderImpl(virtualQueueThemer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueContentProviderImpl m166get() {
        return newInstance((VirtualQueueThemer) this.vqThemerProvider.get());
    }
}
