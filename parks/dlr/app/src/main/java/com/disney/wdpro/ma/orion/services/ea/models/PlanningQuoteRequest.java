package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningQuoteRequest;", "", "date", "Ljava/time/LocalDate;", "guestIds", "", "", "productIds", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getGuestIds", "()Ljava/util/List;", "getProductIds", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningQuoteRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final List<String> productIds;

    public PlanningQuoteRequest(@NotNull LocalDate localDate, @NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(list2, "productIds");
        this.date = localDate;
        this.guestIds = list;
        this.productIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningQuoteRequest copy$default(PlanningQuoteRequest planningQuoteRequest, LocalDate localDate, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningQuoteRequest.date;
        }
        if ((i & 2) != 0) {
            list = planningQuoteRequest.guestIds;
        }
        if ((i & 4) != 0) {
            list2 = planningQuoteRequest.productIds;
        }
        return planningQuoteRequest.copy(localDate, list, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<String> component2() {
        return this.guestIds;
    }

    @NotNull
    public final List<String> component3() {
        return this.productIds;
    }

    @NotNull
    public final PlanningQuoteRequest copy(@NotNull LocalDate date, @NotNull List<String> guestIds, @NotNull List<String> productIds) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        return new PlanningQuoteRequest(date, guestIds, productIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningQuoteRequest)) {
            return false;
        }
        PlanningQuoteRequest planningQuoteRequest = (PlanningQuoteRequest) other;
        return Intrinsics.areEqual(this.date, planningQuoteRequest.date) && Intrinsics.areEqual(this.guestIds, planningQuoteRequest.guestIds) && Intrinsics.areEqual(this.productIds, planningQuoteRequest.productIds);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final List<String> getProductIds() {
        return this.productIds;
    }

    public int hashCode() {
        return (((this.date.hashCode() * 31) + this.guestIds.hashCode()) * 31) + this.productIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningQuoteRequest(date=" + this.date + ", guestIds=" + this.guestIds + ", productIds=" + this.productIds + ")";
    }
}
