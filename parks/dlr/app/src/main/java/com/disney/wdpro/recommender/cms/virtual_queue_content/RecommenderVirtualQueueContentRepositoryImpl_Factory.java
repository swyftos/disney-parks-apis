package com.disney.wdpro.recommender.cms.virtual_queue_content;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderVirtualQueueContentRepositoryImpl_Factory implements e<RecommenderVirtualQueueContentRepositoryImpl> {
    private final j<VirtualQueueContentProvider> virtualQueueContentProvider;

    private RecommenderVirtualQueueContentRepositoryImpl_Factory(j<VirtualQueueContentProvider> jVar) {
        this.virtualQueueContentProvider = jVar;
    }

    public static RecommenderVirtualQueueContentRepositoryImpl_Factory create(j<VirtualQueueContentProvider> jVar) {
        return new RecommenderVirtualQueueContentRepositoryImpl_Factory(jVar);
    }

    public static RecommenderVirtualQueueContentRepositoryImpl newInstance(VirtualQueueContentProvider virtualQueueContentProvider) {
        return new RecommenderVirtualQueueContentRepositoryImpl(virtualQueueContentProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderVirtualQueueContentRepositoryImpl m40get() {
        return newInstance((VirtualQueueContentProvider) this.virtualQueueContentProvider.get());
    }
}
