package com.disney.wdpro.recommender.domain.usecases;

import com.disney.wdpro.recommender.cms.virtual_queue_content.RecommenderVirtualQueueContentRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderVQStatusUseCaseImpl_Factory implements e<RecommenderVQStatusUseCaseImpl> {
    private final j<RecommenderVirtualQueueContentRepository> vqContentRepositoryProvider;

    private RecommenderVQStatusUseCaseImpl_Factory(j<RecommenderVirtualQueueContentRepository> jVar) {
        this.vqContentRepositoryProvider = jVar;
    }

    public static RecommenderVQStatusUseCaseImpl_Factory create(j<RecommenderVirtualQueueContentRepository> jVar) {
        return new RecommenderVQStatusUseCaseImpl_Factory(jVar);
    }

    public static RecommenderVQStatusUseCaseImpl newInstance(RecommenderVirtualQueueContentRepository recommenderVirtualQueueContentRepository) {
        return new RecommenderVQStatusUseCaseImpl(recommenderVirtualQueueContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderVQStatusUseCaseImpl m316get() {
        return newInstance((RecommenderVirtualQueueContentRepository) this.vqContentRepositoryProvider.get());
    }
}
