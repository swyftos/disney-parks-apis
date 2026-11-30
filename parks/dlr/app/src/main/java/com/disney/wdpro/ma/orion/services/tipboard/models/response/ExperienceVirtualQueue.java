package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001:\u0002>?B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00104\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00107\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u009e\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u000bHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b&\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b*\u0010\u001eR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b+\u0010\u001e¨\u0006@"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue;", "", "id", "", "displayType", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$DisplayType;", "groupingId", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/VirtualQueueGroupingIdentifier;", "available", "", "waitTime", "", "nextAvailableTime", "Ljava/time/LocalTime;", "displayNextAvailableTime", "preexistingPlan", "unavailableReason", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$UnavailableReason;", "requiredRegionId", "acceptingPartyCreation", "planningPartyPreselection", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$DisplayType;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/VirtualQueueGroupingIdentifier;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$UnavailableReason;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getDisplayType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$DisplayType;", "getGroupingId", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/VirtualQueueGroupingIdentifier;", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWaitTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNextAvailableTime", "()Ljava/time/LocalTime;", "getDisplayNextAvailableTime", "getPreexistingPlan", "getUnavailableReason", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$UnavailableReason;", "getRequiredRegionId", "getAcceptingPartyCreation", "getPlanningPartyPreselection", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$DisplayType;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/VirtualQueueGroupingIdentifier;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$UnavailableReason;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue;", "equals", "other", "hashCode", "toString", "DisplayType", "UnavailableReason", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceVirtualQueue {

    @Nullable
    private final Boolean acceptingPartyCreation;

    @Nullable
    private final Boolean available;

    @Nullable
    private final String displayNextAvailableTime;

    @Nullable
    private final DisplayType displayType;

    @Nullable
    private final VirtualQueueGroupingIdentifier groupingId;

    @Nullable
    private final String id;

    @Nullable
    private final LocalTime nextAvailableTime;

    @Nullable
    private final Boolean planningPartyPreselection;

    @Nullable
    private final Boolean preexistingPlan;

    @Nullable
    private final String requiredRegionId;

    @Nullable
    private final UnavailableReason unavailableReason;

    @Nullable
    private final Integer waitTime;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$DisplayType;", "", "<init>", "(Ljava/lang/String;I)V", "SINGLE_QUEUE", "MULTIPLE_QUEUES", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DisplayType {
        SINGLE_QUEUE,
        MULTIPLE_QUEUES;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DisplayType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue$UnavailableReason;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_VQ_ENABLED", "DISTRIBUTION_ENDED", "NO_QUEUE", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum UnavailableReason {
        NOT_VQ_ENABLED,
        DISTRIBUTION_ENDED,
        NO_QUEUE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<UnavailableReason> getEntries() {
            return $ENTRIES;
        }
    }

    public ExperienceVirtualQueue(@Nullable String str, @Nullable DisplayType displayType, @Nullable VirtualQueueGroupingIdentifier virtualQueueGroupingIdentifier, @Nullable Boolean bool, @Nullable Integer num, @Nullable LocalTime localTime, @Nullable String str2, @Nullable Boolean bool2, @Nullable UnavailableReason unavailableReason, @Nullable String str3, @Nullable Boolean bool3, @Nullable Boolean bool4) {
        this.id = str;
        this.displayType = displayType;
        this.groupingId = virtualQueueGroupingIdentifier;
        this.available = bool;
        this.waitTime = num;
        this.nextAvailableTime = localTime;
        this.displayNextAvailableTime = str2;
        this.preexistingPlan = bool2;
        this.unavailableReason = unavailableReason;
        this.requiredRegionId = str3;
        this.acceptingPartyCreation = bool3;
        this.planningPartyPreselection = bool4;
    }

    public static /* synthetic */ ExperienceVirtualQueue copy$default(ExperienceVirtualQueue experienceVirtualQueue, String str, DisplayType displayType, VirtualQueueGroupingIdentifier virtualQueueGroupingIdentifier, Boolean bool, Integer num, LocalTime localTime, String str2, Boolean bool2, UnavailableReason unavailableReason, String str3, Boolean bool3, Boolean bool4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experienceVirtualQueue.id;
        }
        if ((i & 2) != 0) {
            displayType = experienceVirtualQueue.displayType;
        }
        if ((i & 4) != 0) {
            virtualQueueGroupingIdentifier = experienceVirtualQueue.groupingId;
        }
        if ((i & 8) != 0) {
            bool = experienceVirtualQueue.available;
        }
        if ((i & 16) != 0) {
            num = experienceVirtualQueue.waitTime;
        }
        if ((i & 32) != 0) {
            localTime = experienceVirtualQueue.nextAvailableTime;
        }
        if ((i & 64) != 0) {
            str2 = experienceVirtualQueue.displayNextAvailableTime;
        }
        if ((i & 128) != 0) {
            bool2 = experienceVirtualQueue.preexistingPlan;
        }
        if ((i & 256) != 0) {
            unavailableReason = experienceVirtualQueue.unavailableReason;
        }
        if ((i & 512) != 0) {
            str3 = experienceVirtualQueue.requiredRegionId;
        }
        if ((i & 1024) != 0) {
            bool3 = experienceVirtualQueue.acceptingPartyCreation;
        }
        if ((i & NewHope.SENDB_BYTES) != 0) {
            bool4 = experienceVirtualQueue.planningPartyPreselection;
        }
        Boolean bool5 = bool3;
        Boolean bool6 = bool4;
        UnavailableReason unavailableReason2 = unavailableReason;
        String str4 = str3;
        String str5 = str2;
        Boolean bool7 = bool2;
        Integer num2 = num;
        LocalTime localTime2 = localTime;
        return experienceVirtualQueue.copy(str, displayType, virtualQueueGroupingIdentifier, bool, num2, localTime2, str5, bool7, unavailableReason2, str4, bool5, bool6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRequiredRegionId() {
        return this.requiredRegionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getAcceptingPartyCreation() {
        return this.acceptingPartyCreation;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getPlanningPartyPreselection() {
        return this.planningPartyPreselection;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VirtualQueueGroupingIdentifier getGroupingId() {
        return this.groupingId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final UnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    @NotNull
    public final ExperienceVirtualQueue copy(@Nullable String id, @Nullable DisplayType displayType, @Nullable VirtualQueueGroupingIdentifier groupingId, @Nullable Boolean available, @Nullable Integer waitTime, @Nullable LocalTime nextAvailableTime, @Nullable String displayNextAvailableTime, @Nullable Boolean preexistingPlan, @Nullable UnavailableReason unavailableReason, @Nullable String requiredRegionId, @Nullable Boolean acceptingPartyCreation, @Nullable Boolean planningPartyPreselection) {
        return new ExperienceVirtualQueue(id, displayType, groupingId, available, waitTime, nextAvailableTime, displayNextAvailableTime, preexistingPlan, unavailableReason, requiredRegionId, acceptingPartyCreation, planningPartyPreselection);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceVirtualQueue)) {
            return false;
        }
        ExperienceVirtualQueue experienceVirtualQueue = (ExperienceVirtualQueue) other;
        return Intrinsics.areEqual(this.id, experienceVirtualQueue.id) && this.displayType == experienceVirtualQueue.displayType && Intrinsics.areEqual(this.groupingId, experienceVirtualQueue.groupingId) && Intrinsics.areEqual(this.available, experienceVirtualQueue.available) && Intrinsics.areEqual(this.waitTime, experienceVirtualQueue.waitTime) && Intrinsics.areEqual(this.nextAvailableTime, experienceVirtualQueue.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, experienceVirtualQueue.displayNextAvailableTime) && Intrinsics.areEqual(this.preexistingPlan, experienceVirtualQueue.preexistingPlan) && this.unavailableReason == experienceVirtualQueue.unavailableReason && Intrinsics.areEqual(this.requiredRegionId, experienceVirtualQueue.requiredRegionId) && Intrinsics.areEqual(this.acceptingPartyCreation, experienceVirtualQueue.acceptingPartyCreation) && Intrinsics.areEqual(this.planningPartyPreselection, experienceVirtualQueue.planningPartyPreselection);
    }

    @Nullable
    public final Boolean getAcceptingPartyCreation() {
        return this.acceptingPartyCreation;
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    @Nullable
    public final VirtualQueueGroupingIdentifier getGroupingId() {
        return this.groupingId;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    public final Boolean getPlanningPartyPreselection() {
        return this.planningPartyPreselection;
    }

    @Nullable
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    public final String getRequiredRegionId() {
        return this.requiredRegionId;
    }

    @Nullable
    public final UnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    @Nullable
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DisplayType displayType = this.displayType;
        int iHashCode2 = (iHashCode + (displayType == null ? 0 : displayType.hashCode())) * 31;
        VirtualQueueGroupingIdentifier virtualQueueGroupingIdentifier = this.groupingId;
        int iHashCode3 = (iHashCode2 + (virtualQueueGroupingIdentifier == null ? 0 : virtualQueueGroupingIdentifier.hashCode())) * 31;
        Boolean bool = this.available;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.waitTime;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        LocalTime localTime = this.nextAvailableTime;
        int iHashCode6 = (iHashCode5 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str2 = this.displayNextAvailableTime;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.preexistingPlan;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        UnavailableReason unavailableReason = this.unavailableReason;
        int iHashCode9 = (iHashCode8 + (unavailableReason == null ? 0 : unavailableReason.hashCode())) * 31;
        String str3 = this.requiredRegionId;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool3 = this.acceptingPartyCreation;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.planningPartyPreselection;
        return iHashCode11 + (bool4 != null ? bool4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceVirtualQueue(id=" + this.id + ", displayType=" + this.displayType + ", groupingId=" + this.groupingId + ", available=" + this.available + ", waitTime=" + this.waitTime + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", preexistingPlan=" + this.preexistingPlan + ", unavailableReason=" + this.unavailableReason + ", requiredRegionId=" + this.requiredRegionId + ", acceptingPartyCreation=" + this.acceptingPartyCreation + ", planningPartyPreselection=" + this.planningPartyPreselection + ")";
    }
}
