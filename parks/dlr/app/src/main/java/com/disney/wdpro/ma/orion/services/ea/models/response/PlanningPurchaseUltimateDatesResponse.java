package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ,\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningPurchaseUltimateDatesResponse;", "", "dates", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningUltimateDateResponse;", "hasGuests", "", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "getDates", "()Ljava/util/List;", "getHasGuests", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningPurchaseUltimateDatesResponse;", "equals", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningPurchaseUltimateDatesResponse {

    @Nullable
    private final List<PlanningUltimateDateResponse> dates;

    @Nullable
    private final Boolean hasGuests;

    public PlanningPurchaseUltimateDatesResponse(@Nullable List<PlanningUltimateDateResponse> list, @Nullable Boolean bool) {
        this.dates = list;
        this.hasGuests = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningPurchaseUltimateDatesResponse copy$default(PlanningPurchaseUltimateDatesResponse planningPurchaseUltimateDatesResponse, List list, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            list = planningPurchaseUltimateDatesResponse.dates;
        }
        if ((i & 2) != 0) {
            bool = planningPurchaseUltimateDatesResponse.hasGuests;
        }
        return planningPurchaseUltimateDatesResponse.copy(list, bool);
    }

    @Nullable
    public final List<PlanningUltimateDateResponse> component1() {
        return this.dates;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHasGuests() {
        return this.hasGuests;
    }

    @NotNull
    public final PlanningPurchaseUltimateDatesResponse copy(@Nullable List<PlanningUltimateDateResponse> dates, @Nullable Boolean hasGuests) {
        return new PlanningPurchaseUltimateDatesResponse(dates, hasGuests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningPurchaseUltimateDatesResponse)) {
            return false;
        }
        PlanningPurchaseUltimateDatesResponse planningPurchaseUltimateDatesResponse = (PlanningPurchaseUltimateDatesResponse) other;
        return Intrinsics.areEqual(this.dates, planningPurchaseUltimateDatesResponse.dates) && Intrinsics.areEqual(this.hasGuests, planningPurchaseUltimateDatesResponse.hasGuests);
    }

    @Nullable
    public final List<PlanningUltimateDateResponse> getDates() {
        return this.dates;
    }

    @Nullable
    public final Boolean getHasGuests() {
        return this.hasGuests;
    }

    public int hashCode() {
        List<PlanningUltimateDateResponse> list = this.dates;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.hasGuests;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningPurchaseUltimateDatesResponse(dates=" + this.dates + ", hasGuests=" + this.hasGuests + ")";
    }
}
