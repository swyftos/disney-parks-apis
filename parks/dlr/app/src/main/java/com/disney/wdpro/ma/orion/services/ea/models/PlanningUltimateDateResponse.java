package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningUltimateDateResponse;", "", "date", "Ljava/time/LocalDate;", "isAvailable", "", "generalPricing", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningUltimateProductPricingResponse;", "<init>", "(Ljava/time/LocalDate;ZLjava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "()Z", "getGeneralPricing", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningUltimateDateResponse {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final List<PlanningUltimateProductPricingResponse> generalPricing;
    private final boolean isAvailable;

    public PlanningUltimateDateResponse(@NotNull LocalDate localDate, boolean z, @NotNull List<PlanningUltimateProductPricingResponse> list) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(list, "generalPricing");
        this.date = localDate;
        this.isAvailable = z;
        this.generalPricing = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningUltimateDateResponse copy$default(PlanningUltimateDateResponse planningUltimateDateResponse, LocalDate localDate, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningUltimateDateResponse.date;
        }
        if ((i & 2) != 0) {
            z = planningUltimateDateResponse.isAvailable;
        }
        if ((i & 4) != 0) {
            list = planningUltimateDateResponse.generalPricing;
        }
        return planningUltimateDateResponse.copy(localDate, z, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public final List<PlanningUltimateProductPricingResponse> component3() {
        return this.generalPricing;
    }

    @NotNull
    public final PlanningUltimateDateResponse copy(@NotNull LocalDate date, boolean isAvailable, @NotNull List<PlanningUltimateProductPricingResponse> generalPricing) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(generalPricing, "generalPricing");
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
        return Intrinsics.areEqual(this.date, planningUltimateDateResponse.date) && this.isAvailable == planningUltimateDateResponse.isAvailable && Intrinsics.areEqual(this.generalPricing, planningUltimateDateResponse.generalPricing);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<PlanningUltimateProductPricingResponse> getGeneralPricing() {
        return this.generalPricing;
    }

    public int hashCode() {
        return (((this.date.hashCode() * 31) + Boolean.hashCode(this.isAvailable)) * 31) + this.generalPricing.hashCode();
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        return "PlanningUltimateDateResponse(date=" + this.date + ", isAvailable=" + this.isAvailable + ", generalPricing=" + this.generalPricing + ")";
    }
}
