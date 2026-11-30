package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityTime;", "", "timeDisplayString", "", "time", "Ljava/time/LocalTime;", "timeStatus", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityTime$TimeStatus;", "<init>", "(Ljava/lang/String;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityTime$TimeStatus;)V", "getTimeDisplayString", "()Ljava/lang/String;", "getTime", "()Ljava/time/LocalTime;", "getTimeStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityTime$TimeStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "TimeStatus", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GenieFlexEligibilityTime {

    @NotNull
    private final LocalTime time;

    @NotNull
    private final String timeDisplayString;

    @NotNull
    private final TimeStatus timeStatus;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityTime$TimeStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NOW", "LATER", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum TimeStatus {
        NOW,
        LATER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<TimeStatus> getEntries() {
            return $ENTRIES;
        }
    }

    public GenieFlexEligibilityTime(@NotNull String str, @NotNull LocalTime localTime, @NotNull TimeStatus timeStatus) {
        Intrinsics.checkNotNullParameter(str, "timeDisplayString");
        Intrinsics.checkNotNullParameter(localTime, "time");
        Intrinsics.checkNotNullParameter(timeStatus, "timeStatus");
        this.timeDisplayString = str;
        this.time = localTime;
        this.timeStatus = timeStatus;
    }

    public static /* synthetic */ GenieFlexEligibilityTime copy$default(GenieFlexEligibilityTime genieFlexEligibilityTime, String str, LocalTime localTime, TimeStatus timeStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = genieFlexEligibilityTime.timeDisplayString;
        }
        if ((i & 2) != 0) {
            localTime = genieFlexEligibilityTime.time;
        }
        if ((i & 4) != 0) {
            timeStatus = genieFlexEligibilityTime.timeStatus;
        }
        return genieFlexEligibilityTime.copy(str, localTime, timeStatus);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimeDisplayString() {
        return this.timeDisplayString;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getTime() {
        return this.time;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TimeStatus getTimeStatus() {
        return this.timeStatus;
    }

    @NotNull
    public final GenieFlexEligibilityTime copy(@NotNull String timeDisplayString, @NotNull LocalTime time, @NotNull TimeStatus timeStatus) {
        Intrinsics.checkNotNullParameter(timeDisplayString, "timeDisplayString");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(timeStatus, "timeStatus");
        return new GenieFlexEligibilityTime(timeDisplayString, time, timeStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenieFlexEligibilityTime)) {
            return false;
        }
        GenieFlexEligibilityTime genieFlexEligibilityTime = (GenieFlexEligibilityTime) other;
        return Intrinsics.areEqual(this.timeDisplayString, genieFlexEligibilityTime.timeDisplayString) && Intrinsics.areEqual(this.time, genieFlexEligibilityTime.time) && this.timeStatus == genieFlexEligibilityTime.timeStatus;
    }

    @NotNull
    public final LocalTime getTime() {
        return this.time;
    }

    @NotNull
    public final String getTimeDisplayString() {
        return this.timeDisplayString;
    }

    @NotNull
    public final TimeStatus getTimeStatus() {
        return this.timeStatus;
    }

    public int hashCode() {
        return (((this.timeDisplayString.hashCode() * 31) + this.time.hashCode()) * 31) + this.timeStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "GenieFlexEligibilityTime(timeDisplayString=" + this.timeDisplayString + ", time=" + this.time + ", timeStatus=" + this.timeStatus + ")";
    }
}
