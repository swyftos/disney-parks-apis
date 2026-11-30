package com.disney.wdpro.ma.orion.services.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/SingleOfferResponse;", "", "offersetId", "", "offer", "Lcom/disney/wdpro/ma/orion/services/models/response/Offer;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/models/response/Offer;)V", "getOffersetId", "()Ljava/lang/String;", "getOffer", "()Lcom/disney/wdpro/ma/orion/services/models/response/Offer;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SingleOfferResponse {

    @Nullable
    private final Offer offer;

    @Nullable
    private final String offersetId;

    public SingleOfferResponse(@Nullable String str, @Nullable Offer offer) {
        this.offersetId = str;
        this.offer = offer;
    }

    public static /* synthetic */ SingleOfferResponse copy$default(SingleOfferResponse singleOfferResponse, String str, Offer offer, int i, Object obj) {
        if ((i & 1) != 0) {
            str = singleOfferResponse.offersetId;
        }
        if ((i & 2) != 0) {
            offer = singleOfferResponse.offer;
        }
        return singleOfferResponse.copy(str, offer);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOffersetId() {
        return this.offersetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    @NotNull
    public final SingleOfferResponse copy(@Nullable String offersetId, @Nullable Offer offer) {
        return new SingleOfferResponse(offersetId, offer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleOfferResponse)) {
            return false;
        }
        SingleOfferResponse singleOfferResponse = (SingleOfferResponse) other;
        return Intrinsics.areEqual(this.offersetId, singleOfferResponse.offersetId) && Intrinsics.areEqual(this.offer, singleOfferResponse.offer);
    }

    @Nullable
    public final Offer getOffer() {
        return this.offer;
    }

    @Nullable
    public final String getOffersetId() {
        return this.offersetId;
    }

    public int hashCode() {
        String str = this.offersetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Offer offer = this.offer;
        return iHashCode + (offer != null ? offer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SingleOfferResponse(offersetId=" + this.offersetId + ", offer=" + this.offer + ")";
    }
}
