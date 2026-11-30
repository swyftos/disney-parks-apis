package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003Ja\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOffersRequest;", "", "date", "Ljava/time/LocalDate;", "orderId", "", "orderItemId", "experienceIds", "", "offerSetIds", "guestIds", "prioritizedParkIdForOfferGeneration", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getDate", "()Ljava/time/LocalDate;", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getExperienceIds", "()Ljava/util/List;", "getOfferSetIds", "getGuestIds", "getPrioritizedParkIdForOfferGeneration", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOffersRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final List<String> experienceIds;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final List<String> offerSetIds;

    @NotNull
    private final String orderId;

    @NotNull
    private final String orderItemId;

    @NotNull
    private final String prioritizedParkIdForOfferGeneration;

    public PlanningOffersRequest(@NotNull LocalDate localDate, @NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "orderItemId");
        Intrinsics.checkNotNullParameter(list, "experienceIds");
        Intrinsics.checkNotNullParameter(list2, "offerSetIds");
        Intrinsics.checkNotNullParameter(list3, "guestIds");
        Intrinsics.checkNotNullParameter(str3, "prioritizedParkIdForOfferGeneration");
        this.date = localDate;
        this.orderId = str;
        this.orderItemId = str2;
        this.experienceIds = list;
        this.offerSetIds = list2;
        this.guestIds = list3;
        this.prioritizedParkIdForOfferGeneration = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOffersRequest copy$default(PlanningOffersRequest planningOffersRequest, LocalDate localDate, String str, String str2, List list, List list2, List list3, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningOffersRequest.date;
        }
        if ((i & 2) != 0) {
            str = planningOffersRequest.orderId;
        }
        if ((i & 4) != 0) {
            str2 = planningOffersRequest.orderItemId;
        }
        if ((i & 8) != 0) {
            list = planningOffersRequest.experienceIds;
        }
        if ((i & 16) != 0) {
            list2 = planningOffersRequest.offerSetIds;
        }
        if ((i & 32) != 0) {
            list3 = planningOffersRequest.guestIds;
        }
        if ((i & 64) != 0) {
            str3 = planningOffersRequest.prioritizedParkIdForOfferGeneration;
        }
        List list4 = list3;
        String str4 = str3;
        List list5 = list2;
        String str5 = str2;
        return planningOffersRequest.copy(localDate, str, str5, list, list5, list4, str4);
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
        return this.offerSetIds;
    }

    @NotNull
    public final List<String> component6() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrioritizedParkIdForOfferGeneration() {
        return this.prioritizedParkIdForOfferGeneration;
    }

    @NotNull
    public final PlanningOffersRequest copy(@NotNull LocalDate date, @NotNull String orderId, @NotNull String orderItemId, @NotNull List<String> experienceIds, @NotNull List<String> offerSetIds, @NotNull List<String> guestIds, @NotNull String prioritizedParkIdForOfferGeneration) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(orderItemId, "orderItemId");
        Intrinsics.checkNotNullParameter(experienceIds, "experienceIds");
        Intrinsics.checkNotNullParameter(offerSetIds, "offerSetIds");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(prioritizedParkIdForOfferGeneration, "prioritizedParkIdForOfferGeneration");
        return new PlanningOffersRequest(date, orderId, orderItemId, experienceIds, offerSetIds, guestIds, prioritizedParkIdForOfferGeneration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOffersRequest)) {
            return false;
        }
        PlanningOffersRequest planningOffersRequest = (PlanningOffersRequest) other;
        return Intrinsics.areEqual(this.date, planningOffersRequest.date) && Intrinsics.areEqual(this.orderId, planningOffersRequest.orderId) && Intrinsics.areEqual(this.orderItemId, planningOffersRequest.orderItemId) && Intrinsics.areEqual(this.experienceIds, planningOffersRequest.experienceIds) && Intrinsics.areEqual(this.offerSetIds, planningOffersRequest.offerSetIds) && Intrinsics.areEqual(this.guestIds, planningOffersRequest.guestIds) && Intrinsics.areEqual(this.prioritizedParkIdForOfferGeneration, planningOffersRequest.prioritizedParkIdForOfferGeneration);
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
    public final List<String> getOfferSetIds() {
        return this.offerSetIds;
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
    public final String getPrioritizedParkIdForOfferGeneration() {
        return this.prioritizedParkIdForOfferGeneration;
    }

    public int hashCode() {
        return (((((((((((this.date.hashCode() * 31) + this.orderId.hashCode()) * 31) + this.orderItemId.hashCode()) * 31) + this.experienceIds.hashCode()) * 31) + this.offerSetIds.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + this.prioritizedParkIdForOfferGeneration.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningOffersRequest(date=" + this.date + ", orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", experienceIds=" + this.experienceIds + ", offerSetIds=" + this.offerSetIds + ", guestIds=" + this.guestIds + ", prioritizedParkIdForOfferGeneration=" + this.prioritizedParkIdForOfferGeneration + ")";
    }
}
