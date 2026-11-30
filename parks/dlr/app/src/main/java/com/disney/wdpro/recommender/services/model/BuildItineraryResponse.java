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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\rH\u0016J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0016\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010'\u001a\u00020\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u0016\u0010*\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010+\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jh\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u001b\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lcom/disney/wdpro/recommender/services/model/BuildItineraryResponse;", "", "itinerary", "Lcom/disney/wdpro/recommender/services/model/Itinerary;", "guests", "", "Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "isParkHopEligible", "", "guestType", "Lcom/disney/wdpro/recommender/services/model/GuestType;", "hasGeniePlus", "geniePlusFeatures", "", "resortGuestType", "Lcom/disney/wdpro/recommender/services/model/ResortGuestType;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/Itinerary;[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;ZLcom/disney/wdpro/recommender/services/model/GuestType;Z[Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ResortGuestType;)V", "getItinerary", "()Lcom/disney/wdpro/recommender/services/model/Itinerary;", "getGuests", "()[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "()Z", "getGuestType", "()Lcom/disney/wdpro/recommender/services/model/GuestType;", "getHasGeniePlus", "getGeniePlusFeatures", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getResortGuestType", "()Lcom/disney/wdpro/recommender/services/model/ResortGuestType;", "equals", "other", "hashCode", "", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/disney/wdpro/recommender/services/model/Itinerary;[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;ZLcom/disney/wdpro/recommender/services/model/GuestType;Z[Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ResortGuestType;)Lcom/disney/wdpro/recommender/services/model/BuildItineraryResponse;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class BuildItineraryResponse {

    @Nullable
    private final String[] geniePlusFeatures;

    @Nullable
    private final GuestType guestType;

    @Nullable
    private final LinkedGuest[] guests;
    private final boolean hasGeniePlus;
    private final boolean isParkHopEligible;

    @NotNull
    private final Itinerary itinerary;

    @Nullable
    private final ResortGuestType resortGuestType;

    public BuildItineraryResponse() {
        this(null, null, false, null, false, null, null, 127, null);
    }

    public static /* synthetic */ BuildItineraryResponse copy$default(BuildItineraryResponse buildItineraryResponse, Itinerary itinerary, LinkedGuest[] linkedGuestArr, boolean z, GuestType guestType, boolean z2, String[] strArr, ResortGuestType resortGuestType, int i, Object obj) {
        if ((i & 1) != 0) {
            itinerary = buildItineraryResponse.itinerary;
        }
        if ((i & 2) != 0) {
            linkedGuestArr = buildItineraryResponse.guests;
        }
        if ((i & 4) != 0) {
            z = buildItineraryResponse.isParkHopEligible;
        }
        if ((i & 8) != 0) {
            guestType = buildItineraryResponse.guestType;
        }
        if ((i & 16) != 0) {
            z2 = buildItineraryResponse.hasGeniePlus;
        }
        if ((i & 32) != 0) {
            strArr = buildItineraryResponse.geniePlusFeatures;
        }
        if ((i & 64) != 0) {
            resortGuestType = buildItineraryResponse.resortGuestType;
        }
        String[] strArr2 = strArr;
        ResortGuestType resortGuestType2 = resortGuestType;
        boolean z3 = z2;
        boolean z4 = z;
        return buildItineraryResponse.copy(itinerary, linkedGuestArr, z4, guestType, z3, strArr2, resortGuestType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Itinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LinkedGuest[] getGuests() {
        return this.guests;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsParkHopEligible() {
        return this.isParkHopEligible;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GuestType getGuestType() {
        return this.guestType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasGeniePlus() {
        return this.hasGeniePlus;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String[] getGeniePlusFeatures() {
        return this.geniePlusFeatures;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ResortGuestType getResortGuestType() {
        return this.resortGuestType;
    }

    @NotNull
    public final BuildItineraryResponse copy(@NotNull Itinerary itinerary, @Nullable LinkedGuest[] guests, boolean isParkHopEligible, @Nullable GuestType guestType, boolean hasGeniePlus, @Nullable String[] geniePlusFeatures, @Nullable ResortGuestType resortGuestType) {
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        return new BuildItineraryResponse(itinerary, guests, isParkHopEligible, guestType, hasGeniePlus, geniePlusFeatures, resortGuestType);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof BuildItineraryResponse))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.BuildItineraryResponse");
            BuildItineraryResponse buildItineraryResponse = (BuildItineraryResponse) other;
            if (Intrinsics.areEqual(this.itinerary, buildItineraryResponse.itinerary) && Arrays.equals(this.guests, buildItineraryResponse.guests) && this.isParkHopEligible == buildItineraryResponse.isParkHopEligible && this.guestType == buildItineraryResponse.guestType && this.hasGeniePlus == buildItineraryResponse.hasGeniePlus && Arrays.equals(this.geniePlusFeatures, buildItineraryResponse.geniePlusFeatures) && this.resortGuestType == buildItineraryResponse.resortGuestType) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String[] getGeniePlusFeatures() {
        return this.geniePlusFeatures;
    }

    @Nullable
    public final GuestType getGuestType() {
        return this.guestType;
    }

    @Nullable
    public final LinkedGuest[] getGuests() {
        return this.guests;
    }

    public final boolean getHasGeniePlus() {
        return this.hasGeniePlus;
    }

    @NotNull
    public final Itinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    public final ResortGuestType getResortGuestType() {
        return this.resortGuestType;
    }

    public int hashCode() {
        return o.b(new Object[]{this.itinerary, this.guests, Boolean.valueOf(this.isParkHopEligible), this.guestType, Boolean.valueOf(this.hasGeniePlus), this.geniePlusFeatures, this.resortGuestType});
    }

    public final boolean isParkHopEligible() {
        return this.isParkHopEligible;
    }

    @NotNull
    public String toString() {
        return "{itinerary: " + this.itinerary + ", guests: " + this.guests + ", isParkHopEligible: " + this.isParkHopEligible + ", guestType: " + this.guestType + ", hasGeniePlus: " + this.hasGeniePlus + ", geniePlusFeatures: " + this.geniePlusFeatures + ", resortGuestType: " + this.resortGuestType + "}";
    }

    public BuildItineraryResponse(@NotNull Itinerary itinerary, @Nullable LinkedGuest[] linkedGuestArr, boolean z, @Nullable GuestType guestType, boolean z2, @Nullable String[] strArr, @Nullable ResortGuestType resortGuestType) {
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        this.itinerary = itinerary;
        this.guests = linkedGuestArr;
        this.isParkHopEligible = z;
        this.guestType = guestType;
        this.hasGeniePlus = z2;
        this.geniePlusFeatures = strArr;
        this.resortGuestType = resortGuestType;
    }

    public /* synthetic */ BuildItineraryResponse(Itinerary itinerary, LinkedGuest[] linkedGuestArr, boolean z, GuestType guestType, boolean z2, String[] strArr, ResortGuestType resortGuestType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Itinerary(null, null, null, null, null, null, null, null, 255, null) : itinerary, (i & 2) != 0 ? null : linkedGuestArr, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : guestType, (i & 16) == 0 ? z2 : false, (i & 32) != 0 ? null : strArr, (i & 64) != 0 ? null : resortGuestType);
    }
}
