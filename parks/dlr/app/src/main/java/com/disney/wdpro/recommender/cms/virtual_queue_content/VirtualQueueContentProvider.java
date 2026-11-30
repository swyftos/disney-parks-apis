package com.disney.wdpro.recommender.cms.virtual_queue_content;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u0003H&JE\u0010\u0005\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\fJ,\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/cms/virtual_queue_content/VirtualQueueContentProvider;", "", "groupDisplayName", "", "contentId", "joinDeeplink", "groupingType", "groupingIdentifier", "isAnonymous", "", "isPlanningPartyPreselectionEnabled", "completionDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Ljava/lang/String;", "pnoOrDowntimeContent", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/VQDowntimeStatus;", "isQueueInDowntime", "isSummoned", "isPositionImpactedByPno", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VirtualQueueContentProvider {
    @NotNull
    String groupDisplayName(@Nullable String contentId, @NotNull String groupDisplayName);

    @NotNull
    String joinDeeplink(@Nullable String contentId, @NotNull String groupingType, @NotNull String groupingIdentifier, @Nullable Boolean isAnonymous, @Nullable Boolean isPlanningPartyPreselectionEnabled, @Nullable String completionDeeplink);

    @Nullable
    VQDowntimeStatus pnoOrDowntimeContent(@Nullable String contentId, boolean isQueueInDowntime, boolean isSummoned, boolean isPositionImpactedByPno);
}
