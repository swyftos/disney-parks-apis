package com.disney.wdpro.ma.orion.domain.repositories.availability.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesWithGuestStatus;", "", "status", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesGuestStatus;", "availableHours", "", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableHour;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesGuestStatus;Ljava/util/Map;)V", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesGuestStatus;", "getAvailableHours", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionAvailableTimesWithGuestStatus {

    @NotNull
    private final Map<String, OrionAvailableHour> availableHours;

    @NotNull
    private final OrionAvailableTimesGuestStatus status;

    public OrionAvailableTimesWithGuestStatus(@NotNull OrionAvailableTimesGuestStatus orionAvailableTimesGuestStatus, @NotNull Map<String, OrionAvailableHour> map) {
        Intrinsics.checkNotNullParameter(orionAvailableTimesGuestStatus, "status");
        Intrinsics.checkNotNullParameter(map, "availableHours");
        this.status = orionAvailableTimesGuestStatus;
        this.availableHours = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionAvailableTimesWithGuestStatus copy$default(OrionAvailableTimesWithGuestStatus orionAvailableTimesWithGuestStatus, OrionAvailableTimesGuestStatus orionAvailableTimesGuestStatus, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            orionAvailableTimesGuestStatus = orionAvailableTimesWithGuestStatus.status;
        }
        if ((i & 2) != 0) {
            map = orionAvailableTimesWithGuestStatus.availableHours;
        }
        return orionAvailableTimesWithGuestStatus.copy(orionAvailableTimesGuestStatus, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionAvailableTimesGuestStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final Map<String, OrionAvailableHour> component2() {
        return this.availableHours;
    }

    @NotNull
    public final OrionAvailableTimesWithGuestStatus copy(@NotNull OrionAvailableTimesGuestStatus status, @NotNull Map<String, OrionAvailableHour> availableHours) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(availableHours, "availableHours");
        return new OrionAvailableTimesWithGuestStatus(status, availableHours);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionAvailableTimesWithGuestStatus)) {
            return false;
        }
        OrionAvailableTimesWithGuestStatus orionAvailableTimesWithGuestStatus = (OrionAvailableTimesWithGuestStatus) other;
        return this.status == orionAvailableTimesWithGuestStatus.status && Intrinsics.areEqual(this.availableHours, orionAvailableTimesWithGuestStatus.availableHours);
    }

    @NotNull
    public final Map<String, OrionAvailableHour> getAvailableHours() {
        return this.availableHours;
    }

    @NotNull
    public final OrionAvailableTimesGuestStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + this.availableHours.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionAvailableTimesWithGuestStatus(status=" + this.status + ", availableHours=" + this.availableHours + ")";
    }
}
