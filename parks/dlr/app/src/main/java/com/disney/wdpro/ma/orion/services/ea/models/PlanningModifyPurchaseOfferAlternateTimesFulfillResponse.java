package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse;", "", "offerSetId", "", "offerId", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse$OfferType;", "experienceId", "updatedPlanningOfferDisplayItem", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItineraryUpdatedOfferItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse$OfferType;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItineraryUpdatedOfferItem;)V", "getOfferSetId", "()Ljava/lang/String;", "getOfferId", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse$OfferType;", "getExperienceId", "getUpdatedPlanningOfferDisplayItem", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItineraryUpdatedOfferItem;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOfferAlternateTimesFulfillResponse {

    @NotNull
    private final String experienceId;

    @NotNull
    private final String offerId;

    @NotNull
    private final String offerSetId;

    @NotNull
    private final OfferType offerType;

    @Nullable
    private final PlanningItineraryUpdatedOfferItem updatedPlanningOfferDisplayItem;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningModifyPurchaseOfferAlternateTimesFulfillResponse(@NotNull String str, @NotNull String str2, @NotNull OfferType offerType, @NotNull String str3, @Nullable PlanningItineraryUpdatedOfferItem planningItineraryUpdatedOfferItem) {
        Intrinsics.checkNotNullParameter(str, "offerSetId");
        Intrinsics.checkNotNullParameter(str2, "offerId");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(str3, "experienceId");
        this.offerSetId = str;
        this.offerId = str2;
        this.offerType = offerType;
        this.experienceId = str3;
        this.updatedPlanningOfferDisplayItem = planningItineraryUpdatedOfferItem;
    }

    public static /* synthetic */ PlanningModifyPurchaseOfferAlternateTimesFulfillResponse copy$default(PlanningModifyPurchaseOfferAlternateTimesFulfillResponse planningModifyPurchaseOfferAlternateTimesFulfillResponse, String str, String str2, OfferType offerType, String str3, PlanningItineraryUpdatedOfferItem planningItineraryUpdatedOfferItem, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningModifyPurchaseOfferAlternateTimesFulfillResponse.offerSetId;
        }
        if ((i & 2) != 0) {
            str2 = planningModifyPurchaseOfferAlternateTimesFulfillResponse.offerId;
        }
        if ((i & 4) != 0) {
            offerType = planningModifyPurchaseOfferAlternateTimesFulfillResponse.offerType;
        }
        if ((i & 8) != 0) {
            str3 = planningModifyPurchaseOfferAlternateTimesFulfillResponse.experienceId;
        }
        if ((i & 16) != 0) {
            planningItineraryUpdatedOfferItem = planningModifyPurchaseOfferAlternateTimesFulfillResponse.updatedPlanningOfferDisplayItem;
        }
        PlanningItineraryUpdatedOfferItem planningItineraryUpdatedOfferItem2 = planningItineraryUpdatedOfferItem;
        OfferType offerType2 = offerType;
        return planningModifyPurchaseOfferAlternateTimesFulfillResponse.copy(str, str2, offerType2, str3, planningItineraryUpdatedOfferItem2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PlanningItineraryUpdatedOfferItem getUpdatedPlanningOfferDisplayItem() {
        return this.updatedPlanningOfferDisplayItem;
    }

    @NotNull
    public final PlanningModifyPurchaseOfferAlternateTimesFulfillResponse copy(@NotNull String offerSetId, @NotNull String offerId, @NotNull OfferType offerType, @NotNull String experienceId, @Nullable PlanningItineraryUpdatedOfferItem updatedPlanningOfferDisplayItem) {
        Intrinsics.checkNotNullParameter(offerSetId, "offerSetId");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(experienceId, "experienceId");
        return new PlanningModifyPurchaseOfferAlternateTimesFulfillResponse(offerSetId, offerId, offerType, experienceId, updatedPlanningOfferDisplayItem);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseOfferAlternateTimesFulfillResponse)) {
            return false;
        }
        PlanningModifyPurchaseOfferAlternateTimesFulfillResponse planningModifyPurchaseOfferAlternateTimesFulfillResponse = (PlanningModifyPurchaseOfferAlternateTimesFulfillResponse) other;
        return Intrinsics.areEqual(this.offerSetId, planningModifyPurchaseOfferAlternateTimesFulfillResponse.offerSetId) && Intrinsics.areEqual(this.offerId, planningModifyPurchaseOfferAlternateTimesFulfillResponse.offerId) && this.offerType == planningModifyPurchaseOfferAlternateTimesFulfillResponse.offerType && Intrinsics.areEqual(this.experienceId, planningModifyPurchaseOfferAlternateTimesFulfillResponse.experienceId) && Intrinsics.areEqual(this.updatedPlanningOfferDisplayItem, planningModifyPurchaseOfferAlternateTimesFulfillResponse.updatedPlanningOfferDisplayItem);
    }

    @NotNull
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @NotNull
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
    public final PlanningItineraryUpdatedOfferItem getUpdatedPlanningOfferDisplayItem() {
        return this.updatedPlanningOfferDisplayItem;
    }

    public int hashCode() {
        int iHashCode = ((((((this.offerSetId.hashCode() * 31) + this.offerId.hashCode()) * 31) + this.offerType.hashCode()) * 31) + this.experienceId.hashCode()) * 31;
        PlanningItineraryUpdatedOfferItem planningItineraryUpdatedOfferItem = this.updatedPlanningOfferDisplayItem;
        return iHashCode + (planningItineraryUpdatedOfferItem == null ? 0 : planningItineraryUpdatedOfferItem.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOfferAlternateTimesFulfillResponse(offerSetId=" + this.offerSetId + ", offerId=" + this.offerId + ", offerType=" + this.offerType + ", experienceId=" + this.experienceId + ", updatedPlanningOfferDisplayItem=" + this.updatedPlanningOfferDisplayItem + ")";
    }
}
