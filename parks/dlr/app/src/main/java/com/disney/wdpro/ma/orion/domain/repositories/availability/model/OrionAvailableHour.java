package com.disney.wdpro.ma.orion.domain.repositories.availability.model;

import java.time.LocalTime;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableHour;", "", "hour", "Ljava/time/LocalTime;", "times", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTime;", "<init>", "(Ljava/time/LocalTime;Ljava/util/Set;)V", "getHour", "()Ljava/time/LocalTime;", "getTimes", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionAvailableHour {

    @NotNull
    private final LocalTime hour;

    @NotNull
    private final Set<OrionAvailableTime> times;

    public OrionAvailableHour(@NotNull LocalTime localTime, @NotNull Set<OrionAvailableTime> set) {
        Intrinsics.checkNotNullParameter(localTime, "hour");
        Intrinsics.checkNotNullParameter(set, "times");
        this.hour = localTime;
        this.times = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionAvailableHour copy$default(OrionAvailableHour orionAvailableHour, LocalTime localTime, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            localTime = orionAvailableHour.hour;
        }
        if ((i & 2) != 0) {
            set = orionAvailableHour.times;
        }
        return orionAvailableHour.copy(localTime, set);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getHour() {
        return this.hour;
    }

    @NotNull
    public final Set<OrionAvailableTime> component2() {
        return this.times;
    }

    @NotNull
    public final OrionAvailableHour copy(@NotNull LocalTime hour, @NotNull Set<OrionAvailableTime> times) {
        Intrinsics.checkNotNullParameter(hour, "hour");
        Intrinsics.checkNotNullParameter(times, "times");
        return new OrionAvailableHour(hour, times);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionAvailableHour)) {
            return false;
        }
        OrionAvailableHour orionAvailableHour = (OrionAvailableHour) other;
        return Intrinsics.areEqual(this.hour, orionAvailableHour.hour) && Intrinsics.areEqual(this.times, orionAvailableHour.times);
    }

    @NotNull
    public final LocalTime getHour() {
        return this.hour;
    }

    @NotNull
    public final Set<OrionAvailableTime> getTimes() {
        return this.times;
    }

    public int hashCode() {
        return (this.hour.hashCode() * 31) + this.times.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionAvailableHour(hour=" + this.hour + ", times=" + this.times + ")";
    }
}
