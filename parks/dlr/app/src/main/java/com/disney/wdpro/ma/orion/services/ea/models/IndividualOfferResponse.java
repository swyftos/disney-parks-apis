package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/IndividualOfferResponse;", "", "offer", "Lcom/disney/wdpro/ma/orion/services/ea/models/Offer;", "oneClickToggle", "Lcom/disney/wdpro/ma/orion/services/ea/models/FeatureToggle;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/Offer;Lcom/disney/wdpro/ma/orion/services/ea/models/FeatureToggle;)V", "getOffer", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Offer;", "getOneClickToggle", "()Lcom/disney/wdpro/ma/orion/services/ea/models/FeatureToggle;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IndividualOfferResponse {

    @NotNull
    private final Offer offer;

    @Nullable
    private final FeatureToggle oneClickToggle;

    public IndividualOfferResponse(@NotNull Offer offer, @Nullable FeatureToggle featureToggle) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        this.offer = offer;
        this.oneClickToggle = featureToggle;
    }

    public static /* synthetic */ IndividualOfferResponse copy$default(IndividualOfferResponse individualOfferResponse, Offer offer, FeatureToggle featureToggle, int i, Object obj) {
        if ((i & 1) != 0) {
            offer = individualOfferResponse.offer;
        }
        if ((i & 2) != 0) {
            featureToggle = individualOfferResponse.oneClickToggle;
        }
        return individualOfferResponse.copy(offer, featureToggle);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FeatureToggle getOneClickToggle() {
        return this.oneClickToggle;
    }

    @NotNull
    public final IndividualOfferResponse copy(@NotNull Offer offer, @Nullable FeatureToggle oneClickToggle) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        return new IndividualOfferResponse(offer, oneClickToggle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndividualOfferResponse)) {
            return false;
        }
        IndividualOfferResponse individualOfferResponse = (IndividualOfferResponse) other;
        return Intrinsics.areEqual(this.offer, individualOfferResponse.offer) && Intrinsics.areEqual(this.oneClickToggle, individualOfferResponse.oneClickToggle);
    }

    @NotNull
    public final Offer getOffer() {
        return this.offer;
    }

    @Nullable
    public final FeatureToggle getOneClickToggle() {
        return this.oneClickToggle;
    }

    public int hashCode() {
        int iHashCode = this.offer.hashCode() * 31;
        FeatureToggle featureToggle = this.oneClickToggle;
        return iHashCode + (featureToggle == null ? 0 : featureToggle.hashCode());
    }

    @NotNull
    public String toString() {
        return "IndividualOfferResponse(offer=" + this.offer + ", oneClickToggle=" + this.oneClickToggle + ")";
    }
}
