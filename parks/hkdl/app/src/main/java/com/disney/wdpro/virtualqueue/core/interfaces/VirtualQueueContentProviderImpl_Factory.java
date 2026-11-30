package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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
    public VirtualQueueContentProviderImpl m183get() {
        return newInstance((VirtualQueueThemer) this.vqThemerProvider.get());
    }
}
