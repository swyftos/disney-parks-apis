package com.disney.wdpro.opp.dine.mvvm.product.model;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\bR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductPriceModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dollars", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cents", "<init>", "(II)V", "getDollars", "()I", "getCents", "dollarsAbs", "getDollarsAbs", "centsAbs", "getCentsAbs", "isNegativePrice", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "()Z", "total", "getTotal", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductPriceModel {
    public static final int $stable = 0;
    private final int cents;
    private final int dollars;

    public ProductPriceModel(int i, int i2) {
        this.dollars = i;
        this.cents = i2;
    }

    public final int getCents() {
        return this.cents;
    }

    public final int getCentsAbs() {
        return (int) Math.abs(this.cents);
    }

    public final int getDollars() {
        return this.dollars;
    }

    public final int getDollarsAbs() {
        return (int) Math.abs(this.dollars);
    }

    public final int getTotal() {
        return (this.dollars * 100) + this.cents;
    }

    public final boolean isNegativePrice() {
        return this.dollars < 0 || this.cents < 0;
    }
}
