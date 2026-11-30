package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseBundleExperiencesRequest;", "", "date", "Ljava/time/LocalDate;", "guestIds", "", "", "parkId", "orderId", "orderItemId", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/time/LocalDate;", "getGuestIds", "()Ljava/util/List;", "getParkId", "()Ljava/lang/String;", "getOrderId", "getOrderItemId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseBundleExperiencesRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String orderId;

    @NotNull
    private final String orderItemId;

    @NotNull
    private final String parkId;

    public PlanningModifyPurchaseBundleExperiencesRequest(@NotNull LocalDate localDate, @NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(str, "parkId");
        Intrinsics.checkNotNullParameter(str2, "orderId");
        Intrinsics.checkNotNullParameter(str3, "orderItemId");
        this.date = localDate;
        this.guestIds = list;
        this.parkId = str;
        this.orderId = str2;
        this.orderItemId = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyPurchaseBundleExperiencesRequest copy$default(PlanningModifyPurchaseBundleExperiencesRequest planningModifyPurchaseBundleExperiencesRequest, LocalDate localDate, List list, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyPurchaseBundleExperiencesRequest.date;
        }
        if ((i & 2) != 0) {
            list = planningModifyPurchaseBundleExperiencesRequest.guestIds;
        }
        if ((i & 4) != 0) {
            str = planningModifyPurchaseBundleExperiencesRequest.parkId;
        }
        if ((i & 8) != 0) {
            str2 = planningModifyPurchaseBundleExperiencesRequest.orderId;
        }
        if ((i & 16) != 0) {
            str3 = planningModifyPurchaseBundleExperiencesRequest.orderItemId;
        }
        String str4 = str3;
        String str5 = str;
        return planningModifyPurchaseBundleExperiencesRequest.copy(localDate, list, str5, str2, str4);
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
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final PlanningModifyPurchaseBundleExperiencesRequest copy(@NotNull LocalDate date, @NotNull List<String> guestIds, @NotNull String parkId, @NotNull String orderId, @NotNull String orderItemId) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(orderItemId, "orderItemId");
        return new PlanningModifyPurchaseBundleExperiencesRequest(date, guestIds, parkId, orderId, orderItemId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseBundleExperiencesRequest)) {
            return false;
        }
        PlanningModifyPurchaseBundleExperiencesRequest planningModifyPurchaseBundleExperiencesRequest = (PlanningModifyPurchaseBundleExperiencesRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyPurchaseBundleExperiencesRequest.date) && Intrinsics.areEqual(this.guestIds, planningModifyPurchaseBundleExperiencesRequest.guestIds) && Intrinsics.areEqual(this.parkId, planningModifyPurchaseBundleExperiencesRequest.parkId) && Intrinsics.areEqual(this.orderId, planningModifyPurchaseBundleExperiencesRequest.orderId) && Intrinsics.areEqual(this.orderItemId, planningModifyPurchaseBundleExperiencesRequest.orderItemId);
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
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        return (((((((this.date.hashCode() * 31) + this.guestIds.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.orderId.hashCode()) * 31) + this.orderItemId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseBundleExperiencesRequest(date=" + this.date + ", guestIds=" + this.guestIds + ", parkId=" + this.parkId + ", orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ")";
    }
}
