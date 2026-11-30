package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningBundleExperiencesRequest;", "", "date", "Ljava/time/LocalDate;", "guestIds", "", "", "parkId", "orderId", "existingOfferIds", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getGuestIds", "()Ljava/util/List;", "getParkId", "()Ljava/lang/String;", "getOrderId", "getExistingOfferIds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningBundleExperiencesRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<String> existingOfferIds;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String orderId;

    @Nullable
    private final String parkId;

    public PlanningBundleExperiencesRequest(@Nullable LocalDate localDate, @Nullable List<String> list, @Nullable String str, @Nullable String str2, @Nullable List<String> list2) {
        this.date = localDate;
        this.guestIds = list;
        this.parkId = str;
        this.orderId = str2;
        this.existingOfferIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningBundleExperiencesRequest copy$default(PlanningBundleExperiencesRequest planningBundleExperiencesRequest, LocalDate localDate, List list, String str, String str2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningBundleExperiencesRequest.date;
        }
        if ((i & 2) != 0) {
            list = planningBundleExperiencesRequest.guestIds;
        }
        if ((i & 4) != 0) {
            str = planningBundleExperiencesRequest.parkId;
        }
        if ((i & 8) != 0) {
            str2 = planningBundleExperiencesRequest.orderId;
        }
        if ((i & 16) != 0) {
            list2 = planningBundleExperiencesRequest.existingOfferIds;
        }
        List list3 = list2;
        String str3 = str;
        return planningBundleExperiencesRequest.copy(localDate, list, str3, str2, list3);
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
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final List<String> component5() {
        return this.existingOfferIds;
    }

    @NotNull
    public final PlanningBundleExperiencesRequest copy(@Nullable LocalDate date, @Nullable List<String> guestIds, @Nullable String parkId, @Nullable String orderId, @Nullable List<String> existingOfferIds) {
        return new PlanningBundleExperiencesRequest(date, guestIds, parkId, orderId, existingOfferIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningBundleExperiencesRequest)) {
            return false;
        }
        PlanningBundleExperiencesRequest planningBundleExperiencesRequest = (PlanningBundleExperiencesRequest) other;
        return Intrinsics.areEqual(this.date, planningBundleExperiencesRequest.date) && Intrinsics.areEqual(this.guestIds, planningBundleExperiencesRequest.guestIds) && Intrinsics.areEqual(this.parkId, planningBundleExperiencesRequest.parkId) && Intrinsics.areEqual(this.orderId, planningBundleExperiencesRequest.orderId) && Intrinsics.areEqual(this.existingOfferIds, planningBundleExperiencesRequest.existingOfferIds);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> getExistingOfferIds() {
        return this.existingOfferIds;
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
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        List<String> list = this.guestIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.parkId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.existingOfferIds;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningBundleExperiencesRequest(date=" + this.date + ", guestIds=" + this.guestIds + ", parkId=" + this.parkId + ", orderId=" + this.orderId + ", existingOfferIds=" + this.existingOfferIds + ")";
    }
}
