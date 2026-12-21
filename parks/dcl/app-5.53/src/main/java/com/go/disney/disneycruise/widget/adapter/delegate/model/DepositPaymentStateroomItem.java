package com.go.disney.disneycruise.widget.adapter.delegate.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentStateroomItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentStateroomItem;", "", "", "title", "price", "", "priceValue", "", "visible", "<init>", "(Ljava/lang/String;Ljava/lang/String;DZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getPrice", "D", "getPriceValue", "()D", "Z", "getVisible", "()Z", "setVisible", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DepositPaymentStateroomItem {
    private final String price;
    private final double priceValue;
    private final String title;
    private boolean visible;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepositPaymentStateroomItem)) {
            return false;
        }
        DepositPaymentStateroomItem depositPaymentStateroomItem = (DepositPaymentStateroomItem) other;
        return Intrinsics.areEqual(this.title, depositPaymentStateroomItem.title) && Intrinsics.areEqual(this.price, depositPaymentStateroomItem.price) && Double.compare(this.priceValue, depositPaymentStateroomItem.priceValue) == 0 && this.visible == depositPaymentStateroomItem.visible;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.price.hashCode()) * 31) + Double.hashCode(this.priceValue)) * 31) + Boolean.hashCode(this.visible);
    }

    public String toString() {
        return "DepositPaymentStateroomItem(title=" + this.title + ", price=" + this.price + ", priceValue=" + this.priceValue + ", visible=" + this.visible + ')';
    }

    public DepositPaymentStateroomItem(String str, String str2, double d, boolean z) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "price");
        this.title = str;
        this.price = str2;
        this.priceValue = d;
        this.visible = z;
    }

    public final String getPrice() {
        return this.price;
    }

    public final double getPriceValue() {
        return this.priceValue;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }
}
