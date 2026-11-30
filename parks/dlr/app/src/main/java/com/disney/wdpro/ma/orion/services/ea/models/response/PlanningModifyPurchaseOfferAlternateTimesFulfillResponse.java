package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse;", "", "offerSetId", "", "offerId", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse$OfferType;", "experienceId", "updatedPlanningOfferDisplayItem", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse$OfferType;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem;)V", "getOfferSetId", "()Ljava/lang/String;", "getOfferId", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse$OfferType;", "getExperienceId", "getUpdatedPlanningOfferDisplayItem", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryUpdatedOfferItem;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOfferAlternateTimesFulfillResponse {

    @Nullable
    private final String experienceId;

    @Nullable
    private final String offerId;

    @Nullable
    private final String offerSetId;

    @Nullable
    private final OfferType offerType;

    @Nullable
    private final PlanningItineraryUpdatedOfferItem updatedPlanningOfferDisplayItem;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesFulfillResponse$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningModifyPurchaseOfferAlternateTimesFulfillResponse(@Nullable String str, @Nullable String str2, @Nullable OfferType offerType, @Nullable String str3, @Nullable PlanningItineraryUpdatedOfferItem planningItineraryUpdatedOfferItem) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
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
    public final PlanningModifyPurchaseOfferAlternateTimesFulfillResponse copy(@Nullable String offerSetId, @Nullable String offerId, @Nullable OfferType offerType, @Nullable String experienceId, @Nullable PlanningItineraryUpdatedOfferItem updatedPlanningOfferDisplayItem) {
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

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @Nullable
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
    public final PlanningItineraryUpdatedOfferItem getUpdatedPlanningOfferDisplayItem() {
        return this.updatedPlanningOfferDisplayItem;
    }

    public int hashCode() {
        String str = this.offerSetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.offerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        OfferType offerType = this.offerType;
        int iHashCode3 = (iHashCode2 + (offerType == null ? 0 : offerType.hashCode())) * 31;
        String str3 = this.experienceId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PlanningItineraryUpdatedOfferItem planningItineraryUpdatedOfferItem = this.updatedPlanningOfferDisplayItem;
        return iHashCode4 + (planningItineraryUpdatedOfferItem != null ? planningItineraryUpdatedOfferItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOfferAlternateTimesFulfillResponse(offerSetId=" + this.offerSetId + ", offerId=" + this.offerId + ", offerType=" + this.offerType + ", experienceId=" + this.experienceId + ", updatedPlanningOfferDisplayItem=" + this.updatedPlanningOfferDisplayItem + ")";
    }
}
