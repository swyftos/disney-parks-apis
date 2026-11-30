package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOffersRequest;", "", "date", "Ljava/time/LocalDate;", "orderId", "", "orderItemId", "experienceIds", "", "guestIds", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getExperienceIds", "()Ljava/util/List;", "getGuestIds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOffersRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final List<String> experienceIds;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String orderId;

    @NotNull
    private final String orderItemId;

    public PlanningModifyPurchaseOffersRequest(@NotNull LocalDate localDate, @NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "orderItemId");
        Intrinsics.checkNotNullParameter(list, "experienceIds");
        Intrinsics.checkNotNullParameter(list2, "guestIds");
        this.date = localDate;
        this.orderId = str;
        this.orderItemId = str2;
        this.experienceIds = list;
        this.guestIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyPurchaseOffersRequest copy$default(PlanningModifyPurchaseOffersRequest planningModifyPurchaseOffersRequest, LocalDate localDate, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyPurchaseOffersRequest.date;
        }
        if ((i & 2) != 0) {
            str = planningModifyPurchaseOffersRequest.orderId;
        }
        if ((i & 4) != 0) {
            str2 = planningModifyPurchaseOffersRequest.orderItemId;
        }
        if ((i & 8) != 0) {
            list = planningModifyPurchaseOffersRequest.experienceIds;
        }
        if ((i & 16) != 0) {
            list2 = planningModifyPurchaseOffersRequest.guestIds;
        }
        List list3 = list2;
        String str3 = str2;
        return planningModifyPurchaseOffersRequest.copy(localDate, str, str3, list, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final List<String> component4() {
        return this.experienceIds;
    }

    @NotNull
    public final List<String> component5() {
        return this.guestIds;
    }

    @NotNull
    public final PlanningModifyPurchaseOffersRequest copy(@NotNull LocalDate date, @NotNull String orderId, @NotNull String orderItemId, @NotNull List<String> experienceIds, @NotNull List<String> guestIds) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(orderItemId, "orderItemId");
        Intrinsics.checkNotNullParameter(experienceIds, "experienceIds");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        return new PlanningModifyPurchaseOffersRequest(date, orderId, orderItemId, experienceIds, guestIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseOffersRequest)) {
            return false;
        }
        PlanningModifyPurchaseOffersRequest planningModifyPurchaseOffersRequest = (PlanningModifyPurchaseOffersRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyPurchaseOffersRequest.date) && Intrinsics.areEqual(this.orderId, planningModifyPurchaseOffersRequest.orderId) && Intrinsics.areEqual(this.orderItemId, planningModifyPurchaseOffersRequest.orderItemId) && Intrinsics.areEqual(this.experienceIds, planningModifyPurchaseOffersRequest.experienceIds) && Intrinsics.areEqual(this.guestIds, planningModifyPurchaseOffersRequest.guestIds);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<String> getExperienceIds() {
        return this.experienceIds;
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

    public int hashCode() {
        return (((((((this.date.hashCode() * 31) + this.orderId.hashCode()) * 31) + this.orderItemId.hashCode()) * 31) + this.experienceIds.hashCode()) * 31) + this.guestIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOffersRequest(date=" + this.date + ", orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", experienceIds=" + this.experienceIds + ", guestIds=" + this.guestIds + ")";
    }
}
