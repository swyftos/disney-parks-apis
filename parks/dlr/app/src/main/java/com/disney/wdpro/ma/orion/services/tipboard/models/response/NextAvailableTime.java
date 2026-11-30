package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/NextAvailableTime;", "", "startTime", "Ljava/time/LocalTime;", "displayStartTime", "", "endTime", "displayEndTime", "<init>", "(Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;)V", "getStartTime", "()Ljava/time/LocalTime;", "getDisplayStartTime", "()Ljava/lang/String;", "getEndTime", "getDisplayEndTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NextAvailableTime {

    @Nullable
    private final String displayEndTime;

    @Nullable
    private final String displayStartTime;

    @Nullable
    private final LocalTime endTime;

    @Nullable
    private final LocalTime startTime;

    public NextAvailableTime(@Nullable LocalTime localTime, @Nullable String str, @Nullable LocalTime localTime2, @Nullable String str2) {
        this.startTime = localTime;
        this.displayStartTime = str;
        this.endTime = localTime2;
        this.displayEndTime = str2;
    }

    public static /* synthetic */ NextAvailableTime copy$default(NextAvailableTime nextAvailableTime, LocalTime localTime, String str, LocalTime localTime2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            localTime = nextAvailableTime.startTime;
        }
        if ((i & 2) != 0) {
            str = nextAvailableTime.displayStartTime;
        }
        if ((i & 4) != 0) {
            localTime2 = nextAvailableTime.endTime;
        }
        if ((i & 8) != 0) {
            str2 = nextAvailableTime.displayEndTime;
        }
        return nextAvailableTime.copy(localTime, str, localTime2, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @NotNull
    public final NextAvailableTime copy(@Nullable LocalTime startTime, @Nullable String displayStartTime, @Nullable LocalTime endTime, @Nullable String displayEndTime) {
        return new NextAvailableTime(startTime, displayStartTime, endTime, displayEndTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextAvailableTime)) {
            return false;
        }
        NextAvailableTime nextAvailableTime = (NextAvailableTime) other;
        return Intrinsics.areEqual(this.startTime, nextAvailableTime.startTime) && Intrinsics.areEqual(this.displayStartTime, nextAvailableTime.displayStartTime) && Intrinsics.areEqual(this.endTime, nextAvailableTime.endTime) && Intrinsics.areEqual(this.displayEndTime, nextAvailableTime.displayEndTime);
    }

    @Nullable
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @Nullable
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @Nullable
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        LocalTime localTime = this.startTime;
        int iHashCode = (localTime == null ? 0 : localTime.hashCode()) * 31;
        String str = this.displayStartTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalTime localTime2 = this.endTime;
        int iHashCode3 = (iHashCode2 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        String str2 = this.displayEndTime;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NextAvailableTime(startTime=" + this.startTime + ", displayStartTime=" + this.displayStartTime + ", endTime=" + this.endTime + ", displayEndTime=" + this.displayEndTime + ")";
    }
}
