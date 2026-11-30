package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/NextAvailableTime;", "", "startTime", "Ljava/time/LocalTime;", "displayStartTime", "", "endTime", "displayEndTime", "<init>", "(Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;)V", "getStartTime", "()Ljava/time/LocalTime;", "getDisplayStartTime", "()Ljava/lang/String;", "getEndTime", "getDisplayEndTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NextAvailableTime {

    @NotNull
    private final String displayEndTime;

    @NotNull
    private final String displayStartTime;

    @NotNull
    private final LocalTime endTime;

    @NotNull
    private final LocalTime startTime;

    public NextAvailableTime(@NotNull LocalTime localTime, @NotNull String str, @NotNull LocalTime localTime2, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(localTime, "startTime");
        Intrinsics.checkNotNullParameter(str, "displayStartTime");
        Intrinsics.checkNotNullParameter(localTime2, "endTime");
        Intrinsics.checkNotNullParameter(str2, "displayEndTime");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @NotNull
    public final NextAvailableTime copy(@NotNull LocalTime startTime, @NotNull String displayStartTime, @NotNull LocalTime endTime, @NotNull String displayEndTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(displayStartTime, "displayStartTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(displayEndTime, "displayEndTime");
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

    @NotNull
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @NotNull
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @NotNull
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((((this.startTime.hashCode() * 31) + this.displayStartTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.displayEndTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "NextAvailableTime(startTime=" + this.startTime + ", displayStartTime=" + this.displayStartTime + ", endTime=" + this.endTime + ", displayEndTime=" + this.displayEndTime + ")";
    }
}
