package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningPurchaseUltimateProductsResponse;", "", "date", "Ljava/time/LocalDate;", "products", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningUltimateProductResponse;", "productLimit", "", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;I)V", "getDate", "()Ljava/time/LocalDate;", "getProducts", "()Ljava/util/List;", "getProductLimit", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningPurchaseUltimateProductsResponse {

    @NotNull
    private final LocalDate date;
    private final int productLimit;

    @NotNull
    private final List<PlanningUltimateProductResponse> products;

    public PlanningPurchaseUltimateProductsResponse(@NotNull LocalDate localDate, @NotNull List<PlanningUltimateProductResponse> list, int i) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(list, "products");
        this.date = localDate;
        this.products = list;
        this.productLimit = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningPurchaseUltimateProductsResponse copy$default(PlanningPurchaseUltimateProductsResponse planningPurchaseUltimateProductsResponse, LocalDate localDate, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            localDate = planningPurchaseUltimateProductsResponse.date;
        }
        if ((i2 & 2) != 0) {
            list = planningPurchaseUltimateProductsResponse.products;
        }
        if ((i2 & 4) != 0) {
            i = planningPurchaseUltimateProductsResponse.productLimit;
        }
        return planningPurchaseUltimateProductsResponse.copy(localDate, list, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<PlanningUltimateProductResponse> component2() {
        return this.products;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getProductLimit() {
        return this.productLimit;
    }

    @NotNull
    public final PlanningPurchaseUltimateProductsResponse copy(@NotNull LocalDate date, @NotNull List<PlanningUltimateProductResponse> products, int productLimit) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(products, "products");
        return new PlanningPurchaseUltimateProductsResponse(date, products, productLimit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningPurchaseUltimateProductsResponse)) {
            return false;
        }
        PlanningPurchaseUltimateProductsResponse planningPurchaseUltimateProductsResponse = (PlanningPurchaseUltimateProductsResponse) other;
        return Intrinsics.areEqual(this.date, planningPurchaseUltimateProductsResponse.date) && Intrinsics.areEqual(this.products, planningPurchaseUltimateProductsResponse.products) && this.productLimit == planningPurchaseUltimateProductsResponse.productLimit;
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    public final int getProductLimit() {
        return this.productLimit;
    }

    @NotNull
    public final List<PlanningUltimateProductResponse> getProducts() {
        return this.products;
    }

    public int hashCode() {
        return (((this.date.hashCode() * 31) + this.products.hashCode()) * 31) + Integer.hashCode(this.productLimit);
    }

    @NotNull
    public String toString() {
        return "PlanningPurchaseUltimateProductsResponse(date=" + this.date + ", products=" + this.products + ", productLimit=" + this.productLimit + ")";
    }
}
