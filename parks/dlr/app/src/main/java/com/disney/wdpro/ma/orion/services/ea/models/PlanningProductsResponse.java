package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningProductsResponse;", "", "date", "Ljava/time/LocalDate;", "productSelectionLimits", "", "", "", "groups", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningProductGroup;", "<init>", "(Ljava/time/LocalDate;Ljava/util/Map;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getProductSelectionLimits", "()Ljava/util/Map;", "getGroups", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningProductsResponse {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final List<PlanningProductGroup> groups;

    @NotNull
    private final Map<String, Integer> productSelectionLimits;

    public PlanningProductsResponse(@NotNull LocalDate localDate, @NotNull Map<String, Integer> map, @NotNull List<PlanningProductGroup> list) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(map, "productSelectionLimits");
        Intrinsics.checkNotNullParameter(list, "groups");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final Map<String, Integer> component2() {
        return this.productSelectionLimits;
    }

    @NotNull
    public final List<PlanningProductGroup> component3() {
        return this.groups;
    }

    @NotNull
    public final PlanningProductsResponse copy(@NotNull LocalDate date, @NotNull Map<String, Integer> productSelectionLimits, @NotNull List<PlanningProductGroup> groups) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(productSelectionLimits, "productSelectionLimits");
        Intrinsics.checkNotNullParameter(groups, "groups");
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

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<PlanningProductGroup> getGroups() {
        return this.groups;
    }

    @NotNull
    public final Map<String, Integer> getProductSelectionLimits() {
        return this.productSelectionLimits;
    }

    public int hashCode() {
        return (((this.date.hashCode() * 31) + this.productSelectionLimits.hashCode()) * 31) + this.groups.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningProductsResponse(date=" + this.date + ", productSelectionLimits=" + this.productSelectionLimits + ", groups=" + this.groups + ")";
    }
}
