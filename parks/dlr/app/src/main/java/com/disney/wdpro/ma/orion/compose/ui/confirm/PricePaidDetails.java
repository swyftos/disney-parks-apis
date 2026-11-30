package com.disney.wdpro.ma.orion.compose.ui.confirm;

import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionLabelWithValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;", "", "totalOrder", "Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;)V", "getTotalOrder", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;", "PricePaidDetailsTotalOrderOnly", "PricePaidDetailsWithAdditionalPricing", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails$PricePaidDetailsTotalOrderOnly;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails$PricePaidDetailsWithAdditionalPricing;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PricePaidDetails {
    public static final int $stable = 8;

    @NotNull
    private final OrionLabelWithValue totalOrder;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails$PricePaidDetailsTotalOrderOnly;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;", "totalOrder", "Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;)V", "getTotalOrder", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PricePaidDetailsTotalOrderOnly extends PricePaidDetails {
        public static final int $stable = 8;

        @NotNull
        private final OrionLabelWithValue totalOrder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PricePaidDetailsTotalOrderOnly(@NotNull OrionLabelWithValue orionLabelWithValue) {
            super(orionLabelWithValue, null);
            Intrinsics.checkNotNullParameter(orionLabelWithValue, "totalOrder");
            this.totalOrder = orionLabelWithValue;
        }

        public static /* synthetic */ PricePaidDetailsTotalOrderOnly copy$default(PricePaidDetailsTotalOrderOnly pricePaidDetailsTotalOrderOnly, OrionLabelWithValue orionLabelWithValue, int i, Object obj) {
            if ((i & 1) != 0) {
                orionLabelWithValue = pricePaidDetailsTotalOrderOnly.totalOrder;
            }
            return pricePaidDetailsTotalOrderOnly.copy(orionLabelWithValue);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionLabelWithValue getTotalOrder() {
            return this.totalOrder;
        }

        @NotNull
        public final PricePaidDetailsTotalOrderOnly copy(@NotNull OrionLabelWithValue totalOrder) {
            Intrinsics.checkNotNullParameter(totalOrder, "totalOrder");
            return new PricePaidDetailsTotalOrderOnly(totalOrder);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PricePaidDetailsTotalOrderOnly) && Intrinsics.areEqual(this.totalOrder, ((PricePaidDetailsTotalOrderOnly) other).totalOrder);
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.confirm.PricePaidDetails
        @NotNull
        public OrionLabelWithValue getTotalOrder() {
            return this.totalOrder;
        }

        public int hashCode() {
            return this.totalOrder.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePaidDetailsTotalOrderOnly(totalOrder=" + this.totalOrder + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails$PricePaidDetailsWithAdditionalPricing;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;", "totalOrder", "Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;", "subTotal", "tax", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;)V", "getTotalOrder", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;", "getSubTotal", "getTax", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PricePaidDetailsWithAdditionalPricing extends PricePaidDetails {
        public static final int $stable = 8;

        @NotNull
        private final OrionLabelWithValue subTotal;

        @NotNull
        private final OrionLabelWithValue tax;

        @NotNull
        private final OrionLabelWithValue totalOrder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PricePaidDetailsWithAdditionalPricing(@NotNull OrionLabelWithValue orionLabelWithValue, @NotNull OrionLabelWithValue orionLabelWithValue2, @NotNull OrionLabelWithValue orionLabelWithValue3) {
            super(orionLabelWithValue, null);
            Intrinsics.checkNotNullParameter(orionLabelWithValue, "totalOrder");
            Intrinsics.checkNotNullParameter(orionLabelWithValue2, "subTotal");
            Intrinsics.checkNotNullParameter(orionLabelWithValue3, "tax");
            this.totalOrder = orionLabelWithValue;
            this.subTotal = orionLabelWithValue2;
            this.tax = orionLabelWithValue3;
        }

        public static /* synthetic */ PricePaidDetailsWithAdditionalPricing copy$default(PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing, OrionLabelWithValue orionLabelWithValue, OrionLabelWithValue orionLabelWithValue2, OrionLabelWithValue orionLabelWithValue3, int i, Object obj) {
            if ((i & 1) != 0) {
                orionLabelWithValue = pricePaidDetailsWithAdditionalPricing.totalOrder;
            }
            if ((i & 2) != 0) {
                orionLabelWithValue2 = pricePaidDetailsWithAdditionalPricing.subTotal;
            }
            if ((i & 4) != 0) {
                orionLabelWithValue3 = pricePaidDetailsWithAdditionalPricing.tax;
            }
            return pricePaidDetailsWithAdditionalPricing.copy(orionLabelWithValue, orionLabelWithValue2, orionLabelWithValue3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionLabelWithValue getTotalOrder() {
            return this.totalOrder;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionLabelWithValue getSubTotal() {
            return this.subTotal;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionLabelWithValue getTax() {
            return this.tax;
        }

        @NotNull
        public final PricePaidDetailsWithAdditionalPricing copy(@NotNull OrionLabelWithValue totalOrder, @NotNull OrionLabelWithValue subTotal, @NotNull OrionLabelWithValue tax) {
            Intrinsics.checkNotNullParameter(totalOrder, "totalOrder");
            Intrinsics.checkNotNullParameter(subTotal, "subTotal");
            Intrinsics.checkNotNullParameter(tax, "tax");
            return new PricePaidDetailsWithAdditionalPricing(totalOrder, subTotal, tax);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PricePaidDetailsWithAdditionalPricing)) {
                return false;
            }
            PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing = (PricePaidDetailsWithAdditionalPricing) other;
            return Intrinsics.areEqual(this.totalOrder, pricePaidDetailsWithAdditionalPricing.totalOrder) && Intrinsics.areEqual(this.subTotal, pricePaidDetailsWithAdditionalPricing.subTotal) && Intrinsics.areEqual(this.tax, pricePaidDetailsWithAdditionalPricing.tax);
        }

        @NotNull
        public final OrionLabelWithValue getSubTotal() {
            return this.subTotal;
        }

        @NotNull
        public final OrionLabelWithValue getTax() {
            return this.tax;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.confirm.PricePaidDetails
        @NotNull
        public OrionLabelWithValue getTotalOrder() {
            return this.totalOrder;
        }

        public int hashCode() {
            return (((this.totalOrder.hashCode() * 31) + this.subTotal.hashCode()) * 31) + this.tax.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePaidDetailsWithAdditionalPricing(totalOrder=" + this.totalOrder + ", subTotal=" + this.subTotal + ", tax=" + this.tax + ")";
        }
    }

    public /* synthetic */ PricePaidDetails(OrionLabelWithValue orionLabelWithValue, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionLabelWithValue);
    }

    @NotNull
    public OrionLabelWithValue getTotalOrder() {
        return this.totalOrder;
    }

    private PricePaidDetails(OrionLabelWithValue orionLabelWithValue) {
        this.totalOrder = orionLabelWithValue;
    }
}
