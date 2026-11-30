package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.ProgressData;
import com.google.common.collect.d2;
import com.google.common.collect.z;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b?\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001QBË\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010N\u001a\u00020\f2\u0006\u0010O\u001a\u00020\u00032\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005R\u001c\u0010\u0002\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\u00020\u00078FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\b\u001a\u00020\u00078FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\u001c\u0010\t\u001a\u00020\n8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u000b\u001a\u00020\f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u00100\"\u0004\b1\u00102R\u001c\u0010\r\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u0010!R\u001c\u0010\u000e\u001a\u00020\u000f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\u0010\u001a\u00020\f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u00100\"\u0004\b9\u00102R\u001c\u0010\u0011\u001a\u00020\f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u00100\"\u0004\b:\u00102R\u001c\u0010\u001b\u001a\u00020\f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u00100\"\u0004\b;\u00102R\u001c\u0010\u0012\u001a\u00020\u00138FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010\u0014\u001a\u00020\u00078FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010'\"\u0004\bA\u0010)R\u001c\u0010\u0015\u001a\u00020\u00078FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010'\"\u0004\bC\u0010)R\u001c\u0010\u0016\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010!R\u001c\u0010\u0017\u001a\u00020\u00078FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010'\"\u0004\bG\u0010)R\u001c\u0010\u0018\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001f\"\u0004\bI\u0010!R\u001c\u0010\u0019\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u001f\"\u0004\bK\u0010!R\u001c\u0010\u001a\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u001f\"\u0004\bM\u0010!¨\u0006R"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/Position;", "Ljava/io/Serializable;", VirtualQueueConstants.QUEUE_ID_PARAM, "", "guestIds", "", ProgressData.KEY, "", "boardingGroup", "queuedAt", "", "isSummoned", "", "expiresAt", "queuedBy", "Lcom/disney/wdpro/virtualqueue/service/model/QueuedByType;", "isExpired", "isReleased", "boardingGroupType", "Lcom/disney/wdpro/virtualqueue/service/model/BoardingGroupType;", "waitTimeMin", "waitTimeMax", VirtualQueueConstants.POSITION_ID_HASH_PARAM, "anonymousPartySize", "enteredStandbyAt", "displayIdentifier", "boardingGroupDisplayName", "isImpactedByPno", "<init>", "(Ljava/lang/String;Ljava/util/List;IIJZLjava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/QueuedByType;ZZLcom/disney/wdpro/virtualqueue/service/model/BoardingGroupType;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getQueueId", "()Ljava/lang/String;", "setQueueId", "(Ljava/lang/String;)V", "getGuestIds", "()Ljava/util/List;", "setGuestIds", "(Ljava/util/List;)V", "getProgress", "()I", "setProgress", "(I)V", "getBoardingGroup", "setBoardingGroup", "getQueuedAt", "()J", "setQueuedAt", "(J)V", "()Z", "setSummoned", "(Z)V", "getExpiresAt", "setExpiresAt", "getQueuedBy", "()Lcom/disney/wdpro/virtualqueue/service/model/QueuedByType;", "setQueuedBy", "(Lcom/disney/wdpro/virtualqueue/service/model/QueuedByType;)V", "setExpired", "setReleased", "setImpactedByPno", "getBoardingGroupType", "()Lcom/disney/wdpro/virtualqueue/service/model/BoardingGroupType;", "setBoardingGroupType", "(Lcom/disney/wdpro/virtualqueue/service/model/BoardingGroupType;)V", "getWaitTimeMin", "setWaitTimeMin", "getWaitTimeMax", "setWaitTimeMax", "getPositionIdHash", "setPositionIdHash", "getAnonymousPartySize", "setAnonymousPartySize", "getEnteredStandbyAt", "setEnteredStandbyAt", "getDisplayIdentifier", "setDisplayIdentifier", "getBoardingGroupDisplayName", "setBoardingGroupDisplayName", "equals", "otherQueueId", "otherGuestIds", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Position implements Serializable {
    private int anonymousPartySize;
    private int boardingGroup;

    @NotNull
    private String boardingGroupDisplayName;

    @NotNull
    private BoardingGroupType boardingGroupType;

    @NotNull
    private String displayIdentifier;

    @NotNull
    private String enteredStandbyAt;

    @NotNull
    private String expiresAt;

    @NotNull
    private List<String> guestIds;
    private boolean isExpired;
    private boolean isImpactedByPno;
    private boolean isReleased;
    private boolean isSummoned;

    @NotNull
    private String positionIdHash;
    private int progress;

    @NotNull
    private String queueId;
    private long queuedAt;

    @NotNull
    private QueuedByType queuedBy;
    private int waitTimeMax;
    private int waitTimeMin;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/Position$Companion;", "", "<init>", "()V", "getSortComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int getSortComparator$lambda$0(Position position, Position position2) {
            z zVarI = z.k().h(position.getIsReleased(), position2.getIsReleased()).h(position.getIsExpired(), position2.getIsExpired()).i(position.getIsSummoned(), position2.getIsSummoned());
            BoardingGroupType boardingGroupType = position.getBoardingGroupType();
            BoardingGroupType boardingGroupType2 = BoardingGroupType.PRIMARY;
            return zVarI.i(boardingGroupType == boardingGroupType2, position2.getBoardingGroupType() == boardingGroupType2).g(Integer.valueOf(position.getProgress()), Integer.valueOf(position2.getProgress()), d2.natural().reverse()).g(Long.valueOf(position.getQueuedAt()), Long.valueOf(position2.getQueuedAt()), d2.natural()).j();
        }

        @NotNull
        public final Comparator<Position> getSortComparator() {
            return new Comparator() { // from class: com.disney.wdpro.virtualqueue.service.model.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Position.Companion.getSortComparator$lambda$0((Position) obj, (Position) obj2);
                }
            };
        }

        private Companion() {
        }
    }

    public Position() {
        this(null, null, 0, 0, 0L, false, null, null, false, false, null, 0, 0, null, 0, null, null, null, false, 524287, null);
    }

    public final boolean equals(@NotNull String otherQueueId, @NotNull List<String> otherGuestIds) {
        Intrinsics.checkNotNullParameter(otherQueueId, "otherQueueId");
        Intrinsics.checkNotNullParameter(otherGuestIds, "otherGuestIds");
        return Intrinsics.areEqual(otherQueueId, getQueueId()) && otherGuestIds.size() == getGuestIds().size() && otherGuestIds.containsAll(getGuestIds());
    }

    public final int getAnonymousPartySize() {
        return this.anonymousPartySize;
    }

    public final int getBoardingGroup() {
        return this.boardingGroup;
    }

    @NotNull
    public final String getBoardingGroupDisplayName() {
        String str = this.boardingGroupDisplayName;
        return str == null ? "" : str;
    }

    @NotNull
    public final BoardingGroupType getBoardingGroupType() {
        BoardingGroupType boardingGroupType = this.boardingGroupType;
        return boardingGroupType == null ? BoardingGroupType.PRIMARY : boardingGroupType;
    }

    @NotNull
    public final String getDisplayIdentifier() {
        String str = this.displayIdentifier;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getEnteredStandbyAt() {
        String str = this.enteredStandbyAt;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getExpiresAt() {
        String str = this.expiresAt;
        return str == null ? "" : str;
    }

    @NotNull
    public final List<String> getGuestIds() {
        List<String> list = this.guestIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final String getPositionIdHash() {
        String str = this.positionIdHash;
        return str == null ? "" : str;
    }

    public final int getProgress() {
        return this.progress;
    }

    @NotNull
    public final String getQueueId() {
        String str = this.queueId;
        return str == null ? "" : str;
    }

    public final long getQueuedAt() {
        return this.queuedAt;
    }

    @NotNull
    public final QueuedByType getQueuedBy() {
        QueuedByType queuedByType = this.queuedBy;
        return queuedByType == null ? QueuedByType.GUEST_APP : queuedByType;
    }

    public final int getWaitTimeMax() {
        return this.waitTimeMax;
    }

    public final int getWaitTimeMin() {
        return this.waitTimeMin;
    }

    /* JADX INFO: renamed from: isExpired, reason: from getter */
    public final boolean getIsExpired() {
        return this.isExpired;
    }

    /* JADX INFO: renamed from: isImpactedByPno, reason: from getter */
    public final boolean getIsImpactedByPno() {
        return this.isImpactedByPno;
    }

    /* JADX INFO: renamed from: isReleased, reason: from getter */
    public final boolean getIsReleased() {
        return this.isReleased;
    }

    /* JADX INFO: renamed from: isSummoned, reason: from getter */
    public final boolean getIsSummoned() {
        return this.isSummoned;
    }

    public final void setAnonymousPartySize(int i) {
        this.anonymousPartySize = i;
    }

    public final void setBoardingGroup(int i) {
        this.boardingGroup = i;
    }

    public final void setBoardingGroupDisplayName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.boardingGroupDisplayName = str;
    }

    public final void setBoardingGroupType(@NotNull BoardingGroupType boardingGroupType) {
        Intrinsics.checkNotNullParameter(boardingGroupType, "<set-?>");
        this.boardingGroupType = boardingGroupType;
    }

    public final void setDisplayIdentifier(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayIdentifier = str;
    }

    public final void setEnteredStandbyAt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enteredStandbyAt = str;
    }

    public final void setExpired(boolean z) {
        this.isExpired = z;
    }

    public final void setExpiresAt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expiresAt = str;
    }

    public final void setGuestIds(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.guestIds = list;
    }

    public final void setImpactedByPno(boolean z) {
        this.isImpactedByPno = z;
    }

    public final void setPositionIdHash(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.positionIdHash = str;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setQueueId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.queueId = str;
    }

    public final void setQueuedAt(long j) {
        this.queuedAt = j;
    }

    public final void setQueuedBy(@NotNull QueuedByType queuedByType) {
        Intrinsics.checkNotNullParameter(queuedByType, "<set-?>");
        this.queuedBy = queuedByType;
    }

    public final void setReleased(boolean z) {
        this.isReleased = z;
    }

    public final void setSummoned(boolean z) {
        this.isSummoned = z;
    }

    public final void setWaitTimeMax(int i) {
        this.waitTimeMax = i;
    }

    public final void setWaitTimeMin(int i) {
        this.waitTimeMin = i;
    }

    public Position(@NotNull String str, @NotNull List<String> list, int i, int i2, long j, boolean z, @NotNull String str2, @NotNull QueuedByType queuedByType, boolean z2, boolean z3, @NotNull BoardingGroupType boardingGroupType, int i3, int i4, @NotNull String str3, int i5, @NotNull String str4, @NotNull String str5, @NotNull String str6, boolean z4) {
        Intrinsics.checkNotNullParameter(str, VirtualQueueConstants.QUEUE_ID_PARAM);
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(str2, "expiresAt");
        Intrinsics.checkNotNullParameter(queuedByType, "queuedBy");
        Intrinsics.checkNotNullParameter(boardingGroupType, "boardingGroupType");
        Intrinsics.checkNotNullParameter(str3, VirtualQueueConstants.POSITION_ID_HASH_PARAM);
        Intrinsics.checkNotNullParameter(str4, "enteredStandbyAt");
        Intrinsics.checkNotNullParameter(str5, "displayIdentifier");
        Intrinsics.checkNotNullParameter(str6, "boardingGroupDisplayName");
        this.queueId = str;
        this.guestIds = list;
        this.progress = i;
        this.boardingGroup = i2;
        this.queuedAt = j;
        this.isSummoned = z;
        this.expiresAt = str2;
        this.queuedBy = queuedByType;
        this.isExpired = z2;
        this.isReleased = z3;
        this.isImpactedByPno = z4;
        this.boardingGroupType = boardingGroupType;
        this.waitTimeMin = i3;
        this.waitTimeMax = i4;
        this.positionIdHash = str3;
        this.anonymousPartySize = i5;
        this.enteredStandbyAt = str4;
        this.displayIdentifier = str5;
        this.boardingGroupDisplayName = str6;
    }

    public /* synthetic */ Position(String str, List list, int i, int i2, long j, boolean z, String str2, QueuedByType queuedByType, boolean z2, boolean z3, BoardingGroupType boardingGroupType, int i3, int i4, String str3, int i5, String str4, String str5, String str6, boolean z4, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? CollectionsKt.emptyList() : list, (i6 & 4) != 0 ? 0 : i, (i6 & 8) != 0 ? 0 : i2, (i6 & 16) != 0 ? 0L : j, (i6 & 32) != 0 ? false : z, (i6 & 64) != 0 ? "" : str2, (i6 & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? QueuedByType.GUEST_APP : queuedByType, (i6 & 256) != 0 ? false : z2, (i6 & 512) != 0 ? false : z3, (i6 & 1024) != 0 ? BoardingGroupType.PRIMARY : boardingGroupType, (i6 & 2048) != 0 ? 0 : i3, (i6 & 4096) != 0 ? 0 : i4, (i6 & 8192) != 0 ? "" : str3, (i6 & 16384) != 0 ? 0 : i5, (i6 & 32768) != 0 ? "" : str4, (i6 & 65536) != 0 ? "" : str5, (i6 & 131072) == 0 ? str6 : "", (i6 & 262144) != 0 ? false : z4);
    }
}
