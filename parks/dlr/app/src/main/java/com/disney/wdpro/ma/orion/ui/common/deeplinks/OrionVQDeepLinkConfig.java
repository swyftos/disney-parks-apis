package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifierType;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010B!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig;", "", ServicesConstants.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifierType;", "deepLinkTemplate", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifierType;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifierType;", "getDeepLinkTemplate", "()Ljava/lang/String;", "getCompletionDeepLink", "JoinSingleVQ", "JoinMultipleVQ", "JoinHubVQ", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig$JoinHubVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig$JoinMultipleVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig$JoinSingleVQ;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionVQDeepLinkConfig {
    public static final int $stable = 0;

    @NotNull
    private final String completionDeepLink;

    @NotNull
    private final String deepLinkTemplate;

    @NotNull
    private final OrionVirtualQueueGroupingIdentifierType type;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig$JoinHubVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig;", "hubId", "", "deepLinkTemplate", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHubId", "()Ljava/lang/String;", "getDeepLinkTemplate", "getCompletionDeepLink", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JoinHubVQ extends OrionVQDeepLinkConfig {
        public static final int $stable = 0;

        @NotNull
        private final String completionDeepLink;

        @NotNull
        private final String deepLinkTemplate;

        @NotNull
        private final String hubId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JoinHubVQ(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(OrionVirtualQueueGroupingIdentifierType.HUB, str2, str3, null);
            Intrinsics.checkNotNullParameter(str, "hubId");
            Intrinsics.checkNotNullParameter(str2, "deepLinkTemplate");
            Intrinsics.checkNotNullParameter(str3, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
            this.hubId = str;
            this.deepLinkTemplate = str2;
            this.completionDeepLink = str3;
        }

        public static /* synthetic */ JoinHubVQ copy$default(JoinHubVQ joinHubVQ, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = joinHubVQ.hubId;
            }
            if ((i & 2) != 0) {
                str2 = joinHubVQ.deepLinkTemplate;
            }
            if ((i & 4) != 0) {
                str3 = joinHubVQ.completionDeepLink;
            }
            return joinHubVQ.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHubId() {
            return this.hubId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDeepLinkTemplate() {
            return this.deepLinkTemplate;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final JoinHubVQ copy(@NotNull String hubId, @NotNull String deepLinkTemplate, @NotNull String completionDeepLink) {
            Intrinsics.checkNotNullParameter(hubId, "hubId");
            Intrinsics.checkNotNullParameter(deepLinkTemplate, "deepLinkTemplate");
            Intrinsics.checkNotNullParameter(completionDeepLink, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
            return new JoinHubVQ(hubId, deepLinkTemplate, completionDeepLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JoinHubVQ)) {
                return false;
            }
            JoinHubVQ joinHubVQ = (JoinHubVQ) other;
            return Intrinsics.areEqual(this.hubId, joinHubVQ.hubId) && Intrinsics.areEqual(this.deepLinkTemplate, joinHubVQ.deepLinkTemplate) && Intrinsics.areEqual(this.completionDeepLink, joinHubVQ.completionDeepLink);
        }

        @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionVQDeepLinkConfig
        @NotNull
        public String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionVQDeepLinkConfig
        @NotNull
        public String getDeepLinkTemplate() {
            return this.deepLinkTemplate;
        }

        @NotNull
        public final String getHubId() {
            return this.hubId;
        }

        public int hashCode() {
            return (((this.hubId.hashCode() * 31) + this.deepLinkTemplate.hashCode()) * 31) + this.completionDeepLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "JoinHubVQ(hubId=" + this.hubId + ", deepLinkTemplate=" + this.deepLinkTemplate + ", completionDeepLink=" + this.completionDeepLink + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig$JoinMultipleVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig;", "parkId", "", "deepLinkTemplate", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "getDeepLinkTemplate", "getCompletionDeepLink", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JoinMultipleVQ extends OrionVQDeepLinkConfig {
        public static final int $stable = 0;

        @NotNull
        private final String completionDeepLink;

        @NotNull
        private final String deepLinkTemplate;

        @NotNull
        private final String parkId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JoinMultipleVQ(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(OrionVirtualQueueGroupingIdentifierType.MULTIPLE, str2, str3, null);
            Intrinsics.checkNotNullParameter(str, "parkId");
            Intrinsics.checkNotNullParameter(str2, "deepLinkTemplate");
            Intrinsics.checkNotNullParameter(str3, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
            this.parkId = str;
            this.deepLinkTemplate = str2;
            this.completionDeepLink = str3;
        }

        public static /* synthetic */ JoinMultipleVQ copy$default(JoinMultipleVQ joinMultipleVQ, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = joinMultipleVQ.parkId;
            }
            if ((i & 2) != 0) {
                str2 = joinMultipleVQ.deepLinkTemplate;
            }
            if ((i & 4) != 0) {
                str3 = joinMultipleVQ.completionDeepLink;
            }
            return joinMultipleVQ.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDeepLinkTemplate() {
            return this.deepLinkTemplate;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final JoinMultipleVQ copy(@NotNull String parkId, @NotNull String deepLinkTemplate, @NotNull String completionDeepLink) {
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(deepLinkTemplate, "deepLinkTemplate");
            Intrinsics.checkNotNullParameter(completionDeepLink, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
            return new JoinMultipleVQ(parkId, deepLinkTemplate, completionDeepLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JoinMultipleVQ)) {
                return false;
            }
            JoinMultipleVQ joinMultipleVQ = (JoinMultipleVQ) other;
            return Intrinsics.areEqual(this.parkId, joinMultipleVQ.parkId) && Intrinsics.areEqual(this.deepLinkTemplate, joinMultipleVQ.deepLinkTemplate) && Intrinsics.areEqual(this.completionDeepLink, joinMultipleVQ.completionDeepLink);
        }

        @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionVQDeepLinkConfig
        @NotNull
        public String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionVQDeepLinkConfig
        @NotNull
        public String getDeepLinkTemplate() {
            return this.deepLinkTemplate;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            return (((this.parkId.hashCode() * 31) + this.deepLinkTemplate.hashCode()) * 31) + this.completionDeepLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "JoinMultipleVQ(parkId=" + this.parkId + ", deepLinkTemplate=" + this.deepLinkTemplate + ", completionDeepLink=" + this.completionDeepLink + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig$JoinSingleVQ;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig;", "queueId", "", "deepLinkTemplate", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "planningPartyPreselection", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getQueueId", "()Ljava/lang/String;", "getDeepLinkTemplate", "getCompletionDeepLink", "getPlanningPartyPreselection", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JoinSingleVQ extends OrionVQDeepLinkConfig {
        public static final int $stable = 0;

        @NotNull
        private final String completionDeepLink;

        @NotNull
        private final String deepLinkTemplate;

        @NotNull
        private final String planningPartyPreselection;

        @NotNull
        private final String queueId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JoinSingleVQ(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            super(OrionVirtualQueueGroupingIdentifierType.SINGLE, str2, str3, null);
            Intrinsics.checkNotNullParameter(str, "queueId");
            Intrinsics.checkNotNullParameter(str2, "deepLinkTemplate");
            Intrinsics.checkNotNullParameter(str3, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
            Intrinsics.checkNotNullParameter(str4, "planningPartyPreselection");
            this.queueId = str;
            this.deepLinkTemplate = str2;
            this.completionDeepLink = str3;
            this.planningPartyPreselection = str4;
        }

        public static /* synthetic */ JoinSingleVQ copy$default(JoinSingleVQ joinSingleVQ, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = joinSingleVQ.queueId;
            }
            if ((i & 2) != 0) {
                str2 = joinSingleVQ.deepLinkTemplate;
            }
            if ((i & 4) != 0) {
                str3 = joinSingleVQ.completionDeepLink;
            }
            if ((i & 8) != 0) {
                str4 = joinSingleVQ.planningPartyPreselection;
            }
            return joinSingleVQ.copy(str, str2, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQueueId() {
            return this.queueId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDeepLinkTemplate() {
            return this.deepLinkTemplate;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPlanningPartyPreselection() {
            return this.planningPartyPreselection;
        }

        @NotNull
        public final JoinSingleVQ copy(@NotNull String queueId, @NotNull String deepLinkTemplate, @NotNull String completionDeepLink, @NotNull String planningPartyPreselection) {
            Intrinsics.checkNotNullParameter(queueId, "queueId");
            Intrinsics.checkNotNullParameter(deepLinkTemplate, "deepLinkTemplate");
            Intrinsics.checkNotNullParameter(completionDeepLink, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
            Intrinsics.checkNotNullParameter(planningPartyPreselection, "planningPartyPreselection");
            return new JoinSingleVQ(queueId, deepLinkTemplate, completionDeepLink, planningPartyPreselection);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JoinSingleVQ)) {
                return false;
            }
            JoinSingleVQ joinSingleVQ = (JoinSingleVQ) other;
            return Intrinsics.areEqual(this.queueId, joinSingleVQ.queueId) && Intrinsics.areEqual(this.deepLinkTemplate, joinSingleVQ.deepLinkTemplate) && Intrinsics.areEqual(this.completionDeepLink, joinSingleVQ.completionDeepLink) && Intrinsics.areEqual(this.planningPartyPreselection, joinSingleVQ.planningPartyPreselection);
        }

        @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionVQDeepLinkConfig
        @NotNull
        public String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionVQDeepLinkConfig
        @NotNull
        public String getDeepLinkTemplate() {
            return this.deepLinkTemplate;
        }

        @NotNull
        public final String getPlanningPartyPreselection() {
            return this.planningPartyPreselection;
        }

        @NotNull
        public final String getQueueId() {
            return this.queueId;
        }

        public int hashCode() {
            return (((((this.queueId.hashCode() * 31) + this.deepLinkTemplate.hashCode()) * 31) + this.completionDeepLink.hashCode()) * 31) + this.planningPartyPreselection.hashCode();
        }

        @NotNull
        public String toString() {
            return "JoinSingleVQ(queueId=" + this.queueId + ", deepLinkTemplate=" + this.deepLinkTemplate + ", completionDeepLink=" + this.completionDeepLink + ", planningPartyPreselection=" + this.planningPartyPreselection + ")";
        }
    }

    public /* synthetic */ OrionVQDeepLinkConfig(OrionVirtualQueueGroupingIdentifierType orionVirtualQueueGroupingIdentifierType, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionVirtualQueueGroupingIdentifierType, str, str2);
    }

    @NotNull
    public String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    public String getDeepLinkTemplate() {
        return this.deepLinkTemplate;
    }

    @NotNull
    public final OrionVirtualQueueGroupingIdentifierType getType() {
        return this.type;
    }

    private OrionVQDeepLinkConfig(OrionVirtualQueueGroupingIdentifierType orionVirtualQueueGroupingIdentifierType, String str, String str2) {
        this.type = orionVirtualQueueGroupingIdentifierType;
        this.deepLinkTemplate = str;
        this.completionDeepLink = str2;
    }
}
