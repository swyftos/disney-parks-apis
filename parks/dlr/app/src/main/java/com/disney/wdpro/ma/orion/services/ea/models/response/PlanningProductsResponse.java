package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningProductsResponse;", "", "date", "Ljava/time/LocalDate;", "productSelectionLimits", "", "", "", "groups", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningProductGroup;", "<init>", "(Ljava/time/LocalDate;Ljava/util/Map;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getProductSelectionLimits", "()Ljava/util/Map;", "getGroups", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningProductsResponse {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<PlanningProductGroup> groups;

    @Nullable
    private final Map<String, Integer> productSelectionLimits;

    public PlanningProductsResponse(@Nullable LocalDate localDate, @Nullable Map<String, Integer> map, @Nullable List<PlanningProductGroup> list) {
        this.date = localDate;
        this.productSelectionLimits = map;
        this.groups = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningProductsResponse copy$default(PlanningProductsResponse planningProductsResponse, LocalDate localDate, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningProductsResponse.date;
        }
        if ((i & 2) != 0) {
            map = planningProductsResponse.productSelectionLimits;
        }
        if ((i & 4) != 0) {
            list = planningProductsResponse.groups;
        }
        return planningProductsResponse.copy(localDate, map, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final Map<String, Integer> component2() {
        return this.productSelectionLimits;
    }

    @Nullable
    public final List<PlanningProductGroup> component3() {
        return this.groups;
    }

    @NotNull
    public final PlanningProductsResponse copy(@Nullable LocalDate date, @Nullable Map<String, Integer> productSelectionLimits, @Nullable List<PlanningProductGroup> groups) {
        return new PlanningProductsResponse(date, productSelectionLimits, groups);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningProductsResponse)) {
            return false;
        }
        PlanningProductsResponse planningProductsResponse = (PlanningProductsResponse) other;
        return Intrinsics.areEqual(this.date, planningProductsResponse.date) && Intrinsics.areEqual(this.productSelectionLimits, planningProductsResponse.productSelectionLimits) && Intrinsics.areEqual(this.groups, planningProductsResponse.groups);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<PlanningProductGroup> getGroups() {
        return this.groups;
    }

    @Nullable
    public final Map<String, Integer> getProductSelectionLimits() {
        return this.productSelectionLimits;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        Map<String, Integer> map = this.productSelectionLimits;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<PlanningProductGroup> list = this.groups;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningProductsResponse(date=" + this.date + ", productSelectionLimits=" + this.productSelectionLimits + ", groups=" + this.groups + ")";
    }
}
