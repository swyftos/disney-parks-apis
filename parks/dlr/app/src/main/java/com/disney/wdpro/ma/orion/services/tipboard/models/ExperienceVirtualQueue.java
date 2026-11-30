package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u0001:\u0002?@Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\u0092\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u000bHÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001e¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue;", "", "id", "", "displayType", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$DisplayType;", "groupingId", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/VirtualQueueGroupingIdentifier;", "available", "", "waitTime", "", "nextAvailableTime", "Ljava/time/LocalTime;", "displayNextAvailableTime", "preexistingPlan", "unavailableReason", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$UnavailableReason;", "requiredRegionId", "acceptingPartyCreation", "planningPartyPreselection", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$DisplayType;Lcom/disney/wdpro/ma/orion/services/tipboard/models/VirtualQueueGroupingIdentifier;ZLjava/lang/Integer;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$UnavailableReason;Ljava/lang/String;ZZ)V", "getId", "()Ljava/lang/String;", "getDisplayType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$DisplayType;", "getGroupingId", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/VirtualQueueGroupingIdentifier;", "getAvailable", "()Z", "getWaitTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNextAvailableTime", "()Ljava/time/LocalTime;", "getDisplayNextAvailableTime", "getPreexistingPlan", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUnavailableReason", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$UnavailableReason;", "getRequiredRegionId", "getAcceptingPartyCreation", "getPlanningPartyPreselection", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$DisplayType;Lcom/disney/wdpro/ma/orion/services/tipboard/models/VirtualQueueGroupingIdentifier;ZLjava/lang/Integer;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$UnavailableReason;Ljava/lang/String;ZZ)Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue;", "equals", "other", "hashCode", "toString", "DisplayType", "UnavailableReason", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceVirtualQueue {
    private final boolean acceptingPartyCreation;
    private final boolean available;

    @Nullable
    private final String displayNextAvailableTime;

    @NotNull
    private final DisplayType displayType;

    @NotNull
    private final VirtualQueueGroupingIdentifier groupingId;

    @NotNull
    private final String id;

    @Nullable
    private final LocalTime nextAvailableTime;
    private final boolean planningPartyPreselection;

    @Nullable
    private final Boolean preexistingPlan;

    @Nullable
    private final String requiredRegionId;

    @Nullable
    private final UnavailableReason unavailableReason;

    @Nullable
    private final Integer waitTime;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$DisplayType;", "", "<init>", "(Ljava/lang/String;I)V", "SINGLE_QUEUE", "MULTIPLE_QUEUES", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DisplayType {
        SINGLE_QUEUE,
        MULTIPLE_QUEUES;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DisplayType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceVirtualQueue$UnavailableReason;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_VQ_ENABLED", "DISTRIBUTION_ENDED", "NO_QUEUE", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ExperienceVirtualQueue(@NotNull String str, @NotNull DisplayType displayType, @NotNull VirtualQueueGroupingIdentifier virtualQueueGroupingIdentifier, boolean z, @Nullable Integer num, @Nullable LocalTime localTime, @Nullable String str2, @Nullable Boolean bool, @Nullable UnavailableReason unavailableReason, @Nullable String str3, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(displayType, "displayType");
        Intrinsics.checkNotNullParameter(virtualQueueGroupingIdentifier, "groupingId");
        this.id = str;
        this.displayType = displayType;
        this.groupingId = virtualQueueGroupingIdentifier;
        this.available = z;
        this.waitTime = num;
        this.nextAvailableTime = localTime;
        this.displayNextAvailableTime = str2;
        this.preexistingPlan = bool;
        this.unavailableReason = unavailableReason;
        this.requiredRegionId = str3;
        this.acceptingPartyCreation = z2;
        this.planningPartyPreselection = z3;
    }

    public static /* synthetic */ ExperienceVirtualQueue copy$default(ExperienceVirtualQueue experienceVirtualQueue, String str, DisplayType displayType, VirtualQueueGroupingIdentifier virtualQueueGroupingIdentifier, boolean z, Integer num, LocalTime localTime, String str2, Boolean bool, UnavailableReason unavailableReason, String str3, boolean z2, boolean z3, int i, Object obj) {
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
            z = experienceVirtualQueue.available;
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
            bool = experienceVirtualQueue.preexistingPlan;
        }
        if ((i & 256) != 0) {
            unavailableReason = experienceVirtualQueue.unavailableReason;
        }
        if ((i & 512) != 0) {
            str3 = experienceVirtualQueue.requiredRegionId;
        }
        if ((i & 1024) != 0) {
            z2 = experienceVirtualQueue.acceptingPartyCreation;
        }
        if ((i & NewHope.SENDB_BYTES) != 0) {
            z3 = experienceVirtualQueue.planningPartyPreselection;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        UnavailableReason unavailableReason2 = unavailableReason;
        String str4 = str3;
        String str5 = str2;
        Boolean bool2 = bool;
        Integer num2 = num;
        LocalTime localTime2 = localTime;
        return experienceVirtualQueue.copy(str, displayType, virtualQueueGroupingIdentifier, z, num2, localTime2, str5, bool2, unavailableReason2, str4, z4, z5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRequiredRegionId() {
        return this.requiredRegionId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getAcceptingPartyCreation() {
        return this.acceptingPartyCreation;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getPlanningPartyPreselection() {
        return this.planningPartyPreselection;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VirtualQueueGroupingIdentifier getGroupingId() {
        return this.groupingId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAvailable() {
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
    public final ExperienceVirtualQueue copy(@NotNull String id, @NotNull DisplayType displayType, @NotNull VirtualQueueGroupingIdentifier groupingId, boolean available, @Nullable Integer waitTime, @Nullable LocalTime nextAvailableTime, @Nullable String displayNextAvailableTime, @Nullable Boolean preexistingPlan, @Nullable UnavailableReason unavailableReason, @Nullable String requiredRegionId, boolean acceptingPartyCreation, boolean planningPartyPreselection) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayType, "displayType");
        Intrinsics.checkNotNullParameter(groupingId, "groupingId");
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
        return Intrinsics.areEqual(this.id, experienceVirtualQueue.id) && this.displayType == experienceVirtualQueue.displayType && Intrinsics.areEqual(this.groupingId, experienceVirtualQueue.groupingId) && this.available == experienceVirtualQueue.available && Intrinsics.areEqual(this.waitTime, experienceVirtualQueue.waitTime) && Intrinsics.areEqual(this.nextAvailableTime, experienceVirtualQueue.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, experienceVirtualQueue.displayNextAvailableTime) && Intrinsics.areEqual(this.preexistingPlan, experienceVirtualQueue.preexistingPlan) && this.unavailableReason == experienceVirtualQueue.unavailableReason && Intrinsics.areEqual(this.requiredRegionId, experienceVirtualQueue.requiredRegionId) && this.acceptingPartyCreation == experienceVirtualQueue.acceptingPartyCreation && this.planningPartyPreselection == experienceVirtualQueue.planningPartyPreselection;
    }

    public final boolean getAcceptingPartyCreation() {
        return this.acceptingPartyCreation;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @NotNull
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    @NotNull
    public final VirtualQueueGroupingIdentifier getGroupingId() {
        return this.groupingId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    public final boolean getPlanningPartyPreselection() {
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
        int iHashCode = ((((((this.id.hashCode() * 31) + this.displayType.hashCode()) * 31) + this.groupingId.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31;
        Integer num = this.waitTime;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        LocalTime localTime = this.nextAvailableTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str = this.displayNextAvailableTime;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.preexistingPlan;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        UnavailableReason unavailableReason = this.unavailableReason;
        int iHashCode6 = (iHashCode5 + (unavailableReason == null ? 0 : unavailableReason.hashCode())) * 31;
        String str2 = this.requiredRegionId;
        return ((((iHashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.acceptingPartyCreation)) * 31) + Boolean.hashCode(this.planningPartyPreselection);
    }

    @NotNull
    public String toString() {
        return "ExperienceVirtualQueue(id=" + this.id + ", displayType=" + this.displayType + ", groupingId=" + this.groupingId + ", available=" + this.available + ", waitTime=" + this.waitTime + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", preexistingPlan=" + this.preexistingPlan + ", unavailableReason=" + this.unavailableReason + ", requiredRegionId=" + this.requiredRegionId + ", acceptingPartyCreation=" + this.acceptingPartyCreation + ", planningPartyPreselection=" + this.planningPartyPreselection + ")";
    }
}
