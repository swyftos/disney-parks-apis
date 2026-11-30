package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Hour;", "", "hour", "Ljava/time/LocalTime;", "dateTime", "Ljava/time/LocalDateTime;", "displayHour", "", "times", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Time;", "<init>", "(Ljava/time/LocalTime;Ljava/time/LocalDateTime;Ljava/lang/String;Ljava/util/List;)V", "getHour", "()Ljava/time/LocalTime;", "getDateTime", "()Ljava/time/LocalDateTime;", "getDisplayHour", "()Ljava/lang/String;", "getTimes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Hour {

    @Nullable
    private final LocalDateTime dateTime;

    @Nullable
    private final String displayHour;

    @Nullable
    private final LocalTime hour;

    @Nullable
    private final List<Time> times;

    public Hour(@Nullable LocalTime localTime, @Nullable LocalDateTime localDateTime, @Nullable String str, @Nullable List<Time> list) {
        this.hour = localTime;
        this.dateTime = localDateTime;
        this.displayHour = str;
        this.times = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Hour copy$default(Hour hour, LocalTime localTime, LocalDateTime localDateTime, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            localTime = hour.hour;
        }
        if ((i & 2) != 0) {
            localDateTime = hour.dateTime;
        }
        if ((i & 4) != 0) {
            str = hour.displayHour;
        }
        if ((i & 8) != 0) {
            list = hour.times;
        }
        return hour.copy(localTime, localDateTime, str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getHour() {
        return this.hour;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayHour() {
        return this.displayHour;
    }

    @Nullable
    public final List<Time> component4() {
        return this.times;
    }

    @NotNull
    public final Hour copy(@Nullable LocalTime hour, @Nullable LocalDateTime dateTime, @Nullable String displayHour, @Nullable List<Time> times) {
        return new Hour(hour, dateTime, displayHour, times);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Hour)) {
            return false;
        }
        Hour hour = (Hour) other;
        return Intrinsics.areEqual(this.hour, hour.hour) && Intrinsics.areEqual(this.dateTime, hour.dateTime) && Intrinsics.areEqual(this.displayHour, hour.displayHour) && Intrinsics.areEqual(this.times, hour.times);
    }

    @Nullable
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    @Nullable
    public final String getDisplayHour() {
        return this.displayHour;
    }

    @Nullable
    public final LocalTime getHour() {
        return this.hour;
    }

    @Nullable
    public final List<Time> getTimes() {
        return this.times;
    }

    public int hashCode() {
        LocalTime localTime = this.hour;
        int iHashCode = (localTime == null ? 0 : localTime.hashCode()) * 31;
        LocalDateTime localDateTime = this.dateTime;
        int iHashCode2 = (iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str = this.displayHour;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<Time> list = this.times;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Hour(hour=" + this.hour + ", dateTime=" + this.dateTime + ", displayHour=" + this.displayHour + ", times=" + this.times + ")";
    }
}
