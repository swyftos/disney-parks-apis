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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001*BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003Ji\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferAlternateTimesFulfillRequest;", "", "date", "Ljava/time/LocalDate;", "targetSlot", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/TargetSlot;", "offerSetIds", "", "", "offerId", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferAlternateTimesFulfillRequest$OfferType;", "parkId", "guestIds", "<init>", "(Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/ea/models/response/TargetSlot;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferAlternateTimesFulfillRequest$OfferType;Ljava/lang/String;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getTargetSlot", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/TargetSlot;", "getOfferSetIds", "()Ljava/util/List;", "getOfferId", "()Ljava/lang/String;", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferAlternateTimesFulfillRequest$OfferType;", "getParkId", "getGuestIds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOfferAlternateTimesFulfillRequest {

    @Nullable
    private final LocalDate date;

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

    @Nullable
    private final TargetSlot targetSlot;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferAlternateTimesFulfillRequest$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningOfferAlternateTimesFulfillRequest(@Nullable LocalDate localDate, @Nullable TargetSlot targetSlot, @Nullable List<String> list, @Nullable String str, @Nullable OfferType offerType, @Nullable String str2, @Nullable List<String> list2) {
        this.date = localDate;
        this.targetSlot = targetSlot;
        this.offerSetIds = list;
        this.offerId = str;
        this.offerType = offerType;
        this.parkId = str2;
        this.guestIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOfferAlternateTimesFulfillRequest copy$default(PlanningOfferAlternateTimesFulfillRequest planningOfferAlternateTimesFulfillRequest, LocalDate localDate, TargetSlot targetSlot, List list, String str, OfferType offerType, String str2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningOfferAlternateTimesFulfillRequest.date;
        }
        if ((i & 2) != 0) {
            targetSlot = planningOfferAlternateTimesFulfillRequest.targetSlot;
        }
        if ((i & 4) != 0) {
            list = planningOfferAlternateTimesFulfillRequest.offerSetIds;
        }
        if ((i & 8) != 0) {
            str = planningOfferAlternateTimesFulfillRequest.offerId;
        }
        if ((i & 16) != 0) {
            offerType = planningOfferAlternateTimesFulfillRequest.offerType;
        }
        if ((i & 32) != 0) {
            str2 = planningOfferAlternateTimesFulfillRequest.parkId;
        }
        if ((i & 64) != 0) {
            list2 = planningOfferAlternateTimesFulfillRequest.guestIds;
        }
        String str3 = str2;
        List list3 = list2;
        OfferType offerType2 = offerType;
        List list4 = list;
        return planningOfferAlternateTimesFulfillRequest.copy(localDate, targetSlot, list4, str, offerType2, str3, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TargetSlot getTargetSlot() {
        return this.targetSlot;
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
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final List<String> component7() {
        return this.guestIds;
    }

    @NotNull
    public final PlanningOfferAlternateTimesFulfillRequest copy(@Nullable LocalDate date, @Nullable TargetSlot targetSlot, @Nullable List<String> offerSetIds, @Nullable String offerId, @Nullable OfferType offerType, @Nullable String parkId, @Nullable List<String> guestIds) {
        return new PlanningOfferAlternateTimesFulfillRequest(date, targetSlot, offerSetIds, offerId, offerType, parkId, guestIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOfferAlternateTimesFulfillRequest)) {
            return false;
        }
        PlanningOfferAlternateTimesFulfillRequest planningOfferAlternateTimesFulfillRequest = (PlanningOfferAlternateTimesFulfillRequest) other;
        return Intrinsics.areEqual(this.date, planningOfferAlternateTimesFulfillRequest.date) && Intrinsics.areEqual(this.targetSlot, planningOfferAlternateTimesFulfillRequest.targetSlot) && Intrinsics.areEqual(this.offerSetIds, planningOfferAlternateTimesFulfillRequest.offerSetIds) && Intrinsics.areEqual(this.offerId, planningOfferAlternateTimesFulfillRequest.offerId) && this.offerType == planningOfferAlternateTimesFulfillRequest.offerType && Intrinsics.areEqual(this.parkId, planningOfferAlternateTimesFulfillRequest.parkId) && Intrinsics.areEqual(this.guestIds, planningOfferAlternateTimesFulfillRequest.guestIds);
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

    @Nullable
    public final TargetSlot getTargetSlot() {
        return this.targetSlot;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        TargetSlot targetSlot = this.targetSlot;
        int iHashCode2 = (iHashCode + (targetSlot == null ? 0 : targetSlot.hashCode())) * 31;
        List<String> list = this.offerSetIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.offerId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        OfferType offerType = this.offerType;
        int iHashCode5 = (iHashCode4 + (offerType == null ? 0 : offerType.hashCode())) * 31;
        String str2 = this.parkId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.guestIds;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOfferAlternateTimesFulfillRequest(date=" + this.date + ", targetSlot=" + this.targetSlot + ", offerSetIds=" + this.offerSetIds + ", offerId=" + this.offerId + ", offerType=" + this.offerType + ", parkId=" + this.parkId + ", guestIds=" + this.guestIds + ")";
    }
}
