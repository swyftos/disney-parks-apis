package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/IndividualOfferResponseV2;", "", "offer", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "ineligibleGuests", "oneClickToggle", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/FeatureToggle;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/FeatureToggle;)V", "getOffer", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer;", "getEligibleGuests", "()Ljava/util/List;", "getIneligibleGuests", "getOneClickToggle", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/FeatureToggle;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IndividualOfferResponseV2 {

    @Nullable
    private final List<Guest> eligibleGuests;

    @Nullable
    private final List<Guest> ineligibleGuests;

    @Nullable
    private final Offer offer;

    @Nullable
    private final FeatureToggle oneClickToggle;

    public IndividualOfferResponseV2(@Nullable Offer offer, @Nullable List<Guest> list, @Nullable List<Guest> list2, @Nullable FeatureToggle featureToggle) {
        this.offer = offer;
        this.eligibleGuests = list;
        this.ineligibleGuests = list2;
        this.oneClickToggle = featureToggle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IndividualOfferResponseV2 copy$default(IndividualOfferResponseV2 individualOfferResponseV2, Offer offer, List list, List list2, FeatureToggle featureToggle, int i, Object obj) {
        if ((i & 1) != 0) {
            offer = individualOfferResponseV2.offer;
        }
        if ((i & 2) != 0) {
            list = individualOfferResponseV2.eligibleGuests;
        }
        if ((i & 4) != 0) {
            list2 = individualOfferResponseV2.ineligibleGuests;
        }
        if ((i & 8) != 0) {
            featureToggle = individualOfferResponseV2.oneClickToggle;
        }
        return individualOfferResponseV2.copy(offer, list, list2, featureToggle);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    @Nullable
    public final List<Guest> component2() {
        return this.eligibleGuests;
    }

    @Nullable
    public final List<Guest> component3() {
        return this.ineligibleGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FeatureToggle getOneClickToggle() {
        return this.oneClickToggle;
    }

    @NotNull
    public final IndividualOfferResponseV2 copy(@Nullable Offer offer, @Nullable List<Guest> eligibleGuests, @Nullable List<Guest> ineligibleGuests, @Nullable FeatureToggle oneClickToggle) {
        return new IndividualOfferResponseV2(offer, eligibleGuests, ineligibleGuests, oneClickToggle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndividualOfferResponseV2)) {
            return false;
        }
        IndividualOfferResponseV2 individualOfferResponseV2 = (IndividualOfferResponseV2) other;
        return Intrinsics.areEqual(this.offer, individualOfferResponseV2.offer) && Intrinsics.areEqual(this.eligibleGuests, individualOfferResponseV2.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, individualOfferResponseV2.ineligibleGuests) && Intrinsics.areEqual(this.oneClickToggle, individualOfferResponseV2.oneClickToggle);
    }

    @Nullable
    public final List<Guest> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @Nullable
    public final List<Guest> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @Nullable
    public final Offer getOffer() {
        return this.offer;
    }

    @Nullable
    public final FeatureToggle getOneClickToggle() {
        return this.oneClickToggle;
    }

    public int hashCode() {
        Offer offer = this.offer;
        int iHashCode = (offer == null ? 0 : offer.hashCode()) * 31;
        List<Guest> list = this.eligibleGuests;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Guest> list2 = this.ineligibleGuests;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        FeatureToggle featureToggle = this.oneClickToggle;
        return iHashCode3 + (featureToggle != null ? featureToggle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IndividualOfferResponseV2(offer=" + this.offer + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", oneClickToggle=" + this.oneClickToggle + ")";
    }
}
