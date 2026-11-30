package com.disney.wdpro.recommender.services.model.virtualqueue;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.QueueBoardingGroupType;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0016\u00105\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00106\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00108\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00109\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010?\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010A\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010B\u001a\u0004\u0018\u00010\u0018HÆ\u0003JÔ\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020\f2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\bHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001b\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b$\u0010\"R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b%\u0010\"R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010'\u001a\u0004\b\u000b\u0010&R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b+\u0010\"R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b,\u0010\"R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010'\u001a\u0004\b\u0012\u0010&R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010'\u001a\u0004\b\u0013\u0010&R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b-\u0010\"R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102¨\u0006I"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/virtualqueue/VirtualQueuePosition;", "", RecommenderServiceConstants.QUEUE_ID, "", "positionIdHash", RecommenderServiceConstants.GUEST_IDS, "", RecommenderServiceConstants.ANONYMOUS_PARTY_SIZE, "", "progress", "boardingGroup", "isSummoned", "", "expiresAt", "boardingGroupType", "Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;", "waitTimeMin", "waitTimeMax", "isExpired", "isRedeemed", "summonedAt", "queuedAt", "", "queuedBy", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueuedByType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueuedByType;)V", "getQueueId", "()Ljava/lang/String;", "getPositionIdHash", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getAnonymousPartySize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getProgress", "getBoardingGroup", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExpiresAt", "getBoardingGroupType", "()Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;", "getWaitTimeMin", "getWaitTimeMax", "getSummonedAt", "getQueuedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getQueuedBy", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueuedByType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Lcom/disney/wdpro/recommender/services/model/virtualqueue/QueuedByType;)Lcom/disney/wdpro/recommender/services/model/virtualqueue/VirtualQueuePosition;", "equals", "other", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class VirtualQueuePosition {

    @Nullable
    private final Integer anonymousPartySize;

    @Nullable
    private final Integer boardingGroup;

    @Nullable
    private final QueueBoardingGroupType boardingGroupType;

    @Nullable
    private final String expiresAt;

    @Nullable
    private final String[] guestIds;

    @Nullable
    private final Boolean isExpired;

    @Nullable
    private final Boolean isRedeemed;

    @Nullable
    private final Boolean isSummoned;

    @Nullable
    private final String positionIdHash;

    @Nullable
    private final Integer progress;

    @Nullable
    private final String queueId;

    @Nullable
    private final Long queuedAt;

    @Nullable
    private final QueuedByType queuedBy;

    @Nullable
    private final Integer summonedAt;

    @Nullable
    private final Integer waitTimeMax;

    @Nullable
    private final Integer waitTimeMin;

    public VirtualQueuePosition() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getWaitTimeMin() {
        return this.waitTimeMin;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getWaitTimeMax() {
        return this.waitTimeMax;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsExpired() {
        return this.isExpired;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getIsRedeemed() {
        return this.isRedeemed;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getSummonedAt() {
        return this.summonedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getQueuedAt() {
        return this.queuedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final QueuedByType getQueuedBy() {
        return this.queuedBy;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPositionIdHash() {
        return this.positionIdHash;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getAnonymousPartySize() {
        return this.anonymousPartySize;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getProgress() {
        return this.progress;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getBoardingGroup() {
        return this.boardingGroup;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsSummoned() {
        return this.isSummoned;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExpiresAt() {
        return this.expiresAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final QueueBoardingGroupType getBoardingGroupType() {
        return this.boardingGroupType;
    }

    @NotNull
    public final VirtualQueuePosition copy(@Nullable String queueId, @Nullable String positionIdHash, @Nullable String[] guestIds, @Nullable Integer anonymousPartySize, @Nullable Integer progress, @Nullable Integer boardingGroup, @Nullable Boolean isSummoned, @Nullable String expiresAt, @Nullable QueueBoardingGroupType boardingGroupType, @Nullable Integer waitTimeMin, @Nullable Integer waitTimeMax, @Nullable Boolean isExpired, @Nullable Boolean isRedeemed, @Nullable Integer summonedAt, @Nullable Long queuedAt, @Nullable QueuedByType queuedBy) {
        return new VirtualQueuePosition(queueId, positionIdHash, guestIds, anonymousPartySize, progress, boardingGroup, isSummoned, expiresAt, boardingGroupType, waitTimeMin, waitTimeMax, isExpired, isRedeemed, summonedAt, queuedAt, queuedBy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualQueuePosition)) {
            return false;
        }
        VirtualQueuePosition virtualQueuePosition = (VirtualQueuePosition) other;
        return Intrinsics.areEqual(this.queueId, virtualQueuePosition.queueId) && Intrinsics.areEqual(this.positionIdHash, virtualQueuePosition.positionIdHash) && Intrinsics.areEqual(this.guestIds, virtualQueuePosition.guestIds) && Intrinsics.areEqual(this.anonymousPartySize, virtualQueuePosition.anonymousPartySize) && Intrinsics.areEqual(this.progress, virtualQueuePosition.progress) && Intrinsics.areEqual(this.boardingGroup, virtualQueuePosition.boardingGroup) && Intrinsics.areEqual(this.isSummoned, virtualQueuePosition.isSummoned) && Intrinsics.areEqual(this.expiresAt, virtualQueuePosition.expiresAt) && this.boardingGroupType == virtualQueuePosition.boardingGroupType && Intrinsics.areEqual(this.waitTimeMin, virtualQueuePosition.waitTimeMin) && Intrinsics.areEqual(this.waitTimeMax, virtualQueuePosition.waitTimeMax) && Intrinsics.areEqual(this.isExpired, virtualQueuePosition.isExpired) && Intrinsics.areEqual(this.isRedeemed, virtualQueuePosition.isRedeemed) && Intrinsics.areEqual(this.summonedAt, virtualQueuePosition.summonedAt) && Intrinsics.areEqual(this.queuedAt, virtualQueuePosition.queuedAt) && this.queuedBy == virtualQueuePosition.queuedBy;
    }

    @Nullable
    public final Integer getAnonymousPartySize() {
        return this.anonymousPartySize;
    }

    @Nullable
    public final Integer getBoardingGroup() {
        return this.boardingGroup;
    }

    @Nullable
    public final QueueBoardingGroupType getBoardingGroupType() {
        return this.boardingGroupType;
    }

    @Nullable
    public final String getExpiresAt() {
        return this.expiresAt;
    }

    @Nullable
    public final String[] getGuestIds() {
        return this.guestIds;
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
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    public final Long getQueuedAt() {
        return this.queuedAt;
    }

    @Nullable
    public final QueuedByType getQueuedBy() {
        return this.queuedBy;
    }

    @Nullable
    public final Integer getSummonedAt() {
        return this.summonedAt;
    }

    @Nullable
    public final Integer getWaitTimeMax() {
        return this.waitTimeMax;
    }

    @Nullable
    public final Integer getWaitTimeMin() {
        return this.waitTimeMin;
    }

    public int hashCode() {
        String str = this.queueId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.positionIdHash;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String[] strArr = this.guestIds;
        int iHashCode3 = (iHashCode2 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        Integer num = this.anonymousPartySize;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.progress;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.boardingGroup;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.isSummoned;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.expiresAt;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        QueueBoardingGroupType queueBoardingGroupType = this.boardingGroupType;
        int iHashCode9 = (iHashCode8 + (queueBoardingGroupType == null ? 0 : queueBoardingGroupType.hashCode())) * 31;
        Integer num4 = this.waitTimeMin;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.waitTimeMax;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Boolean bool2 = this.isExpired;
        int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isRedeemed;
        int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num6 = this.summonedAt;
        int iHashCode14 = (iHashCode13 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Long l = this.queuedAt;
        int iHashCode15 = (iHashCode14 + (l == null ? 0 : l.hashCode())) * 31;
        QueuedByType queuedByType = this.queuedBy;
        return iHashCode15 + (queuedByType != null ? queuedByType.hashCode() : 0);
    }

    @Nullable
    public final Boolean isExpired() {
        return this.isExpired;
    }

    @Nullable
    public final Boolean isRedeemed() {
        return this.isRedeemed;
    }

    @Nullable
    public final Boolean isSummoned() {
        return this.isSummoned;
    }

    @NotNull
    public String toString() {
        return "VirtualQueuePosition(queueId=" + this.queueId + ", positionIdHash=" + this.positionIdHash + ", guestIds=" + Arrays.toString(this.guestIds) + ", anonymousPartySize=" + this.anonymousPartySize + ", progress=" + this.progress + ", boardingGroup=" + this.boardingGroup + ", isSummoned=" + this.isSummoned + ", expiresAt=" + this.expiresAt + ", boardingGroupType=" + this.boardingGroupType + ", waitTimeMin=" + this.waitTimeMin + ", waitTimeMax=" + this.waitTimeMax + ", isExpired=" + this.isExpired + ", isRedeemed=" + this.isRedeemed + ", summonedAt=" + this.summonedAt + ", queuedAt=" + this.queuedAt + ", queuedBy=" + this.queuedBy + ")";
    }

    public VirtualQueuePosition(@Nullable String str, @Nullable String str2, @Nullable String[] strArr, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Boolean bool, @Nullable String str3, @Nullable QueueBoardingGroupType queueBoardingGroupType, @Nullable Integer num4, @Nullable Integer num5, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Integer num6, @Nullable Long l, @Nullable QueuedByType queuedByType) {
        this.queueId = str;
        this.positionIdHash = str2;
        this.guestIds = strArr;
        this.anonymousPartySize = num;
        this.progress = num2;
        this.boardingGroup = num3;
        this.isSummoned = bool;
        this.expiresAt = str3;
        this.boardingGroupType = queueBoardingGroupType;
        this.waitTimeMin = num4;
        this.waitTimeMax = num5;
        this.isExpired = bool2;
        this.isRedeemed = bool3;
        this.summonedAt = num6;
        this.queuedAt = l;
        this.queuedBy = queuedByType;
    }

    public /* synthetic */ VirtualQueuePosition(String str, String str2, String[] strArr, Integer num, Integer num2, Integer num3, Boolean bool, String str3, QueueBoardingGroupType queueBoardingGroupType, Integer num4, Integer num5, Boolean bool2, Boolean bool3, Integer num6, Long l, QueuedByType queuedByType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : strArr, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : bool, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : queueBoardingGroupType, (i & 512) != 0 ? null : num4, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : num5, (i & 2048) != 0 ? null : bool2, (i & 4096) != 0 ? null : bool3, (i & 8192) != 0 ? null : num6, (i & 16384) != 0 ? null : l, (i & 32768) != 0 ? null : queuedByType);
    }
}
