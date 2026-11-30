package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017Jt\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\tHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001c\u0010\u0017¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;", "", "primaryGuestId", "", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "ineligibleGuests", "selectionLimit", "", "segments", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Segment;", "pricingInfo", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PricingInfo;", "maxCartLimit", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PricingInfo;Ljava/lang/Integer;)V", "getPrimaryGuestId", "()Ljava/lang/String;", "getGuests", "()Ljava/util/List;", "getIneligibleGuests", "getSelectionLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSegments", "getPricingInfo", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PricingInfo;", "getMaxCartLimit", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PricingInfo;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestResponse {

    @Nullable
    private final List<Guest> guests;

    @Nullable
    private final List<Guest> ineligibleGuests;

    @Nullable
    private final Integer maxCartLimit;

    @Nullable
    private final PricingInfo pricingInfo;

    @Nullable
    private final String primaryGuestId;

    @Nullable
    private final List<Segment> segments;

    @Nullable
    private final Integer selectionLimit;

    public GuestResponse(@Nullable String str, @Nullable List<Guest> list, @Nullable List<Guest> list2, @Nullable Integer num, @Nullable List<Segment> list3, @Nullable PricingInfo pricingInfo, @Nullable Integer num2) {
        this.primaryGuestId = str;
        this.guests = list;
        this.ineligibleGuests = list2;
        this.selectionLimit = num;
        this.segments = list3;
        this.pricingInfo = pricingInfo;
        this.maxCartLimit = num2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestResponse copy$default(GuestResponse guestResponse, String str, List list, List list2, Integer num, List list3, PricingInfo pricingInfo, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestResponse.primaryGuestId;
        }
        if ((i & 2) != 0) {
            list = guestResponse.guests;
        }
        if ((i & 4) != 0) {
            list2 = guestResponse.ineligibleGuests;
        }
        if ((i & 8) != 0) {
            num = guestResponse.selectionLimit;
        }
        if ((i & 16) != 0) {
            list3 = guestResponse.segments;
        }
        if ((i & 32) != 0) {
            pricingInfo = guestResponse.pricingInfo;
        }
        if ((i & 64) != 0) {
            num2 = guestResponse.maxCartLimit;
        }
        PricingInfo pricingInfo2 = pricingInfo;
        Integer num3 = num2;
        List list4 = list3;
        List list5 = list2;
        return guestResponse.copy(str, list, list5, num, list4, pricingInfo2, num3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final List<Guest> component2() {
        return this.guests;
    }

    @Nullable
    public final List<Guest> component3() {
        return this.ineligibleGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSelectionLimit() {
        return this.selectionLimit;
    }

    @Nullable
    public final List<Segment> component5() {
        return this.segments;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PricingInfo getPricingInfo() {
        return this.pricingInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxCartLimit() {
        return this.maxCartLimit;
    }

    @NotNull
    public final GuestResponse copy(@Nullable String primaryGuestId, @Nullable List<Guest> guests, @Nullable List<Guest> ineligibleGuests, @Nullable Integer selectionLimit, @Nullable List<Segment> segments, @Nullable PricingInfo pricingInfo, @Nullable Integer maxCartLimit) {
        return new GuestResponse(primaryGuestId, guests, ineligibleGuests, selectionLimit, segments, pricingInfo, maxCartLimit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestResponse)) {
            return false;
        }
        GuestResponse guestResponse = (GuestResponse) other;
        return Intrinsics.areEqual(this.primaryGuestId, guestResponse.primaryGuestId) && Intrinsics.areEqual(this.guests, guestResponse.guests) && Intrinsics.areEqual(this.ineligibleGuests, guestResponse.ineligibleGuests) && Intrinsics.areEqual(this.selectionLimit, guestResponse.selectionLimit) && Intrinsics.areEqual(this.segments, guestResponse.segments) && Intrinsics.areEqual(this.pricingInfo, guestResponse.pricingInfo) && Intrinsics.areEqual(this.maxCartLimit, guestResponse.maxCartLimit);
    }

    @Nullable
    public final List<Guest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final List<Guest> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @Nullable
    public final Integer getMaxCartLimit() {
        return this.maxCartLimit;
    }

    @Nullable
    public final PricingInfo getPricingInfo() {
        return this.pricingInfo;
    }

    @Nullable
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final List<Segment> getSegments() {
        return this.segments;
    }

    @Nullable
    public final Integer getSelectionLimit() {
        return this.selectionLimit;
    }

    public int hashCode() {
        String str = this.primaryGuestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Guest> list = this.guests;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Guest> list2 = this.ineligibleGuests;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.selectionLimit;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        List<Segment> list3 = this.segments;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        PricingInfo pricingInfo = this.pricingInfo;
        int iHashCode6 = (iHashCode5 + (pricingInfo == null ? 0 : pricingInfo.hashCode())) * 31;
        Integer num2 = this.maxCartLimit;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestResponse(primaryGuestId=" + this.primaryGuestId + ", guests=" + this.guests + ", ineligibleGuests=" + this.ineligibleGuests + ", selectionLimit=" + this.selectionLimit + ", segments=" + this.segments + ", pricingInfo=" + this.pricingInfo + ", maxCartLimit=" + this.maxCartLimit + ")";
    }
}
