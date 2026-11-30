package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0016\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001cJ`\u0010$\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\rHÖ\u0001J\t\u0010)\u001a\u00020\bHÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\t\u0010\u0014R\u001b\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3GetLinkedGuestsResponse;", "", "guests", "", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "hasOnboarded", "", "mostRecentOnboardedPark", "", "isPrimaryGuestDeselectable", "ineligibleGuests", "Lcom/disney/wdpro/recommender/services/model/IneligibleGuest;", "maxSelectionCount", "", "<init>", "([Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/disney/wdpro/recommender/services/model/IneligibleGuest;Ljava/lang/Integer;)V", "getGuests", "()[Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "[Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "getHasOnboarded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMostRecentOnboardedPark", "()Ljava/lang/String;", "getIneligibleGuests", "()[Lcom/disney/wdpro/recommender/services/model/IneligibleGuest;", "[Lcom/disney/wdpro/recommender/services/model/IneligibleGuest;", "getMaxSelectionCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "([Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/disney/wdpro/recommender/services/model/IneligibleGuest;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/services/model/V3GetLinkedGuestsResponse;", "equals", "other", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3GetLinkedGuestsResponse {

    @NotNull
    private final V3LinkedGuest[] guests;

    @Nullable
    private final Boolean hasOnboarded;

    @Nullable
    private final IneligibleGuest[] ineligibleGuests;

    @Nullable
    private final Boolean isPrimaryGuestDeselectable;

    @Nullable
    private final Integer maxSelectionCount;

    @Nullable
    private final String mostRecentOnboardedPark;

    public V3GetLinkedGuestsResponse(@NotNull V3LinkedGuest[] v3LinkedGuestArr, @Nullable Boolean bool, @Nullable String str, @Nullable Boolean bool2, @Nullable IneligibleGuest[] ineligibleGuestArr, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(v3LinkedGuestArr, "guests");
        this.guests = v3LinkedGuestArr;
        this.hasOnboarded = bool;
        this.mostRecentOnboardedPark = str;
        this.isPrimaryGuestDeselectable = bool2;
        this.ineligibleGuests = ineligibleGuestArr;
        this.maxSelectionCount = num;
    }

    public static /* synthetic */ V3GetLinkedGuestsResponse copy$default(V3GetLinkedGuestsResponse v3GetLinkedGuestsResponse, V3LinkedGuest[] v3LinkedGuestArr, Boolean bool, String str, Boolean bool2, IneligibleGuest[] ineligibleGuestArr, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            v3LinkedGuestArr = v3GetLinkedGuestsResponse.guests;
        }
        if ((i & 2) != 0) {
            bool = v3GetLinkedGuestsResponse.hasOnboarded;
        }
        if ((i & 4) != 0) {
            str = v3GetLinkedGuestsResponse.mostRecentOnboardedPark;
        }
        if ((i & 8) != 0) {
            bool2 = v3GetLinkedGuestsResponse.isPrimaryGuestDeselectable;
        }
        if ((i & 16) != 0) {
            ineligibleGuestArr = v3GetLinkedGuestsResponse.ineligibleGuests;
        }
        if ((i & 32) != 0) {
            num = v3GetLinkedGuestsResponse.maxSelectionCount;
        }
        IneligibleGuest[] ineligibleGuestArr2 = ineligibleGuestArr;
        Integer num2 = num;
        return v3GetLinkedGuestsResponse.copy(v3LinkedGuestArr, bool, str, bool2, ineligibleGuestArr2, num2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final V3LinkedGuest[] getGuests() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMostRecentOnboardedPark() {
        return this.mostRecentOnboardedPark;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsPrimaryGuestDeselectable() {
        return this.isPrimaryGuestDeselectable;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final IneligibleGuest[] getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    @NotNull
    public final V3GetLinkedGuestsResponse copy(@NotNull V3LinkedGuest[] guests, @Nullable Boolean hasOnboarded, @Nullable String mostRecentOnboardedPark, @Nullable Boolean isPrimaryGuestDeselectable, @Nullable IneligibleGuest[] ineligibleGuests, @Nullable Integer maxSelectionCount) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new V3GetLinkedGuestsResponse(guests, hasOnboarded, mostRecentOnboardedPark, isPrimaryGuestDeselectable, ineligibleGuests, maxSelectionCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3GetLinkedGuestsResponse)) {
            return false;
        }
        V3GetLinkedGuestsResponse v3GetLinkedGuestsResponse = (V3GetLinkedGuestsResponse) other;
        return Intrinsics.areEqual(this.guests, v3GetLinkedGuestsResponse.guests) && Intrinsics.areEqual(this.hasOnboarded, v3GetLinkedGuestsResponse.hasOnboarded) && Intrinsics.areEqual(this.mostRecentOnboardedPark, v3GetLinkedGuestsResponse.mostRecentOnboardedPark) && Intrinsics.areEqual(this.isPrimaryGuestDeselectable, v3GetLinkedGuestsResponse.isPrimaryGuestDeselectable) && Intrinsics.areEqual(this.ineligibleGuests, v3GetLinkedGuestsResponse.ineligibleGuests) && Intrinsics.areEqual(this.maxSelectionCount, v3GetLinkedGuestsResponse.maxSelectionCount);
    }

    @NotNull
    public final V3LinkedGuest[] getGuests() {
        return this.guests;
    }

    @Nullable
    public final Boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @Nullable
    public final IneligibleGuest[] getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @Nullable
    public final Integer getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    @Nullable
    public final String getMostRecentOnboardedPark() {
        return this.mostRecentOnboardedPark;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.guests) * 31;
        Boolean bool = this.hasOnboarded;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.mostRecentOnboardedPark;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.isPrimaryGuestDeselectable;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        IneligibleGuest[] ineligibleGuestArr = this.ineligibleGuests;
        int iHashCode5 = (iHashCode4 + (ineligibleGuestArr == null ? 0 : Arrays.hashCode(ineligibleGuestArr))) * 31;
        Integer num = this.maxSelectionCount;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    @Nullable
    public final Boolean isPrimaryGuestDeselectable() {
        return this.isPrimaryGuestDeselectable;
    }

    @NotNull
    public String toString() {
        return "V3GetLinkedGuestsResponse(guests=" + Arrays.toString(this.guests) + ", hasOnboarded=" + this.hasOnboarded + ", mostRecentOnboardedPark=" + this.mostRecentOnboardedPark + ", isPrimaryGuestDeselectable=" + this.isPrimaryGuestDeselectable + ", ineligibleGuests=" + Arrays.toString(this.ineligibleGuests) + ", maxSelectionCount=" + this.maxSelectionCount + ")";
    }

    public /* synthetic */ V3GetLinkedGuestsResponse(V3LinkedGuest[] v3LinkedGuestArr, Boolean bool, String str, Boolean bool2, IneligibleGuest[] ineligibleGuestArr, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(v3LinkedGuestArr, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : ineligibleGuestArr, (i & 32) != 0 ? null : num);
    }
}
