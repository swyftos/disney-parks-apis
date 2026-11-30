package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0005HÆ\u0003J5\u0010\u000f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseParksResponse;", "", "guestsToParkIds", "", "", "", "combinedEligibleParks", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "getGuestsToParkIds", "()Ljava/util/Map;", "getCombinedEligibleParks", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseParksResponse {

    @NotNull
    private final List<String> combinedEligibleParks;

    @NotNull
    private final Map<String, List<String>> guestsToParkIds;

    /* JADX WARN: Multi-variable type inference failed */
    public PlanningModifyPurchaseParksResponse(@NotNull Map<String, ? extends List<String>> map, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(map, "guestsToParkIds");
        Intrinsics.checkNotNullParameter(list, "combinedEligibleParks");
        this.guestsToParkIds = map;
        this.combinedEligibleParks = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyPurchaseParksResponse copy$default(PlanningModifyPurchaseParksResponse planningModifyPurchaseParksResponse, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            map = planningModifyPurchaseParksResponse.guestsToParkIds;
        }
        if ((i & 2) != 0) {
            list = planningModifyPurchaseParksResponse.combinedEligibleParks;
        }
        return planningModifyPurchaseParksResponse.copy(map, list);
    }

    @NotNull
    public final Map<String, List<String>> component1() {
        return this.guestsToParkIds;
    }

    @NotNull
    public final List<String> component2() {
        return this.combinedEligibleParks;
    }

    @NotNull
    public final PlanningModifyPurchaseParksResponse copy(@NotNull Map<String, ? extends List<String>> guestsToParkIds, @NotNull List<String> combinedEligibleParks) {
        Intrinsics.checkNotNullParameter(guestsToParkIds, "guestsToParkIds");
        Intrinsics.checkNotNullParameter(combinedEligibleParks, "combinedEligibleParks");
        return new PlanningModifyPurchaseParksResponse(guestsToParkIds, combinedEligibleParks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseParksResponse)) {
            return false;
        }
        PlanningModifyPurchaseParksResponse planningModifyPurchaseParksResponse = (PlanningModifyPurchaseParksResponse) other;
        return Intrinsics.areEqual(this.guestsToParkIds, planningModifyPurchaseParksResponse.guestsToParkIds) && Intrinsics.areEqual(this.combinedEligibleParks, planningModifyPurchaseParksResponse.combinedEligibleParks);
    }

    @NotNull
    public final List<String> getCombinedEligibleParks() {
        return this.combinedEligibleParks;
    }

    @NotNull
    public final Map<String, List<String>> getGuestsToParkIds() {
        return this.guestsToParkIds;
    }

    public int hashCode() {
        return (this.guestsToParkIds.hashCode() * 31) + this.combinedEligibleParks.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseParksResponse(guestsToParkIds=" + this.guestsToParkIds + ", combinedEligibleParks=" + this.combinedEligibleParks + ")";
    }
}
