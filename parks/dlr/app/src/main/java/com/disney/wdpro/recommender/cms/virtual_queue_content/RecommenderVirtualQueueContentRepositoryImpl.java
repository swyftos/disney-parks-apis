package com.disney.wdpro.recommender.cms.virtual_queue_content;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueContentRepositoryImpl;", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueContentRepository;", "virtualQueueContent", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/VirtualQueueContentProvider;", "<init>", "(Lcom/disney/wdpro/recommender/cms/virtual_queue_content/VirtualQueueContentProvider;)V", "getVQStatusMessage", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueStatusContent;", "isQueueInDowntime", "", "contentId", "", "isSummoned", "isPositionImpactedByPno", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderVirtualQueueContentRepositoryImpl implements RecommenderVirtualQueueContentRepository {

    @NotNull
    private final VirtualQueueContentProvider virtualQueueContent;

    @Inject
    public RecommenderVirtualQueueContentRepositoryImpl(@NotNull VirtualQueueContentProvider virtualQueueContentProvider) {
        Intrinsics.checkNotNullParameter(virtualQueueContentProvider, "virtualQueueContent");
        this.virtualQueueContent = virtualQueueContentProvider;
    }

    @Override // com.disney.wdpro.recommender.cms.virtual_queue_content.RecommenderVirtualQueueContentRepository
    @Nullable
    public RecommenderVirtualQueueStatusContent getVQStatusMessage(boolean isQueueInDowntime, @Nullable String contentId, boolean isSummoned, boolean isPositionImpactedByPno) {
        String placeholderUrl;
        VQDowntimeStatus vQDowntimeStatusPnoOrDowntimeContent = this.virtualQueueContent.pnoOrDowntimeContent(contentId, isQueueInDowntime, isSummoned, isPositionImpactedByPno);
        RecommenderVirtualQueueStatusContent.RecommenderPlaceholder recommenderPlaceholder = null;
        if (vQDowntimeStatusPnoOrDowntimeContent == null) {
            return null;
        }
        String message = vQDowntimeStatusPnoOrDowntimeContent.getMessage();
        String peptasiaIcon = vQDowntimeStatusPnoOrDowntimeContent.getPeptasiaIcon();
        String placeholderText = vQDowntimeStatusPnoOrDowntimeContent.getPlaceholderText();
        if (placeholderText != null && placeholderText.length() != 0 && (placeholderUrl = vQDowntimeStatusPnoOrDowntimeContent.getPlaceholderUrl()) != null && placeholderUrl.length() != 0) {
            String placeholderText2 = vQDowntimeStatusPnoOrDowntimeContent.getPlaceholderText();
            if (placeholderText2 == null) {
                placeholderText2 = "";
            }
            String placeholderUrl2 = vQDowntimeStatusPnoOrDowntimeContent.getPlaceholderUrl();
            recommenderPlaceholder = new RecommenderVirtualQueueStatusContent.RecommenderPlaceholder(placeholderText2, placeholderUrl2 != null ? placeholderUrl2 : "");
        }
        return new RecommenderVirtualQueueStatusContent(message, peptasiaIcon, recommenderPlaceholder);
    }
}
