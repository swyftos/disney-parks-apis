package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningPurchaseGuestsRequest;", "", "date", "Ljava/time/LocalDate;", "productIds", "", "", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getProductIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningPurchaseGuestsRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<String> productIds;

    public PlanningPurchaseGuestsRequest(@Nullable LocalDate localDate, @Nullable List<String> list) {
        this.date = localDate;
        this.productIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningPurchaseGuestsRequest copy$default(PlanningPurchaseGuestsRequest planningPurchaseGuestsRequest, LocalDate localDate, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningPurchaseGuestsRequest.date;
        }
        if ((i & 2) != 0) {
            list = planningPurchaseGuestsRequest.productIds;
        }
        return planningPurchaseGuestsRequest.copy(localDate, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> component2() {
        return this.productIds;
    }

    @NotNull
    public final PlanningPurchaseGuestsRequest copy(@Nullable LocalDate date, @Nullable List<String> productIds) {
        return new PlanningPurchaseGuestsRequest(date, productIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningPurchaseGuestsRequest)) {
            return false;
        }
        PlanningPurchaseGuestsRequest planningPurchaseGuestsRequest = (PlanningPurchaseGuestsRequest) other;
        return Intrinsics.areEqual(this.date, planningPurchaseGuestsRequest.date) && Intrinsics.areEqual(this.productIds, planningPurchaseGuestsRequest.productIds);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> getProductIds() {
        return this.productIds;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        List<String> list = this.productIds;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningPurchaseGuestsRequest(date=" + this.date + ", productIds=" + this.productIds + ")";
    }
}
