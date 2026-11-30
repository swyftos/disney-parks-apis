package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationOfferSet;", "", "offerSetId", "", "offer", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOffer;", "expiryDateTime", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOffer;Ljava/time/LocalDateTime;)V", "getOfferSetId", "()Ljava/lang/String;", "getOffer", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOffer;", "getExpiryDateTime", "()Ljava/time/LocalDateTime;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModificationOfferSet {

    @NotNull
    private final LocalDateTime expiryDateTime;

    @NotNull
    private final PlanningOffer offer;

    @NotNull
    private final String offerSetId;

    public PlanningModificationOfferSet(@NotNull String str, @NotNull PlanningOffer planningOffer, @NotNull LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(str, "offerSetId");
        Intrinsics.checkNotNullParameter(planningOffer, "offer");
        Intrinsics.checkNotNullParameter(localDateTime, "expiryDateTime");
        this.offerSetId = str;
        this.offer = planningOffer;
        this.expiryDateTime = localDateTime;
    }

    public static /* synthetic */ PlanningModificationOfferSet copy$default(PlanningModificationOfferSet planningModificationOfferSet, String str, PlanningOffer planningOffer, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningModificationOfferSet.offerSetId;
        }
        if ((i & 2) != 0) {
            planningOffer = planningModificationOfferSet.offer;
        }
        if ((i & 4) != 0) {
            localDateTime = planningModificationOfferSet.expiryDateTime;
        }
        return planningModificationOfferSet.copy(str, planningOffer, localDateTime);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningOffer getOffer() {
        return this.offer;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getExpiryDateTime() {
        return this.expiryDateTime;
    }

    @NotNull
    public final PlanningModificationOfferSet copy(@NotNull String offerSetId, @NotNull PlanningOffer offer, @NotNull LocalDateTime expiryDateTime) {
        Intrinsics.checkNotNullParameter(offerSetId, "offerSetId");
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(expiryDateTime, "expiryDateTime");
        return new PlanningModificationOfferSet(offerSetId, offer, expiryDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModificationOfferSet)) {
            return false;
        }
        PlanningModificationOfferSet planningModificationOfferSet = (PlanningModificationOfferSet) other;
        return Intrinsics.areEqual(this.offerSetId, planningModificationOfferSet.offerSetId) && Intrinsics.areEqual(this.offer, planningModificationOfferSet.offer) && Intrinsics.areEqual(this.expiryDateTime, planningModificationOfferSet.expiryDateTime);
    }

    @NotNull
    public final LocalDateTime getExpiryDateTime() {
        return this.expiryDateTime;
    }

    @NotNull
    public final PlanningOffer getOffer() {
        return this.offer;
    }

    @NotNull
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    public int hashCode() {
        return (((this.offerSetId.hashCode() * 31) + this.offer.hashCode()) * 31) + this.expiryDateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModificationOfferSet(offerSetId=" + this.offerSetId + ", offer=" + this.offer + ", expiryDateTime=" + this.expiryDateTime + ")";
    }
}
