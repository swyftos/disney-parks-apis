package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0007\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001c\u0010\u0014R\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\r\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006-"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/QueuePosition;", "", RecommenderServiceConstants.QUEUE_ID, "", "progress", "", "boardingGroup", "isSummoned", "", "expiresAt", "boardingGroupType", "Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;", "waitTime", "isExpired", "redeemedAt", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getQueueId", "()Ljava/lang/String;", "getProgress", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBoardingGroup", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExpiresAt", "getBoardingGroupType", "()Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;", "getWaitTime", "getRedeemedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/QueueBoardingGroupType;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/QueuePosition;", "equals", "other", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class QueuePosition {

    @Nullable
    private final Integer boardingGroup;

    @Nullable
    private final QueueBoardingGroupType boardingGroupType;

    @Nullable
    private final String expiresAt;

    @Nullable
    private final Boolean isExpired;

    @Nullable
    private final Boolean isSummoned;

    @Nullable
    private final Integer progress;

    @Nullable
    private final String queueId;

    @Nullable
    private final String redeemedAt;

    @Nullable
    private final Integer waitTime;

    public QueuePosition() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ QueuePosition copy$default(QueuePosition queuePosition, String str, Integer num, Integer num2, Boolean bool, String str2, QueueBoardingGroupType queueBoardingGroupType, Integer num3, Boolean bool2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = queuePosition.queueId;
        }
        if ((i & 2) != 0) {
            num = queuePosition.progress;
        }
        if ((i & 4) != 0) {
            num2 = queuePosition.boardingGroup;
        }
        if ((i & 8) != 0) {
            bool = queuePosition.isSummoned;
        }
        if ((i & 16) != 0) {
            str2 = queuePosition.expiresAt;
        }
        if ((i & 32) != 0) {
            queueBoardingGroupType = queuePosition.boardingGroupType;
        }
        if ((i & 64) != 0) {
            num3 = queuePosition.waitTime;
        }
        if ((i & 128) != 0) {
            bool2 = queuePosition.isExpired;
        }
        if ((i & 256) != 0) {
            str3 = queuePosition.redeemedAt;
        }
        Boolean bool3 = bool2;
        String str4 = str3;
        QueueBoardingGroupType queueBoardingGroupType2 = queueBoardingGroupType;
        Integer num4 = num3;
        String str5 = str2;
        Integer num5 = num2;
        return queuePosition.copy(str, num, num5, bool, str5, queueBoardingGroupType2, num4, bool3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getProgress() {
        return this.progress;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getBoardingGroup() {
        return this.boardingGroup;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsSummoned() {
        return this.isSummoned;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExpiresAt() {
        return this.expiresAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final QueueBoardingGroupType getBoardingGroupType() {
        return this.boardingGroupType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsExpired() {
        return this.isExpired;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRedeemedAt() {
        return this.redeemedAt;
    }

    @NotNull
    public final QueuePosition copy(@Nullable String queueId, @Nullable Integer progress, @Nullable Integer boardingGroup, @Nullable Boolean isSummoned, @Nullable String expiresAt, @Nullable QueueBoardingGroupType boardingGroupType, @Nullable Integer waitTime, @Nullable Boolean isExpired, @Nullable String redeemedAt) {
        return new QueuePosition(queueId, progress, boardingGroup, isSummoned, expiresAt, boardingGroupType, waitTime, isExpired, redeemedAt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueuePosition)) {
            return false;
        }
        QueuePosition queuePosition = (QueuePosition) other;
        return Intrinsics.areEqual(this.queueId, queuePosition.queueId) && Intrinsics.areEqual(this.progress, queuePosition.progress) && Intrinsics.areEqual(this.boardingGroup, queuePosition.boardingGroup) && Intrinsics.areEqual(this.isSummoned, queuePosition.isSummoned) && Intrinsics.areEqual(this.expiresAt, queuePosition.expiresAt) && this.boardingGroupType == queuePosition.boardingGroupType && Intrinsics.areEqual(this.waitTime, queuePosition.waitTime) && Intrinsics.areEqual(this.isExpired, queuePosition.isExpired) && Intrinsics.areEqual(this.redeemedAt, queuePosition.redeemedAt);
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
    public final Integer getProgress() {
        return this.progress;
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
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        String str = this.queueId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.progress;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.boardingGroup;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.isSummoned;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.expiresAt;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        QueueBoardingGroupType queueBoardingGroupType = this.boardingGroupType;
        int iHashCode6 = (iHashCode5 + (queueBoardingGroupType == null ? 0 : queueBoardingGroupType.hashCode())) * 31;
        Integer num3 = this.waitTime;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool2 = this.isExpired;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.redeemedAt;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    @Nullable
    public final Boolean isExpired() {
        return this.isExpired;
    }

    @Nullable
    public final Boolean isSummoned() {
        return this.isSummoned;
    }

    @NotNull
    public String toString() {
        return "QueuePosition(queueId=" + this.queueId + ", progress=" + this.progress + ", boardingGroup=" + this.boardingGroup + ", isSummoned=" + this.isSummoned + ", expiresAt=" + this.expiresAt + ", boardingGroupType=" + this.boardingGroupType + ", waitTime=" + this.waitTime + ", isExpired=" + this.isExpired + ", redeemedAt=" + this.redeemedAt + ")";
    }

    public QueuePosition(@Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable String str2, @Nullable QueueBoardingGroupType queueBoardingGroupType, @Nullable Integer num3, @Nullable Boolean bool2, @Nullable String str3) {
        this.queueId = str;
        this.progress = num;
        this.boardingGroup = num2;
        this.isSummoned = bool;
        this.expiresAt = str2;
        this.boardingGroupType = queueBoardingGroupType;
        this.waitTime = num3;
        this.isExpired = bool2;
        this.redeemedAt = str3;
    }

    public /* synthetic */ QueuePosition(String str, Integer num, Integer num2, Boolean bool, String str2, QueueBoardingGroupType queueBoardingGroupType, Integer num3, Boolean bool2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : queueBoardingGroupType, (i & 64) != 0 ? null : num3, (i & 128) != 0 ? null : bool2, (i & 256) != 0 ? null : str3);
    }
}
