package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/DineResponse;", "", "preferredDining", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/Dining;", "availableDining", "closedDining", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ClosedDining;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPreferredDining", "()Ljava/util/List;", "getAvailableDining", "getClosedDining", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DineResponse {

    @NotNull
    private final List<Dining> availableDining;

    @NotNull
    private final List<ClosedDining> closedDining;

    @NotNull
    private final List<Dining> preferredDining;

    public DineResponse(@NotNull List<Dining> list, @NotNull List<Dining> list2, @NotNull List<ClosedDining> list3) {
        Intrinsics.checkNotNullParameter(list, "preferredDining");
        Intrinsics.checkNotNullParameter(list2, "availableDining");
        Intrinsics.checkNotNullParameter(list3, "closedDining");
        this.preferredDining = list;
        this.availableDining = list2;
        this.closedDining = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DineResponse copy$default(DineResponse dineResponse, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dineResponse.preferredDining;
        }
        if ((i & 2) != 0) {
            list2 = dineResponse.availableDining;
        }
        if ((i & 4) != 0) {
            list3 = dineResponse.closedDining;
        }
        return dineResponse.copy(list, list2, list3);
    }

    @NotNull
    public final List<Dining> component1() {
        return this.preferredDining;
    }

    @NotNull
    public final List<Dining> component2() {
        return this.availableDining;
    }

    @NotNull
    public final List<ClosedDining> component3() {
        return this.closedDining;
    }

    @NotNull
    public final DineResponse copy(@NotNull List<Dining> preferredDining, @NotNull List<Dining> availableDining, @NotNull List<ClosedDining> closedDining) {
        Intrinsics.checkNotNullParameter(preferredDining, "preferredDining");
        Intrinsics.checkNotNullParameter(availableDining, "availableDining");
        Intrinsics.checkNotNullParameter(closedDining, "closedDining");
        return new DineResponse(preferredDining, availableDining, closedDining);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineResponse)) {
            return false;
        }
        DineResponse dineResponse = (DineResponse) other;
        return Intrinsics.areEqual(this.preferredDining, dineResponse.preferredDining) && Intrinsics.areEqual(this.availableDining, dineResponse.availableDining) && Intrinsics.areEqual(this.closedDining, dineResponse.closedDining);
    }

    @NotNull
    public final List<Dining> getAvailableDining() {
        return this.availableDining;
    }

    @NotNull
    public final List<ClosedDining> getClosedDining() {
        return this.closedDining;
    }

    @NotNull
    public final List<Dining> getPreferredDining() {
        return this.preferredDining;
    }

    public int hashCode() {
        return (((this.preferredDining.hashCode() * 31) + this.availableDining.hashCode()) * 31) + this.closedDining.hashCode();
    }

    @NotNull
    public String toString() {
        return "DineResponse(preferredDining=" + this.preferredDining + ", availableDining=" + this.availableDining + ", closedDining=" + this.closedDining + ")";
    }
}
