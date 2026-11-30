package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J8\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0004\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningUltimateDateResponse;", "", "date", "Ljava/time/LocalDate;", "isAvailable", "", "generalPricing", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningUltimateProductPricingResponse;", "<init>", "(Ljava/time/LocalDate;Ljava/lang/Boolean;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGeneralPricing", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/time/LocalDate;Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningUltimateDateResponse;", "equals", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningUltimateDateResponse {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<PlanningUltimateProductPricingResponse> generalPricing;

    @Nullable
    private final Boolean isAvailable;

    public PlanningUltimateDateResponse(@Nullable LocalDate localDate, @Nullable Boolean bool, @Nullable List<PlanningUltimateProductPricingResponse> list) {
        this.date = localDate;
        this.isAvailable = bool;
        this.generalPricing = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningUltimateDateResponse copy$default(PlanningUltimateDateResponse planningUltimateDateResponse, LocalDate localDate, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningUltimateDateResponse.date;
        }
        if ((i & 2) != 0) {
            bool = planningUltimateDateResponse.isAvailable;
        }
        if ((i & 4) != 0) {
            list = planningUltimateDateResponse.generalPricing;
        }
        return planningUltimateDateResponse.copy(localDate, bool, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsAvailable() {
        return this.isAvailable;
    }

    @Nullable
    public final List<PlanningUltimateProductPricingResponse> component3() {
        return this.generalPricing;
    }

    @NotNull
    public final PlanningUltimateDateResponse copy(@Nullable LocalDate date, @Nullable Boolean isAvailable, @Nullable List<PlanningUltimateProductPricingResponse> generalPricing) {
        return new PlanningUltimateDateResponse(date, isAvailable, generalPricing);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningUltimateDateResponse)) {
            return false;
        }
        PlanningUltimateDateResponse planningUltimateDateResponse = (PlanningUltimateDateResponse) other;
        return Intrinsics.areEqual(this.date, planningUltimateDateResponse.date) && Intrinsics.areEqual(this.isAvailable, planningUltimateDateResponse.isAvailable) && Intrinsics.areEqual(this.generalPricing, planningUltimateDateResponse.generalPricing);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<PlanningUltimateProductPricingResponse> getGeneralPricing() {
        return this.generalPricing;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        Boolean bool = this.isAvailable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<PlanningUltimateProductPricingResponse> list = this.generalPricing;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @Nullable
    public final Boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        return "PlanningUltimateDateResponse(date=" + this.date + ", isAvailable=" + this.isAvailable + ", generalPricing=" + this.generalPricing + ")";
    }
}
