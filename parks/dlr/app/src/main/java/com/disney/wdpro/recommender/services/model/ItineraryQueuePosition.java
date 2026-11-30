package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001FBÇ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0017HÆ\u0003JÎ\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020\u00072\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0003J\t\u0010D\u001a\u00020\nHÖ\u0001J\t\u0010E\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u0006\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010#\u001a\u0004\b%\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010#\u001a\u0004\b'\u0010\"R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u000f\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010#\u001a\u0004\b+\u0010\"R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u0014\u0010\u001eR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006G"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition;", "Ljava/io/Serializable;", "queue", "Lcom/disney/wdpro/recommender/services/model/Queue;", "positionIdHash", "", "isReleased", "", "estimatedReturnTime", "waitTimeUponReturn", "", RecommenderServiceConstants.QUEUE_ID, "progress", "boardingGroupDisplayName", "boardingGroup", "isSummoned", "expiresAt", "boardingGroupType", "Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;", "waitTime", "isExpired", "redeemedAt", "vqPositionDisplayFields", "Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition$VQPositionDisplayFields;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/Queue;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition$VQPositionDisplayFields;)V", "getQueue", "()Lcom/disney/wdpro/recommender/services/model/Queue;", "getPositionIdHash", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEstimatedReturnTime", "getWaitTimeUponReturn", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getQueueId", "getProgress", "getBoardingGroupDisplayName", "getBoardingGroup", "getExpiresAt", "getBoardingGroupType", "()Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;", "getWaitTime", "getRedeemedAt", "getVqPositionDisplayFields", "()Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition$VQPositionDisplayFields;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Lcom/disney/wdpro/recommender/services/model/Queue;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition$VQPositionDisplayFields;)Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition;", "equals", "other", "", "hashCode", "toString", "VQPositionDisplayFields", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ItineraryQueuePosition implements Serializable {

    @Nullable
    private final Integer boardingGroup;

    @Nullable
    private final String boardingGroupDisplayName;

    @Nullable
    private final QueueBoardingGroupType boardingGroupType;

    @Nullable
    private final String estimatedReturnTime;

    @Nullable
    private final String expiresAt;

    @Nullable
    private final Boolean isExpired;

    @Nullable
    private final Boolean isReleased;

    @Nullable
    private final Boolean isSummoned;

    @Nullable
    private final String positionIdHash;

    @Nullable
    private final Integer progress;

    @Nullable
    private final Queue queue;

    @Nullable
    private final String queueId;

    @Nullable
    private final String redeemedAt;

    @Nullable
    private final VQPositionDisplayFields vqPositionDisplayFields;

    @Nullable
    private final Integer waitTime;

    @Nullable
    private final Integer waitTimeUponReturn;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition$VQPositionDisplayFields;", "Ljava/io/Serializable;", "isImpactedByPno", "", "showDowntimeAlert", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShowDowntimeAlert", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition$VQPositionDisplayFields;", "equals", "other", "", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class VQPositionDisplayFields implements Serializable {

        @Nullable
        private final Boolean isImpactedByPno;

        @Nullable
        private final Boolean showDowntimeAlert;

        /* JADX WARN: Illegal instructions before constructor call */
        public VQPositionDisplayFields() {
            Boolean bool = null;
            this(bool, bool, 3, bool);
        }

        public static /* synthetic */ VQPositionDisplayFields copy$default(VQPositionDisplayFields vQPositionDisplayFields, Boolean bool, Boolean bool2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = vQPositionDisplayFields.isImpactedByPno;
            }
            if ((i & 2) != 0) {
                bool2 = vQPositionDisplayFields.showDowntimeAlert;
            }
            return vQPositionDisplayFields.copy(bool, bool2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsImpactedByPno() {
            return this.isImpactedByPno;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getShowDowntimeAlert() {
            return this.showDowntimeAlert;
        }

        @NotNull
        public final VQPositionDisplayFields copy(@Nullable Boolean isImpactedByPno, @Nullable Boolean showDowntimeAlert) {
            return new VQPositionDisplayFields(isImpactedByPno, showDowntimeAlert);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VQPositionDisplayFields)) {
                return false;
            }
            VQPositionDisplayFields vQPositionDisplayFields = (VQPositionDisplayFields) other;
            return Intrinsics.areEqual(this.isImpactedByPno, vQPositionDisplayFields.isImpactedByPno) && Intrinsics.areEqual(this.showDowntimeAlert, vQPositionDisplayFields.showDowntimeAlert);
        }

        @Nullable
        public final Boolean getShowDowntimeAlert() {
            return this.showDowntimeAlert;
        }

        public int hashCode() {
            Boolean bool = this.isImpactedByPno;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.showDowntimeAlert;
            return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
        }

        @Nullable
        public final Boolean isImpactedByPno() {
            return this.isImpactedByPno;
        }

        @NotNull
        public String toString() {
            return "VQPositionDisplayFields(isImpactedByPno=" + this.isImpactedByPno + ", showDowntimeAlert=" + this.showDowntimeAlert + ")";
        }

        public VQPositionDisplayFields(@Nullable Boolean bool, @Nullable Boolean bool2) {
            this.isImpactedByPno = bool;
            this.showDowntimeAlert = bool2;
        }

        public /* synthetic */ VQPositionDisplayFields(Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2);
        }
    }

    public ItineraryQueuePosition() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Queue getQueue() {
        return this.queue;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsSummoned() {
        return this.isSummoned;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getExpiresAt() {
        return this.expiresAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final QueueBoardingGroupType getBoardingGroupType() {
        return this.boardingGroupType;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getIsExpired() {
        return this.isExpired;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRedeemedAt() {
        return this.redeemedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final VQPositionDisplayFields getVqPositionDisplayFields() {
        return this.vqPositionDisplayFields;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPositionIdHash() {
        return this.positionIdHash;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsReleased() {
        return this.isReleased;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEstimatedReturnTime() {
        return this.estimatedReturnTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getWaitTimeUponReturn() {
        return this.waitTimeUponReturn;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getProgress() {
        return this.progress;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBoardingGroupDisplayName() {
        return this.boardingGroupDisplayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getBoardingGroup() {
        return this.boardingGroup;
    }

    @NotNull
    public final ItineraryQueuePosition copy(@Nullable Queue queue, @Nullable String positionIdHash, @Nullable Boolean isReleased, @Nullable String estimatedReturnTime, @Nullable Integer waitTimeUponReturn, @Nullable String queueId, @Nullable Integer progress, @Nullable String boardingGroupDisplayName, @Nullable Integer boardingGroup, @Nullable Boolean isSummoned, @Nullable String expiresAt, @Nullable QueueBoardingGroupType boardingGroupType, @Nullable Integer waitTime, @Nullable Boolean isExpired, @Nullable String redeemedAt, @Nullable VQPositionDisplayFields vqPositionDisplayFields) {
        return new ItineraryQueuePosition(queue, positionIdHash, isReleased, estimatedReturnTime, waitTimeUponReturn, queueId, progress, boardingGroupDisplayName, boardingGroup, isSummoned, expiresAt, boardingGroupType, waitTime, isExpired, redeemedAt, vqPositionDisplayFields);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryQueuePosition)) {
            return false;
        }
        ItineraryQueuePosition itineraryQueuePosition = (ItineraryQueuePosition) other;
        return Intrinsics.areEqual(this.queue, itineraryQueuePosition.queue) && Intrinsics.areEqual(this.positionIdHash, itineraryQueuePosition.positionIdHash) && Intrinsics.areEqual(this.isReleased, itineraryQueuePosition.isReleased) && Intrinsics.areEqual(this.estimatedReturnTime, itineraryQueuePosition.estimatedReturnTime) && Intrinsics.areEqual(this.waitTimeUponReturn, itineraryQueuePosition.waitTimeUponReturn) && Intrinsics.areEqual(this.queueId, itineraryQueuePosition.queueId) && Intrinsics.areEqual(this.progress, itineraryQueuePosition.progress) && Intrinsics.areEqual(this.boardingGroupDisplayName, itineraryQueuePosition.boardingGroupDisplayName) && Intrinsics.areEqual(this.boardingGroup, itineraryQueuePosition.boardingGroup) && Intrinsics.areEqual(this.isSummoned, itineraryQueuePosition.isSummoned) && Intrinsics.areEqual(this.expiresAt, itineraryQueuePosition.expiresAt) && this.boardingGroupType == itineraryQueuePosition.boardingGroupType && Intrinsics.areEqual(this.waitTime, itineraryQueuePosition.waitTime) && Intrinsics.areEqual(this.isExpired, itineraryQueuePosition.isExpired) && Intrinsics.areEqual(this.redeemedAt, itineraryQueuePosition.redeemedAt) && Intrinsics.areEqual(this.vqPositionDisplayFields, itineraryQueuePosition.vqPositionDisplayFields);
    }

    @Nullable
    public final Integer getBoardingGroup() {
        return this.boardingGroup;
    }

    @Nullable
    public final String getBoardingGroupDisplayName() {
        return this.boardingGroupDisplayName;
    }

    @Nullable
    public final QueueBoardingGroupType getBoardingGroupType() {
        return this.boardingGroupType;
    }

    @Nullable
    public final String getEstimatedReturnTime() {
        return this.estimatedReturnTime;
    }

    @Nullable
    public final String getExpiresAt() {
        return this.expiresAt;
    }

    @Nullable
    public final String getPositionIdHash() {
        return this.positionIdHash;
    }

    @Nullable
    public final Integer getProgress() {
        return this.progress;
    }

    @Nullable
    public final Queue getQueue() {
        return this.queue;
    }

    @Nullable
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    public final String getRedeemedAt() {
        return this.redeemedAt;
    }

    @Nullable
    public final VQPositionDisplayFields getVqPositionDisplayFields() {
        return this.vqPositionDisplayFields;
    }

    @Nullable
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    public final Integer getWaitTimeUponReturn() {
        return this.waitTimeUponReturn;
    }

    public int hashCode() {
        Queue queue = this.queue;
        int iHashCode = (queue == null ? 0 : queue.hashCode()) * 31;
        String str = this.positionIdHash;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isReleased;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.estimatedReturnTime;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.waitTimeUponReturn;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.queueId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.progress;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.boardingGroupDisplayName;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.boardingGroup;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool2 = this.isSummoned;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.expiresAt;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        QueueBoardingGroupType queueBoardingGroupType = this.boardingGroupType;
        int iHashCode12 = (iHashCode11 + (queueBoardingGroupType == null ? 0 : queueBoardingGroupType.hashCode())) * 31;
        Integer num4 = this.waitTime;
        int iHashCode13 = (iHashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool3 = this.isExpired;
        int iHashCode14 = (iHashCode13 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str6 = this.redeemedAt;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        VQPositionDisplayFields vQPositionDisplayFields = this.vqPositionDisplayFields;
        return iHashCode15 + (vQPositionDisplayFields != null ? vQPositionDisplayFields.hashCode() : 0);
    }

    @Nullable
    public final Boolean isExpired() {
        return this.isExpired;
    }

    @Nullable
    public final Boolean isReleased() {
        return this.isReleased;
    }

    @Nullable
    public final Boolean isSummoned() {
        return this.isSummoned;
    }

    @NotNull
    public String toString() {
        return "ItineraryQueuePosition(queue=" + this.queue + ", positionIdHash=" + this.positionIdHash + ", isReleased=" + this.isReleased + ", estimatedReturnTime=" + this.estimatedReturnTime + ", waitTimeUponReturn=" + this.waitTimeUponReturn + ", queueId=" + this.queueId + ", progress=" + this.progress + ", boardingGroupDisplayName=" + this.boardingGroupDisplayName + ", boardingGroup=" + this.boardingGroup + ", isSummoned=" + this.isSummoned + ", expiresAt=" + this.expiresAt + ", boardingGroupType=" + this.boardingGroupType + ", waitTime=" + this.waitTime + ", isExpired=" + this.isExpired + ", redeemedAt=" + this.redeemedAt + ", vqPositionDisplayFields=" + this.vqPositionDisplayFields + ")";
    }

    public ItineraryQueuePosition(@Nullable Queue queue, @Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable Integer num2, @Nullable String str4, @Nullable Integer num3, @Nullable Boolean bool2, @Nullable String str5, @Nullable QueueBoardingGroupType queueBoardingGroupType, @Nullable Integer num4, @Nullable Boolean bool3, @Nullable String str6, @Nullable VQPositionDisplayFields vQPositionDisplayFields) {
        this.queue = queue;
        this.positionIdHash = str;
        this.isReleased = bool;
        this.estimatedReturnTime = str2;
        this.waitTimeUponReturn = num;
        this.queueId = str3;
        this.progress = num2;
        this.boardingGroupDisplayName = str4;
        this.boardingGroup = num3;
        this.isSummoned = bool2;
        this.expiresAt = str5;
        this.boardingGroupType = queueBoardingGroupType;
        this.waitTime = num4;
        this.isExpired = bool3;
        this.redeemedAt = str6;
        this.vqPositionDisplayFields = vQPositionDisplayFields;
    }

    public /* synthetic */ ItineraryQueuePosition(Queue queue, String str, Boolean bool, String str2, Integer num, String str3, Integer num2, String str4, Integer num3, Boolean bool2, String str5, QueueBoardingGroupType queueBoardingGroupType, Integer num4, Boolean bool3, String str6, VQPositionDisplayFields vQPositionDisplayFields, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : queue, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : num3, (i & 512) != 0 ? null : bool2, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : str5, (i & 2048) != 0 ? null : queueBoardingGroupType, (i & 4096) != 0 ? null : num4, (i & 8192) != 0 ? null : bool3, (i & 16384) != 0 ? null : str6, (i & 32768) != 0 ? null : vQPositionDisplayFields);
    }
}
