package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J{\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesRequest;", "", "date", "Ljava/time/LocalDate;", "parkId", "", "offerSetIds", "", "offerId", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesRequest$OfferType;", "experienceId", "experienceIdsToIgnore", "guestIds", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesRequest$OfferType;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getParkId", "()Ljava/lang/String;", "getOfferSetIds", "()Ljava/util/List;", "getOfferId", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesRequest$OfferType;", "getExperienceId", "getExperienceIdsToIgnore", "getGuestIds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOfferAlternateTimesRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String experienceId;

    @Nullable
    private final List<String> experienceIdsToIgnore;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String offerId;

    @Nullable
    private final List<String> offerSetIds;

    @Nullable
    private final OfferType offerType;

    @Nullable
    private final String parkId;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesRequest$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningModifyPurchaseOfferAlternateTimesRequest(@Nullable LocalDate localDate, @Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable OfferType offerType, @Nullable String str3, @Nullable List<String> list2, @Nullable List<String> list3) {
        this.date = localDate;
        this.parkId = str;
        this.offerSetIds = list;
        this.offerId = str2;
        this.offerType = offerType;
        this.experienceId = str3;
        this.experienceIdsToIgnore = list2;
        this.guestIds = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyPurchaseOfferAlternateTimesRequest copy$default(PlanningModifyPurchaseOfferAlternateTimesRequest planningModifyPurchaseOfferAlternateTimesRequest, LocalDate localDate, String str, List list, String str2, OfferType offerType, String str3, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyPurchaseOfferAlternateTimesRequest.date;
        }
        if ((i & 2) != 0) {
            str = planningModifyPurchaseOfferAlternateTimesRequest.parkId;
        }
        if ((i & 4) != 0) {
            list = planningModifyPurchaseOfferAlternateTimesRequest.offerSetIds;
        }
        if ((i & 8) != 0) {
            str2 = planningModifyPurchaseOfferAlternateTimesRequest.offerId;
        }
        if ((i & 16) != 0) {
            offerType = planningModifyPurchaseOfferAlternateTimesRequest.offerType;
        }
        if ((i & 32) != 0) {
            str3 = planningModifyPurchaseOfferAlternateTimesRequest.experienceId;
        }
        if ((i & 64) != 0) {
            list2 = planningModifyPurchaseOfferAlternateTimesRequest.experienceIdsToIgnore;
        }
        if ((i & 128) != 0) {
            list3 = planningModifyPurchaseOfferAlternateTimesRequest.guestIds;
        }
        List list4 = list2;
        List list5 = list3;
        OfferType offerType2 = offerType;
        String str4 = str3;
        return planningModifyPurchaseOfferAlternateTimesRequest.copy(localDate, str, list, str2, offerType2, str4, list4, list5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final List<String> component3() {
        return this.offerSetIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final List<String> component7() {
        return this.experienceIdsToIgnore;
    }

    @Nullable
    public final List<String> component8() {
        return this.guestIds;
    }

    @NotNull
    public final PlanningModifyPurchaseOfferAlternateTimesRequest copy(@Nullable LocalDate date, @Nullable String parkId, @Nullable List<String> offerSetIds, @Nullable String offerId, @Nullable OfferType offerType, @Nullable String experienceId, @Nullable List<String> experienceIdsToIgnore, @Nullable List<String> guestIds) {
        return new PlanningModifyPurchaseOfferAlternateTimesRequest(date, parkId, offerSetIds, offerId, offerType, experienceId, experienceIdsToIgnore, guestIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseOfferAlternateTimesRequest)) {
            return false;
        }
        PlanningModifyPurchaseOfferAlternateTimesRequest planningModifyPurchaseOfferAlternateTimesRequest = (PlanningModifyPurchaseOfferAlternateTimesRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyPurchaseOfferAlternateTimesRequest.date) && Intrinsics.areEqual(this.parkId, planningModifyPurchaseOfferAlternateTimesRequest.parkId) && Intrinsics.areEqual(this.offerSetIds, planningModifyPurchaseOfferAlternateTimesRequest.offerSetIds) && Intrinsics.areEqual(this.offerId, planningModifyPurchaseOfferAlternateTimesRequest.offerId) && this.offerType == planningModifyPurchaseOfferAlternateTimesRequest.offerType && Intrinsics.areEqual(this.experienceId, planningModifyPurchaseOfferAlternateTimesRequest.experienceId) && Intrinsics.areEqual(this.experienceIdsToIgnore, planningModifyPurchaseOfferAlternateTimesRequest.experienceIdsToIgnore) && Intrinsics.areEqual(this.guestIds, planningModifyPurchaseOfferAlternateTimesRequest.guestIds);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final List<String> getExperienceIdsToIgnore() {
        return this.experienceIdsToIgnore;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final List<String> getOfferSetIds() {
        return this.offerSetIds;
    }

    @Nullable
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        String str = this.parkId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.offerSetIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.offerId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        OfferType offerType = this.offerType;
        int iHashCode5 = (iHashCode4 + (offerType == null ? 0 : offerType.hashCode())) * 31;
        String str3 = this.experienceId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list2 = this.experienceIdsToIgnore;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.guestIds;
        return iHashCode7 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOfferAlternateTimesRequest(date=" + this.date + ", parkId=" + this.parkId + ", offerSetIds=" + this.offerSetIds + ", offerId=" + this.offerId + ", offerType=" + this.offerType + ", experienceId=" + this.experienceId + ", experienceIdsToIgnore=" + this.experienceIdsToIgnore + ", guestIds=" + this.guestIds + ")";
    }
}
