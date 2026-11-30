package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderErrors;", "", "errorItinerary", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary;", "errorProducts", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;", "errorOffers", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedOffer;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary;Ljava/util/List;Ljava/util/List;)V", "getErrorItinerary", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary;", "getErrorProducts", "()Ljava/util/List;", "getErrorOffers", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderErrors {

    @Nullable
    private final FailedItinerary errorItinerary;

    @Nullable
    private final List<FailedOffer> errorOffers;

    @Nullable
    private final List<PlanningOrderProduct> errorProducts;

    public OrderErrors(@Nullable FailedItinerary failedItinerary, @Nullable List<PlanningOrderProduct> list, @Nullable List<FailedOffer> list2) {
        this.errorItinerary = failedItinerary;
        this.errorProducts = list;
        this.errorOffers = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderErrors copy$default(OrderErrors orderErrors, FailedItinerary failedItinerary, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            failedItinerary = orderErrors.errorItinerary;
        }
        if ((i & 2) != 0) {
            list = orderErrors.errorProducts;
        }
        if ((i & 4) != 0) {
            list2 = orderErrors.errorOffers;
        }
        return orderErrors.copy(failedItinerary, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FailedItinerary getErrorItinerary() {
        return this.errorItinerary;
    }

    @Nullable
    public final List<PlanningOrderProduct> component2() {
        return this.errorProducts;
    }

    @Nullable
    public final List<FailedOffer> component3() {
        return this.errorOffers;
    }

    @NotNull
    public final OrderErrors copy(@Nullable FailedItinerary errorItinerary, @Nullable List<PlanningOrderProduct> errorProducts, @Nullable List<FailedOffer> errorOffers) {
        return new OrderErrors(errorItinerary, errorProducts, errorOffers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderErrors)) {
            return false;
        }
        OrderErrors orderErrors = (OrderErrors) other;
        return Intrinsics.areEqual(this.errorItinerary, orderErrors.errorItinerary) && Intrinsics.areEqual(this.errorProducts, orderErrors.errorProducts) && Intrinsics.areEqual(this.errorOffers, orderErrors.errorOffers);
    }

    @Nullable
    public final FailedItinerary getErrorItinerary() {
        return this.errorItinerary;
    }

    @Nullable
    public final List<FailedOffer> getErrorOffers() {
        return this.errorOffers;
    }

    @Nullable
    public final List<PlanningOrderProduct> getErrorProducts() {
        return this.errorProducts;
    }

    public int hashCode() {
        FailedItinerary failedItinerary = this.errorItinerary;
        int iHashCode = (failedItinerary == null ? 0 : failedItinerary.hashCode()) * 31;
        List<PlanningOrderProduct> list = this.errorProducts;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<FailedOffer> list2 = this.errorOffers;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderErrors(errorItinerary=" + this.errorItinerary + ", errorProducts=" + this.errorProducts + ", errorOffers=" + this.errorOffers + ")";
    }
}
