package com.disney.wdpro.recommender.cms.di;

import com.disney.wdpro.recommender.cms.virtual_queue_content.RecommenderVirtualQueueContentRepository;
import com.disney.wdpro.recommender.cms.virtual_queue_content.RecommenderVirtualQueueContentRepositoryImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/di/RecommenderVirtualQueueContentRepositoryBinding;", "", "<init>", "()V", "provideRecommenderVirtualQueueContentRepository", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueContentRepository;", "impl", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueContentRepositoryImpl;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RecommenderVirtualQueueContentRepositoryBinding {
    @NotNull
    public abstract RecommenderVirtualQueueContentRepository provideRecommenderVirtualQueueContentRepository(@NotNull RecommenderVirtualQueueContentRepositoryImpl impl);
}
