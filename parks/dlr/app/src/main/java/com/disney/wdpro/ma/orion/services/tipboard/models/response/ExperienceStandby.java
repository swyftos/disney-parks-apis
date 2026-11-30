package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J>\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby;", "", "available", "", "nextShowTime", "Ljava/time/LocalTime;", "displayNextShowTime", "", "unavailableReason", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby$UnavailableReason;", "<init>", "(Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby$UnavailableReason;)V", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNextShowTime", "()Ljava/time/LocalTime;", "getDisplayNextShowTime", "()Ljava/lang/String;", "getUnavailableReason", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby$UnavailableReason;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby$UnavailableReason;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby;", "equals", "other", "hashCode", "", "toString", "UnavailableReason", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceStandby {

    @Nullable
    private final Boolean available;

    @Nullable
    private final String displayNextShowTime;

    @Nullable
    private final LocalTime nextShowTime;

    @Nullable
    private final UnavailableReason unavailableReason;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby$UnavailableReason;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STANDBY_ENABLED", "TEMPORARILY_DOWN", "NO_MORE_SHOWS", "INVALID_FACILITY_TYPE", "NO_OPERATING_STATUS", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum UnavailableReason {
        NOT_STANDBY_ENABLED,
        TEMPORARILY_DOWN,
        NO_MORE_SHOWS,
        INVALID_FACILITY_TYPE,
        NO_OPERATING_STATUS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<UnavailableReason> getEntries() {
            return $ENTRIES;
        }
    }

    public ExperienceStandby(@Nullable Boolean bool, @Nullable LocalTime localTime, @Nullable String str, @Nullable UnavailableReason unavailableReason) {
        this.available = bool;
        this.nextShowTime = localTime;
        this.displayNextShowTime = str;
        this.unavailableReason = unavailableReason;
    }

    public static /* synthetic */ ExperienceStandby copy$default(ExperienceStandby experienceStandby, Boolean bool, LocalTime localTime, String str, UnavailableReason unavailableReason, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = experienceStandby.available;
        }
        if ((i & 2) != 0) {
            localTime = experienceStandby.nextShowTime;
        }
        if ((i & 4) != 0) {
            str = experienceStandby.displayNextShowTime;
        }
        if ((i & 8) != 0) {
            unavailableReason = experienceStandby.unavailableReason;
        }
        return experienceStandby.copy(bool, localTime, str, unavailableReason);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getNextShowTime() {
        return this.nextShowTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayNextShowTime() {
        return this.displayNextShowTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    @NotNull
    public final ExperienceStandby copy(@Nullable Boolean available, @Nullable LocalTime nextShowTime, @Nullable String displayNextShowTime, @Nullable UnavailableReason unavailableReason) {
        return new ExperienceStandby(available, nextShowTime, displayNextShowTime, unavailableReason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceStandby)) {
            return false;
        }
        ExperienceStandby experienceStandby = (ExperienceStandby) other;
        return Intrinsics.areEqual(this.available, experienceStandby.available) && Intrinsics.areEqual(this.nextShowTime, experienceStandby.nextShowTime) && Intrinsics.areEqual(this.displayNextShowTime, experienceStandby.displayNextShowTime) && this.unavailableReason == experienceStandby.unavailableReason;
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getDisplayNextShowTime() {
        return this.displayNextShowTime;
    }

    @Nullable
    public final LocalTime getNextShowTime() {
        return this.nextShowTime;
    }

    @Nullable
    public final UnavailableReason getUnavailableReason() {
        return this.unavailableReason;
    }

    public int hashCode() {
        Boolean bool = this.available;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        LocalTime localTime = this.nextShowTime;
        int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str = this.displayNextShowTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        UnavailableReason unavailableReason = this.unavailableReason;
        return iHashCode3 + (unavailableReason != null ? unavailableReason.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceStandby(available=" + this.available + ", nextShowTime=" + this.nextShowTime + ", displayNextShowTime=" + this.displayNextShowTime + ", unavailableReason=" + this.unavailableReason + ")";
    }
}
