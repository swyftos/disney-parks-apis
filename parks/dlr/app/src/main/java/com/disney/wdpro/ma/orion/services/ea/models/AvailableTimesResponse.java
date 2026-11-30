package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/AvailableTimesResponse;", "", "hours", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/Hour;", "status", "Lcom/disney/wdpro/ma/orion/services/ea/models/AvailableTimesResponse$Status;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/AvailableTimesResponse$Status;)V", "getHours", "()Ljava/util/List;", "getStatus", "()Lcom/disney/wdpro/ma/orion/services/ea/models/AvailableTimesResponse$Status;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Status", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AvailableTimesResponse {

    @NotNull
    private final List<Hour> hours;

    @NotNull
    private final Status status;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/AvailableTimesResponse$Status;", "", "<init>", "(Ljava/lang/String;I)V", "PARK_HOPPING", "NONE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        PARK_HOPPING,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public AvailableTimesResponse(@NotNull List<Hour> list, @NotNull Status status) {
        Intrinsics.checkNotNullParameter(list, "hours");
        Intrinsics.checkNotNullParameter(status, "status");
        this.hours = list;
        this.status = status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvailableTimesResponse copy$default(AvailableTimesResponse availableTimesResponse, List list, Status status, int i, Object obj) {
        if ((i & 1) != 0) {
            list = availableTimesResponse.hours;
        }
        if ((i & 2) != 0) {
            status = availableTimesResponse.status;
        }
        return availableTimesResponse.copy(list, status);
    }

    @NotNull
    public final List<Hour> component1() {
        return this.hours;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final AvailableTimesResponse copy(@NotNull List<Hour> hours, @NotNull Status status) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(status, "status");
        return new AvailableTimesResponse(hours, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailableTimesResponse)) {
            return false;
        }
        AvailableTimesResponse availableTimesResponse = (AvailableTimesResponse) other;
        return Intrinsics.areEqual(this.hours, availableTimesResponse.hours) && this.status == availableTimesResponse.status;
    }

    @NotNull
    public final List<Hour> getHours() {
        return this.hours;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.hours.hashCode() * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "AvailableTimesResponse(hours=" + this.hours + ", status=" + this.status + ")";
    }
}
