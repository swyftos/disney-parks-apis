package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOffersRequest;", "", "date", "Ljava/time/LocalDate;", "orderId", "", "orderItemId", "experienceIds", "", "guestIds", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getExperienceIds", "()Ljava/util/List;", "getGuestIds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOffersRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<String> experienceIds;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String orderId;

    @Nullable
    private final String orderItemId;

    public PlanningModifyPurchaseOffersRequest(@Nullable LocalDate localDate, @Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable List<String> list2) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @Nullable
    public final List<String> component4() {
        return this.experienceIds;
    }

    @Nullable
    public final List<String> component5() {
        return this.guestIds;
    }

    @NotNull
    public final PlanningModifyPurchaseOffersRequest copy(@Nullable LocalDate date, @Nullable String orderId, @Nullable String orderItemId, @Nullable List<String> experienceIds, @Nullable List<String> guestIds) {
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

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> getExperienceIds() {
        return this.experienceIds;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        String str = this.orderId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderItemId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.experienceIds;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.guestIds;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOffersRequest(date=" + this.date + ", orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", experienceIds=" + this.experienceIds + ", guestIds=" + this.guestIds + ")";
    }
}
