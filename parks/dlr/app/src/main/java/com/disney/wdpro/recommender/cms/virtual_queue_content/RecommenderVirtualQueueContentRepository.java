package com.disney.wdpro.recommender.cms.virtual_queue_content;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueContentRepository;", "", "getVQStatusMessage", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueStatusContent;", "isQueueInDowntime", "", "contentId", "", "isSummoned", "isPositionImpactedByPno", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderVirtualQueueContentRepository {
    @Nullable
    RecommenderVirtualQueueStatusContent getVQStatusMessage(boolean isQueueInDowntime, @Nullable String contentId, boolean isSummoned, boolean isPositionImpactedByPno);
}
