package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOfferSetGroup;", "", "expirySeconds", "", "offerSets", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOfferSet;", "<init>", "(ILjava/util/List;)V", "getExpirySeconds", "()I", "getOfferSets", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOfferSetGroup {
    private final int expirySeconds;

    @NotNull
    private final List<PlanningOfferSet> offerSets;

    public PlanningOfferSetGroup(int i, @NotNull List<PlanningOfferSet> list) {
        Intrinsics.checkNotNullParameter(list, "offerSets");
        this.expirySeconds = i;
        this.offerSets = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOfferSetGroup copy$default(PlanningOfferSetGroup planningOfferSetGroup, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = planningOfferSetGroup.expirySeconds;
        }
        if ((i2 & 2) != 0) {
            list = planningOfferSetGroup.offerSets;
        }
        return planningOfferSetGroup.copy(i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getExpirySeconds() {
        return this.expirySeconds;
    }

    @NotNull
    public final List<PlanningOfferSet> component2() {
        return this.offerSets;
    }

    @NotNull
    public final PlanningOfferSetGroup copy(int expirySeconds, @NotNull List<PlanningOfferSet> offerSets) {
        Intrinsics.checkNotNullParameter(offerSets, "offerSets");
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
        return this.expirySeconds == planningOfferSetGroup.expirySeconds && Intrinsics.areEqual(this.offerSets, planningOfferSetGroup.offerSets);
    }

    public final int getExpirySeconds() {
        return this.expirySeconds;
    }

    @NotNull
    public final List<PlanningOfferSet> getOfferSets() {
        return this.offerSets;
    }

    public int hashCode() {
        return (Integer.hashCode(this.expirySeconds) * 31) + this.offerSets.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningOfferSetGroup(expirySeconds=" + this.expirySeconds + ", offerSets=" + this.offerSets + ")";
    }
}
