package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityTime;", "", "timeDisplayString", "", "time", "Ljava/time/LocalTime;", "timeStatus", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityTime$TimeStatus;", "<init>", "(Ljava/lang/String;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityTime$TimeStatus;)V", "getTimeDisplayString", "()Ljava/lang/String;", "getTime", "()Ljava/time/LocalTime;", "getTimeStatus", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityTime$TimeStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "TimeStatus", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FlexEligibilityTime {

    @Nullable
    private final LocalTime time;

    @Nullable
    private final String timeDisplayString;

    @Nullable
    private final TimeStatus timeStatus;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityTime$TimeStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NOW", "LATER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum TimeStatus {
        NOW,
        LATER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<TimeStatus> getEntries() {
            return $ENTRIES;
        }
    }

    public FlexEligibilityTime(@Nullable String str, @Nullable LocalTime localTime, @Nullable TimeStatus timeStatus) {
        this.timeDisplayString = str;
        this.time = localTime;
        this.timeStatus = timeStatus;
    }

    public static /* synthetic */ FlexEligibilityTime copy$default(FlexEligibilityTime flexEligibilityTime, String str, LocalTime localTime, TimeStatus timeStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = flexEligibilityTime.timeDisplayString;
        }
        if ((i & 2) != 0) {
            localTime = flexEligibilityTime.time;
        }
        if ((i & 4) != 0) {
            timeStatus = flexEligibilityTime.timeStatus;
        }
        return flexEligibilityTime.copy(str, localTime, timeStatus);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimeDisplayString() {
        return this.timeDisplayString;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getTime() {
        return this.time;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TimeStatus getTimeStatus() {
        return this.timeStatus;
    }

    @NotNull
    public final FlexEligibilityTime copy(@Nullable String timeDisplayString, @Nullable LocalTime time, @Nullable TimeStatus timeStatus) {
        return new FlexEligibilityTime(timeDisplayString, time, timeStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexEligibilityTime)) {
            return false;
        }
        FlexEligibilityTime flexEligibilityTime = (FlexEligibilityTime) other;
        return Intrinsics.areEqual(this.timeDisplayString, flexEligibilityTime.timeDisplayString) && Intrinsics.areEqual(this.time, flexEligibilityTime.time) && this.timeStatus == flexEligibilityTime.timeStatus;
    }

    @Nullable
    public final LocalTime getTime() {
        return this.time;
    }

    @Nullable
    public final String getTimeDisplayString() {
        return this.timeDisplayString;
    }

    @Nullable
    public final TimeStatus getTimeStatus() {
        return this.timeStatus;
    }

    public int hashCode() {
        String str = this.timeDisplayString;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalTime localTime = this.time;
        int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
        TimeStatus timeStatus = this.timeStatus;
        return iHashCode2 + (timeStatus != null ? timeStatus.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlexEligibilityTime(timeDisplayString=" + this.timeDisplayString + ", time=" + this.time + ", timeStatus=" + this.timeStatus + ")";
    }
}
