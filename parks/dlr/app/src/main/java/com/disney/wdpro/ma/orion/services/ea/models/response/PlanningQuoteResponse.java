package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningQuoteResponse;", "", "subtotal", "", "products", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningQuoteProduct;", "<init>", "(Ljava/lang/Float;Ljava/util/List;)V", "getSubtotal", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getProducts", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Float;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningQuoteResponse;", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningQuoteResponse {

    @Nullable
    private final List<PlanningQuoteProduct> products;

    @Nullable
    private final Float subtotal;

    public PlanningQuoteResponse(@Nullable Float f, @Nullable List<PlanningQuoteProduct> list) {
        this.subtotal = f;
        this.products = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningQuoteResponse copy$default(PlanningQuoteResponse planningQuoteResponse, Float f, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            f = planningQuoteResponse.subtotal;
        }
        if ((i & 2) != 0) {
            list = planningQuoteResponse.products;
        }
        return planningQuoteResponse.copy(f, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    public final List<PlanningQuoteProduct> component2() {
        return this.products;
    }

    @NotNull
    public final PlanningQuoteResponse copy(@Nullable Float subtotal, @Nullable List<PlanningQuoteProduct> products) {
        return new PlanningQuoteResponse(subtotal, products);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningQuoteResponse)) {
            return false;
        }
        PlanningQuoteResponse planningQuoteResponse = (PlanningQuoteResponse) other;
        return Intrinsics.areEqual(this.subtotal, planningQuoteResponse.subtotal) && Intrinsics.areEqual(this.products, planningQuoteResponse.products);
    }

    @Nullable
    public final List<PlanningQuoteProduct> getProducts() {
        return this.products;
    }

    @Nullable
    public final Float getSubtotal() {
        return this.subtotal;
    }

    public int hashCode() {
        Float f = this.subtotal;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        List<PlanningQuoteProduct> list = this.products;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningQuoteResponse(subtotal=" + this.subtotal + ", products=" + this.products + ")";
    }
}
