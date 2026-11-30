package com.disney.wdpro.ma.orion.services.models;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J`\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0011¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue;", "", "queueId", "", "available", "", "waitTime", "", "availableTime", "Ljava/time/LocalTime;", "preexistingPlan", "unavailableReason", "Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue$UnavailableReason;", "regionId", "<init>", "(Ljava/lang/String;ZLjava/lang/Integer;Ljava/time/LocalTime;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue$UnavailableReason;Ljava/lang/String;)V", "getQueueId", "()Ljava/lang/String;", "getAvailable", "()Z", "getWaitTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAvailableTime", "()Ljava/time/LocalTime;", "getPreexistingPlan", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUnavailableReason", "()Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue$UnavailableReason;", "getRegionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;ZLjava/lang/Integer;Ljava/time/LocalTime;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue$UnavailableReason;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue;", "equals", "other", "hashCode", "toString", "UnavailableReason", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceVirtualQueue {
    private final boolean available;

    @Nullable
    private final LocalTime availableTime;

    @Nullable
    private final Boolean preexistingPlan;

    @Nullable
    private final String queueId;

    @Nullable
    private final String regionId;

    @Nullable
    private final UnavailableReason unavailableReason;

    @Nullable
    private final Integer waitTime;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue$UnavailableReason;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_VQ_ENABLED", "DISTRIBUTION_ENDED", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum UnavailableReason {
        NOT_VQ_ENABLED,
        DISTRIBUTION_ENDED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<UnavailableReason> getEntries() {
            return $ENTRIES;
        }
    }

    public ExperienceVirtualQueue(@Nullable String str, boolean z, @Nullable Integer num, @Nullable LocalTime localTime, @Nullable Boolean bool, @Nullable UnavailableReason unavailableReason, @Nullable String str2) {
        this.queueId = str;
        this.available = z;
        this.waitTime = num;
        this.availableTime = localTime;
        this.preexistingPlan = bool;
        this.unavailableReason = unavailableReason;
        this.regionId = str2;
    }

    public static /* synthetic */ ExperienceVirtualQueue copy$default(ExperienceVirtualQueue experienceVirtualQueue, String str, boolean z, Integer num, LocalTime localTime, Boolean bool, UnavailableReason unavailableReason, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experienceVirtualQueue.queueId;
        }
        if ((i & 2) != 0) {
            z = experienceVirtualQueue.available;
        }
        if ((i & 4) != 0) {
            num = experienceVirtualQueue.waitTime;
        }
        if ((i & 8) != 0) {
            localTime = experienceVirtualQueue.availableTime;
        }
        if ((i & 16) != 0) {
            bool = experienceVirtualQueue.preexistingPlan;
        }
        if ((i & 32) != 0) {
            unavailableReason = experienceVirtualQueue.unavailableReason;
        }
        if ((i & 64) != 0) {
            str2 = experienceVirtualQueue.regionId;
        }
        UnavailableReason unavailableReason2 = unavailableReason;
        String str3 = str2;
        Boolean bool2 = bool;
        Integer num2 = num;
        return experienceVirtualQueue.copy(str, z, num2, localTime, bool2, unavailableReason2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final UnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final ExperienceVirtualQueue copy(@Nullable String queueId, boolean available, @Nullable Integer waitTime, @Nullable LocalTime availableTime, @Nullable Boolean preexistingPlan, @Nullable UnavailableReason unavailableReason, @Nullable String regionId) {
        return new ExperienceVirtualQueue(queueId, available, waitTime, availableTime, preexistingPlan, unavailableReason, regionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceVirtualQueue)) {
            return false;
        }
        ExperienceVirtualQueue experienceVirtualQueue = (ExperienceVirtualQueue) other;
        return Intrinsics.areEqual(this.queueId, experienceVirtualQueue.queueId) && this.available == experienceVirtualQueue.available && Intrinsics.areEqual(this.waitTime, experienceVirtualQueue.waitTime) && Intrinsics.areEqual(this.availableTime, experienceVirtualQueue.availableTime) && Intrinsics.areEqual(this.preexistingPlan, experienceVirtualQueue.preexistingPlan) && this.unavailableReason == experienceVirtualQueue.unavailableReason && Intrinsics.areEqual(this.regionId, experienceVirtualQueue.regionId);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @Nullable
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    public final String getRegionId() {
        return this.regionId;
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
        String str = this.queueId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31;
        Integer num = this.waitTime;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        LocalTime localTime = this.availableTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        Boolean bool = this.preexistingPlan;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        UnavailableReason unavailableReason = this.unavailableReason;
        int iHashCode5 = (iHashCode4 + (unavailableReason == null ? 0 : unavailableReason.hashCode())) * 31;
        String str2 = this.regionId;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceVirtualQueue(queueId=" + this.queueId + ", available=" + this.available + ", waitTime=" + this.waitTime + ", availableTime=" + this.availableTime + ", preexistingPlan=" + this.preexistingPlan + ", unavailableReason=" + this.unavailableReason + ", regionId=" + this.regionId + ")";
    }
}
