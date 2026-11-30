package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSet;", "", "offerSetId", "", "offers", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOffer;", "expiryDateTime", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDateTime;)V", "getOfferSetId", "()Ljava/lang/String;", "getOffers", "()Ljava/util/List;", "getExpiryDateTime", "()Ljava/time/LocalDateTime;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOfferSet {

    @Nullable
    private final LocalDateTime expiryDateTime;

    @Nullable
    private final String offerSetId;

    @Nullable
    private final List<PlanningOffer> offers;

    public PlanningOfferSet(@Nullable String str, @Nullable List<PlanningOffer> list, @Nullable LocalDateTime localDateTime) {
        this.offerSetId = str;
        this.offers = list;
        this.expiryDateTime = localDateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOfferSet copy$default(PlanningOfferSet planningOfferSet, String str, List list, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningOfferSet.offerSetId;
        }
        if ((i & 2) != 0) {
            list = planningOfferSet.offers;
        }
        if ((i & 4) != 0) {
            localDateTime = planningOfferSet.expiryDateTime;
        }
        return planningOfferSet.copy(str, list, localDateTime);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @Nullable
    public final List<PlanningOffer> component2() {
        return this.offers;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getExpiryDateTime() {
        return this.expiryDateTime;
    }

    @NotNull
    public final PlanningOfferSet copy(@Nullable String offerSetId, @Nullable List<PlanningOffer> offers, @Nullable LocalDateTime expiryDateTime) {
        return new PlanningOfferSet(offerSetId, offers, expiryDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOfferSet)) {
            return false;
        }
        PlanningOfferSet planningOfferSet = (PlanningOfferSet) other;
        return Intrinsics.areEqual(this.offerSetId, planningOfferSet.offerSetId) && Intrinsics.areEqual(this.offers, planningOfferSet.offers) && Intrinsics.areEqual(this.expiryDateTime, planningOfferSet.expiryDateTime);
    }

    @Nullable
    public final LocalDateTime getExpiryDateTime() {
        return this.expiryDateTime;
    }

    @Nullable
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @Nullable
    public final List<PlanningOffer> getOffers() {
        return this.offers;
    }

    public int hashCode() {
        String str = this.offerSetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PlanningOffer> list = this.offers;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LocalDateTime localDateTime = this.expiryDateTime;
        return iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOfferSet(offerSetId=" + this.offerSetId + ", offers=" + this.offers + ", expiryDateTime=" + this.expiryDateTime + ")";
    }
}
