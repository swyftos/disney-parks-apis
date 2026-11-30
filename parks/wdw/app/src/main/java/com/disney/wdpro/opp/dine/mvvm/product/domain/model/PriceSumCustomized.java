package com.disney.wdpro.opp.dine.mvvm.product.domain.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/domain/model/PriceSumCustomized;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "priceSum", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isCustomized", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(IZ)V", "getPriceSum", "()I", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PriceSumCustomized {
    public static final int $stable = 0;
    private final boolean isCustomized;
    private final int priceSum;

    public PriceSumCustomized(int i, boolean z) {
        this.priceSum = i;
        this.isCustomized = z;
    }

    public static /* synthetic */ PriceSumCustomized copy$default(PriceSumCustomized priceSumCustomized, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = priceSumCustomized.priceSum;
        }
        if ((i2 & 2) != 0) {
            z = priceSumCustomized.isCustomized;
        }
        return priceSumCustomized.copy(i, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPriceSum() {
        return this.priceSum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCustomized() {
        return this.isCustomized;
    }

    @NotNull
    public final PriceSumCustomized copy(int priceSum, boolean isCustomized) {
        return new PriceSumCustomized(priceSum, isCustomized);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSumCustomized)) {
            return false;
        }
        PriceSumCustomized priceSumCustomized = (PriceSumCustomized) other;
        return this.priceSum == priceSumCustomized.priceSum && this.isCustomized == priceSumCustomized.isCustomized;
    }

    public final int getPriceSum() {
        return this.priceSum;
    }

    public int hashCode() {
        return (Integer.hashCode(this.priceSum) * 31) + Boolean.hashCode(this.isCustomized);
    }

    public final boolean isCustomized() {
        return this.isCustomized;
    }

    @NotNull
    public String toString() {
        return "PriceSumCustomized(priceSum=" + this.priceSum + ", isCustomized=" + this.isCustomized + ")";
    }
}
