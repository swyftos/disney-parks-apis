package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSetGroup;", "", "expirySeconds", "", "offerSets", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSet;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getExpirySeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOfferSets", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSetGroup;", "equals", "", "other", "hashCode", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOfferSetGroup {

    @Nullable
    private final Integer expirySeconds;

    @Nullable
    private final List<PlanningOfferSet> offerSets;

    public PlanningOfferSetGroup(@Nullable Integer num, @Nullable List<PlanningOfferSet> list) {
        this.expirySeconds = num;
        this.offerSets = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOfferSetGroup copy$default(PlanningOfferSetGroup planningOfferSetGroup, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = planningOfferSetGroup.expirySeconds;
        }
        if ((i & 2) != 0) {
            list = planningOfferSetGroup.offerSets;
        }
        return planningOfferSetGroup.copy(num, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getExpirySeconds() {
        return this.expirySeconds;
    }

    @Nullable
    public final List<PlanningOfferSet> component2() {
        return this.offerSets;
    }

    @NotNull
    public final PlanningOfferSetGroup copy(@Nullable Integer expirySeconds, @Nullable List<PlanningOfferSet> offerSets) {
        return new PlanningOfferSetGroup(expirySeconds, offerSets);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOfferSetGroup)) {
            return false;
        }
        PlanningOfferSetGroup planningOfferSetGroup = (PlanningOfferSetGroup) other;
        return Intrinsics.areEqual(this.expirySeconds, planningOfferSetGroup.expirySeconds) && Intrinsics.areEqual(this.offerSets, planningOfferSetGroup.offerSets);
    }

    @Nullable
    public final Integer getExpirySeconds() {
        return this.expirySeconds;
    }

    @Nullable
    public final List<PlanningOfferSet> getOfferSets() {
        return this.offerSets;
    }

    public int hashCode() {
        Integer num = this.expirySeconds;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<PlanningOfferSet> list = this.offerSets;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOfferSetGroup(expirySeconds=" + this.expirySeconds + ", offerSets=" + this.offerSets + ")";
    }
}
