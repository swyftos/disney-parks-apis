package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003Jc\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningEligibilityReasonMetadata;", "", "eligibleDateTime", "Ljava/time/LocalDateTime;", "productContentIds", "", "", "facilityIds", "facilityId", "selectionLimit", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestSelectionLimit;", "parkIds", "<init>", "(Ljava/time/LocalDateTime;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestSelectionLimit;Ljava/util/List;)V", "getEligibleDateTime", "()Ljava/time/LocalDateTime;", "getProductContentIds", "()Ljava/util/List;", "getFacilityIds", "getFacilityId", "()Ljava/lang/String;", "getSelectionLimit", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestSelectionLimit;", "getParkIds", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningEligibilityReasonMetadata {

    @Nullable
    private final LocalDateTime eligibleDateTime;

    @Nullable
    private final String facilityId;

    @Nullable
    private final List<String> facilityIds;

    @Nullable
    private final List<String> parkIds;

    @Nullable
    private final List<String> productContentIds;

    @Nullable
    private final GuestSelectionLimit selectionLimit;

    public PlanningEligibilityReasonMetadata(@Nullable LocalDateTime localDateTime, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str, @Nullable GuestSelectionLimit guestSelectionLimit, @Nullable List<String> list3) {
        this.eligibleDateTime = localDateTime;
        this.productContentIds = list;
        this.facilityIds = list2;
        this.facilityId = str;
        this.selectionLimit = guestSelectionLimit;
        this.parkIds = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningEligibilityReasonMetadata copy$default(PlanningEligibilityReasonMetadata planningEligibilityReasonMetadata, LocalDateTime localDateTime, List list, List list2, String str, GuestSelectionLimit guestSelectionLimit, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = planningEligibilityReasonMetadata.eligibleDateTime;
        }
        if ((i & 2) != 0) {
            list = planningEligibilityReasonMetadata.productContentIds;
        }
        if ((i & 4) != 0) {
            list2 = planningEligibilityReasonMetadata.facilityIds;
        }
        if ((i & 8) != 0) {
            str = planningEligibilityReasonMetadata.facilityId;
        }
        if ((i & 16) != 0) {
            guestSelectionLimit = planningEligibilityReasonMetadata.selectionLimit;
        }
        if ((i & 32) != 0) {
            list3 = planningEligibilityReasonMetadata.parkIds;
        }
        GuestSelectionLimit guestSelectionLimit2 = guestSelectionLimit;
        List list4 = list3;
        return planningEligibilityReasonMetadata.copy(localDateTime, list, list2, str, guestSelectionLimit2, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getEligibleDateTime() {
        return this.eligibleDateTime;
    }

    @Nullable
    public final List<String> component2() {
        return this.productContentIds;
    }

    @Nullable
    public final List<String> component3() {
        return this.facilityIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GuestSelectionLimit getSelectionLimit() {
        return this.selectionLimit;
    }

    @Nullable
    public final List<String> component6() {
        return this.parkIds;
    }

    @NotNull
    public final PlanningEligibilityReasonMetadata copy(@Nullable LocalDateTime eligibleDateTime, @Nullable List<String> productContentIds, @Nullable List<String> facilityIds, @Nullable String facilityId, @Nullable GuestSelectionLimit selectionLimit, @Nullable List<String> parkIds) {
        return new PlanningEligibilityReasonMetadata(eligibleDateTime, productContentIds, facilityIds, facilityId, selectionLimit, parkIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningEligibilityReasonMetadata)) {
            return false;
        }
        PlanningEligibilityReasonMetadata planningEligibilityReasonMetadata = (PlanningEligibilityReasonMetadata) other;
        return Intrinsics.areEqual(this.eligibleDateTime, planningEligibilityReasonMetadata.eligibleDateTime) && Intrinsics.areEqual(this.productContentIds, planningEligibilityReasonMetadata.productContentIds) && Intrinsics.areEqual(this.facilityIds, planningEligibilityReasonMetadata.facilityIds) && Intrinsics.areEqual(this.facilityId, planningEligibilityReasonMetadata.facilityId) && Intrinsics.areEqual(this.selectionLimit, planningEligibilityReasonMetadata.selectionLimit) && Intrinsics.areEqual(this.parkIds, planningEligibilityReasonMetadata.parkIds);
    }

    @Nullable
    public final LocalDateTime getEligibleDateTime() {
        return this.eligibleDateTime;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final List<String> getFacilityIds() {
        return this.facilityIds;
    }

    @Nullable
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    @Nullable
    public final List<String> getProductContentIds() {
        return this.productContentIds;
    }

    @Nullable
    public final GuestSelectionLimit getSelectionLimit() {
        return this.selectionLimit;
    }

    public int hashCode() {
        LocalDateTime localDateTime = this.eligibleDateTime;
        int iHashCode = (localDateTime == null ? 0 : localDateTime.hashCode()) * 31;
        List<String> list = this.productContentIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.facilityIds;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.facilityId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        GuestSelectionLimit guestSelectionLimit = this.selectionLimit;
        int iHashCode5 = (iHashCode4 + (guestSelectionLimit == null ? 0 : guestSelectionLimit.hashCode())) * 31;
        List<String> list3 = this.parkIds;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningEligibilityReasonMetadata(eligibleDateTime=" + this.eligibleDateTime + ", productContentIds=" + this.productContentIds + ", facilityIds=" + this.facilityIds + ", facilityId=" + this.facilityId + ", selectionLimit=" + this.selectionLimit + ", parkIds=" + this.parkIds + ")";
    }
}
