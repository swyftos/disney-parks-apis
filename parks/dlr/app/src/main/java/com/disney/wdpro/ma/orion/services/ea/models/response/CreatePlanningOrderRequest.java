package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreatePlanningOrderRequest;", "", "date", "Ljava/time/LocalDate;", "guestIds", "", "", "productIds", "prioritizedParkIdForOfferGeneration", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getDate", "()Ljava/time/LocalDate;", "getGuestIds", "()Ljava/util/List;", "getProductIds", "getPrioritizedParkIdForOfferGeneration", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreatePlanningOrderRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String prioritizedParkIdForOfferGeneration;

    @Nullable
    private final List<String> productIds;

    public CreatePlanningOrderRequest(@Nullable LocalDate localDate, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str) {
        this.date = localDate;
        this.guestIds = list;
        this.productIds = list2;
        this.prioritizedParkIdForOfferGeneration = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreatePlanningOrderRequest copy$default(CreatePlanningOrderRequest createPlanningOrderRequest, LocalDate localDate, List list, List list2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = createPlanningOrderRequest.date;
        }
        if ((i & 2) != 0) {
            list = createPlanningOrderRequest.guestIds;
        }
        if ((i & 4) != 0) {
            list2 = createPlanningOrderRequest.productIds;
        }
        if ((i & 8) != 0) {
            str = createPlanningOrderRequest.prioritizedParkIdForOfferGeneration;
        }
        return createPlanningOrderRequest.copy(localDate, list, list2, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> component2() {
        return this.guestIds;
    }

    @Nullable
    public final List<String> component3() {
        return this.productIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrioritizedParkIdForOfferGeneration() {
        return this.prioritizedParkIdForOfferGeneration;
    }

    @NotNull
    public final CreatePlanningOrderRequest copy(@Nullable LocalDate date, @Nullable List<String> guestIds, @Nullable List<String> productIds, @Nullable String prioritizedParkIdForOfferGeneration) {
        return new CreatePlanningOrderRequest(date, guestIds, productIds, prioritizedParkIdForOfferGeneration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreatePlanningOrderRequest)) {
            return false;
        }
        CreatePlanningOrderRequest createPlanningOrderRequest = (CreatePlanningOrderRequest) other;
        return Intrinsics.areEqual(this.date, createPlanningOrderRequest.date) && Intrinsics.areEqual(this.guestIds, createPlanningOrderRequest.guestIds) && Intrinsics.areEqual(this.productIds, createPlanningOrderRequest.productIds) && Intrinsics.areEqual(this.prioritizedParkIdForOfferGeneration, createPlanningOrderRequest.prioritizedParkIdForOfferGeneration);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getPrioritizedParkIdForOfferGeneration() {
        return this.prioritizedParkIdForOfferGeneration;
    }

    @Nullable
    public final List<String> getProductIds() {
        return this.productIds;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        List<String> list = this.guestIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.productIds;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.prioritizedParkIdForOfferGeneration;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreatePlanningOrderRequest(date=" + this.date + ", guestIds=" + this.guestIds + ", productIds=" + this.productIds + ", prioritizedParkIdForOfferGeneration=" + this.prioritizedParkIdForOfferGeneration + ")";
    }
}
