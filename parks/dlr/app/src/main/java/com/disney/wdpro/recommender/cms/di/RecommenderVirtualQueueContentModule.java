package com.disney.wdpro.recommender.cms.di;

import com.disney.wdpro.recommender.cms.virtual_queue_content.VQDowntimeStatus;
import com.disney.wdpro.recommender.cms.virtual_queue_content.VirtualQueueContentProvider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/cms/di/RecommenderVirtualQueueContentModule;", "", "<init>", "()V", "providesVirtualQueueContent", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/VirtualQueueContentProvider;", "providesVirtualQueueContent$recommender_cms_release", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderVirtualQueueContentModule {
    @Singleton
    @NotNull
    public final VirtualQueueContentProvider providesVirtualQueueContent$recommender_cms_release() {
        return new VirtualQueueContentProvider() { // from class: com.disney.wdpro.recommender.cms.di.RecommenderVirtualQueueContentModule$providesVirtualQueueContent$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
            @Override // com.disney.wdpro.recommender.cms.virtual_queue_content.VirtualQueueContentProvider
            public String groupDisplayName(String contentId, String groupDisplayName) throws NotImplementedError {
                Intrinsics.checkNotNullParameter(groupDisplayName, "groupDisplayName");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
            @Override // com.disney.wdpro.recommender.cms.virtual_queue_content.VirtualQueueContentProvider
            public String joinDeeplink(String contentId, String groupingType, String groupingIdentifier, Boolean isAnonymous, Boolean isPlanningPartyPreselectionEnabled, String completionDeeplink) throws NotImplementedError {
                Intrinsics.checkNotNullParameter(groupingType, "groupingType");
                Intrinsics.checkNotNullParameter(groupingIdentifier, "groupingIdentifier");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            @Override // com.disney.wdpro.recommender.cms.virtual_queue_content.VirtualQueueContentProvider
            public VQDowntimeStatus pnoOrDowntimeContent(String contentId, boolean isQueueInDowntime, boolean isSummoned, boolean isPositionImpactedByPno) {
                if (isPositionImpactedByPno && !isSummoned) {
                    return new VQDowntimeStatus("COPY {placeholder} may impact your wait time.", "&#57972;", "Fireworks performances", "//www.disney.com");
                }
                if (isQueueInDowntime && isSummoned) {
                    return new VQDowntimeStatus("COPY This experience is temporarily closed. We'll update you when we're able to accommodate your group.", "&#57920;", null, null, 12, null);
                }
                return null;
            }
        };
    }
}
