package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u000f\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseParksResponse;", "", "guestsToParkIds", "", "", "", "combinedEligibleParks", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "getGuestsToParkIds", "()Ljava/util/Map;", "getCombinedEligibleParks", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseParksResponse {

    @Nullable
    private final List<String> combinedEligibleParks;

    @Nullable
    private final Map<String, List<String>> guestsToParkIds;

    /* JADX WARN: Multi-variable type inference failed */
    public PlanningModifyPurchaseParksResponse(@Nullable Map<String, ? extends List<String>> map, @Nullable List<String> list) {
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

    @Nullable
    public final Map<String, List<String>> component1() {
        return this.guestsToParkIds;
    }

    @Nullable
    public final List<String> component2() {
        return this.combinedEligibleParks;
    }

    @NotNull
    public final PlanningModifyPurchaseParksResponse copy(@Nullable Map<String, ? extends List<String>> guestsToParkIds, @Nullable List<String> combinedEligibleParks) {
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

    @Nullable
    public final List<String> getCombinedEligibleParks() {
        return this.combinedEligibleParks;
    }

    @Nullable
    public final Map<String, List<String>> getGuestsToParkIds() {
        return this.guestsToParkIds;
    }

    public int hashCode() {
        Map<String, List<String>> map = this.guestsToParkIds;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<String> list = this.combinedEligibleParks;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseParksResponse(guestsToParkIds=" + this.guestsToParkIds + ", combinedEligibleParks=" + this.combinedEligibleParks + ")";
    }
}
