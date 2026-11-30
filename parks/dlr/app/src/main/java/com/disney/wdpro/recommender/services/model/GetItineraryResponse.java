package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J@\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\t\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetItineraryResponse;", "", "hasOnboarded", "", "itinerary", "Lcom/disney/wdpro/recommender/services/model/Itinerary;", "guests", "", "Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "isParkHopEligible", "<init>", "(ZLcom/disney/wdpro/recommender/services/model/Itinerary;[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;Ljava/lang/Boolean;)V", "getHasOnboarded", "()Z", "getItinerary", "()Lcom/disney/wdpro/recommender/services/model/Itinerary;", "getGuests", "()[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "equals", "other", "hashCode", "", "toString", "", "component1", "component2", "component3", "component4", "copy", "(ZLcom/disney/wdpro/recommender/services/model/Itinerary;[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/GetItineraryResponse;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetItineraryResponse {

    @Nullable
    private final LinkedGuest[] guests;
    private final boolean hasOnboarded;

    @Nullable
    private final Boolean isParkHopEligible;

    @NotNull
    private final Itinerary itinerary;

    public GetItineraryResponse() {
        this(false, null, null, null, 15, null);
    }

    public static /* synthetic */ GetItineraryResponse copy$default(GetItineraryResponse getItineraryResponse, boolean z, Itinerary itinerary, LinkedGuest[] linkedGuestArr, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = getItineraryResponse.hasOnboarded;
        }
        if ((i & 2) != 0) {
            itinerary = getItineraryResponse.itinerary;
        }
        if ((i & 4) != 0) {
            linkedGuestArr = getItineraryResponse.guests;
        }
        if ((i & 8) != 0) {
            bool = getItineraryResponse.isParkHopEligible;
        }
        return getItineraryResponse.copy(z, itinerary, linkedGuestArr, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Itinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LinkedGuest[] getGuests() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsParkHopEligible() {
        return this.isParkHopEligible;
    }

    @NotNull
    public final GetItineraryResponse copy(boolean hasOnboarded, @NotNull Itinerary itinerary, @Nullable LinkedGuest[] guests, @Nullable Boolean isParkHopEligible) {
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        return new GetItineraryResponse(hasOnboarded, itinerary, guests, isParkHopEligible);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GetItineraryResponse))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GetItineraryResponse");
            GetItineraryResponse getItineraryResponse = (GetItineraryResponse) other;
            if (this.hasOnboarded == getItineraryResponse.hasOnboarded && Intrinsics.areEqual(this.itinerary, getItineraryResponse.itinerary) && Arrays.equals(this.guests, getItineraryResponse.guests) && Intrinsics.areEqual(this.isParkHopEligible, getItineraryResponse.isParkHopEligible)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final LinkedGuest[] getGuests() {
        return this.guests;
    }

    public final boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @NotNull
    public final Itinerary getItinerary() {
        return this.itinerary;
    }

    public int hashCode() {
        return o.b(new Object[]{Boolean.valueOf(this.hasOnboarded), this.itinerary, this.guests, this.isParkHopEligible});
    }

    @Nullable
    public final Boolean isParkHopEligible() {
        return this.isParkHopEligible;
    }

    @NotNull
    public String toString() {
        return "{hasOnboarded: " + this.hasOnboarded + ", itinerary: " + this.itinerary + ", guests: " + this.guests + ", isParkHopEligible: " + this.isParkHopEligible + "}";
    }

    public GetItineraryResponse(boolean z, @NotNull Itinerary itinerary, @Nullable LinkedGuest[] linkedGuestArr, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        this.hasOnboarded = z;
        this.itinerary = itinerary;
        this.guests = linkedGuestArr;
        this.isParkHopEligible = bool;
    }

    public /* synthetic */ GetItineraryResponse(boolean z, Itinerary itinerary, LinkedGuest[] linkedGuestArr, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? new Itinerary(null, null, null, null, null, null, null, null, 255, null) : itinerary, (i & 4) != 0 ? null : linkedGuestArr, (i & 8) == 0 ? bool : null);
    }
}
