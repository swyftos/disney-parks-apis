package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationOfferResponse;", "", "offer", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "ineligibleGuests", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer;Ljava/util/List;Ljava/util/List;)V", "getOffer", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Offer;", "getEligibleGuests", "()Ljava/util/List;", "getIneligibleGuests", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModificationOfferResponse {

    @Nullable
    private final List<Guest> eligibleGuests;

    @Nullable
    private final List<Guest> ineligibleGuests;

    @Nullable
    private final Offer offer;

    public ModificationOfferResponse(@Nullable Offer offer, @Nullable List<Guest> list, @Nullable List<Guest> list2) {
        this.offer = offer;
        this.eligibleGuests = list;
        this.ineligibleGuests = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModificationOfferResponse copy$default(ModificationOfferResponse modificationOfferResponse, Offer offer, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            offer = modificationOfferResponse.offer;
        }
        if ((i & 2) != 0) {
            list = modificationOfferResponse.eligibleGuests;
        }
        if ((i & 4) != 0) {
            list2 = modificationOfferResponse.ineligibleGuests;
        }
        return modificationOfferResponse.copy(offer, list, list2);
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

    @NotNull
    public final ModificationOfferResponse copy(@Nullable Offer offer, @Nullable List<Guest> eligibleGuests, @Nullable List<Guest> ineligibleGuests) {
        return new ModificationOfferResponse(offer, eligibleGuests, ineligibleGuests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModificationOfferResponse)) {
            return false;
        }
        ModificationOfferResponse modificationOfferResponse = (ModificationOfferResponse) other;
        return Intrinsics.areEqual(this.offer, modificationOfferResponse.offer) && Intrinsics.areEqual(this.eligibleGuests, modificationOfferResponse.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, modificationOfferResponse.ineligibleGuests);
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

    public int hashCode() {
        Offer offer = this.offer;
        int iHashCode = (offer == null ? 0 : offer.hashCode()) * 31;
        List<Guest> list = this.eligibleGuests;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Guest> list2 = this.ineligibleGuests;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModificationOfferResponse(offer=" + this.offer + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ")";
    }
}
