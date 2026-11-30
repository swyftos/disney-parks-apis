package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import com.disney.wdpro.service.utils.Currency;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetSummary;", "", "", "totalQuantity", "previousQuantity", "Lcom/disney/wdpro/service/utils/Currency;", "totalPrice", "previousPrice", "", "Lcom/disney/wdpro/commons/adapter/g;", "selectedAddOns", "<init>", "(IILcom/disney/wdpro/service/utils/Currency;Lcom/disney/wdpro/service/utils/Currency;Ljava/util/List;)V", "I", "getTotalQuantity", "()I", "getPreviousQuantity", "Lcom/disney/wdpro/service/utils/Currency;", "getTotalPrice", "()Lcom/disney/wdpro/service/utils/Currency;", "getPreviousPrice", "Ljava/util/List;", "getSelectedAddOns", "()Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnBottomSheetSummary {

    @NotNull
    private final Currency previousPrice;
    private final int previousQuantity;

    @NotNull
    private final List<com.disney.wdpro.commons.adapter.g> selectedAddOns;

    @NotNull
    private final Currency totalPrice;
    private final int totalQuantity;

    /* JADX WARN: Multi-variable type inference failed */
    public AddOnBottomSheetSummary(int i, int i2, @NotNull Currency currency, @NotNull Currency currency2, @NotNull List<? extends com.disney.wdpro.commons.adapter.g> list) {
        Intrinsics.checkNotNullParameter(currency, "totalPrice");
        Intrinsics.checkNotNullParameter(currency2, "previousPrice");
        Intrinsics.checkNotNullParameter(list, "selectedAddOns");
        this.totalQuantity = i;
        this.previousQuantity = i2;
        this.totalPrice = currency;
        this.previousPrice = currency2;
        this.selectedAddOns = list;
    }

    @NotNull
    public final Currency getPreviousPrice() {
        return this.previousPrice;
    }

    public final int getPreviousQuantity() {
        return this.previousQuantity;
    }

    @NotNull
    public final List<com.disney.wdpro.commons.adapter.g> getSelectedAddOns() {
        return this.selectedAddOns;
    }

    @NotNull
    public final Currency getTotalPrice() {
        return this.totalPrice;
    }

    public final int getTotalQuantity() {
        return this.totalQuantity;
    }
}
