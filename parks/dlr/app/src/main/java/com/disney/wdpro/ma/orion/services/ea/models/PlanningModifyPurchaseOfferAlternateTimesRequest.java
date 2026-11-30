package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003Jk\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesRequest;", "", "date", "Ljava/time/LocalDate;", "parkId", "", "offerSetIds", "", "offerId", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesRequest$OfferType;", "experienceId", "experienceIdsToIgnore", "guestIds", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesRequest$OfferType;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getParkId", "()Ljava/lang/String;", "getOfferSetIds", "()Ljava/util/List;", "getOfferId", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesRequest$OfferType;", "getExperienceId", "getExperienceIdsToIgnore", "getGuestIds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOfferAlternateTimesRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final String experienceId;

    @NotNull
    private final List<String> experienceIdsToIgnore;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String offerId;

    @NotNull
    private final List<String> offerSetIds;

    @NotNull
    private final OfferType offerType;

    @NotNull
    private final String parkId;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesRequest$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningModifyPurchaseOfferAlternateTimesRequest(@NotNull LocalDate localDate, @NotNull String str, @NotNull List<String> list, @NotNull String str2, @NotNull OfferType offerType, @NotNull String str3, @NotNull List<String> list2, @NotNull List<String> list3) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(str, "parkId");
        Intrinsics.checkNotNullParameter(list, "offerSetIds");
        Intrinsics.checkNotNullParameter(str2, "offerId");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(str3, "experienceId");
        Intrinsics.checkNotNullParameter(list2, "experienceIdsToIgnore");
        Intrinsics.checkNotNullParameter(list3, "guestIds");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final List<String> component3() {
        return this.offerSetIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    public final List<String> component7() {
        return this.experienceIdsToIgnore;
    }

    @NotNull
    public final List<String> component8() {
        return this.guestIds;
    }

    @NotNull
    public final PlanningModifyPurchaseOfferAlternateTimesRequest copy(@NotNull LocalDate date, @NotNull String parkId, @NotNull List<String> offerSetIds, @NotNull String offerId, @NotNull OfferType offerType, @NotNull String experienceId, @NotNull List<String> experienceIdsToIgnore, @NotNull List<String> guestIds) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(offerSetIds, "offerSetIds");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(experienceId, "experienceId");
        Intrinsics.checkNotNullParameter(experienceIdsToIgnore, "experienceIdsToIgnore");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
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

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    public final List<String> getExperienceIdsToIgnore() {
        return this.experienceIdsToIgnore;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final List<String> getOfferSetIds() {
        return this.offerSetIds;
    }

    @NotNull
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        return (((((((((((((this.date.hashCode() * 31) + this.parkId.hashCode()) * 31) + this.offerSetIds.hashCode()) * 31) + this.offerId.hashCode()) * 31) + this.offerType.hashCode()) * 31) + this.experienceId.hashCode()) * 31) + this.experienceIdsToIgnore.hashCode()) * 31) + this.guestIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOfferAlternateTimesRequest(date=" + this.date + ", parkId=" + this.parkId + ", offerSetIds=" + this.offerSetIds + ", offerId=" + this.offerId + ", offerType=" + this.offerType + ", experienceId=" + this.experienceId + ", experienceIdsToIgnore=" + this.experienceIdsToIgnore + ", guestIds=" + this.guestIds + ")";
    }
}
