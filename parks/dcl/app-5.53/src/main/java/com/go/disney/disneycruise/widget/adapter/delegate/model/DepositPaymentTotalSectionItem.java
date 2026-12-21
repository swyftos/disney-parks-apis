package com.go.disney.disneycruise.widget.adapter.delegate.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentTotalSectionItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentTotalSectionItem;", "", "", "totalTitle", "totalPrice", "totalDescription", "currencySymbol", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTotalTitle", "getTotalPrice", "setTotalPrice", "(Ljava/lang/String;)V", "getTotalDescription", "getCurrencySymbol", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DepositPaymentTotalSectionItem {
    private final String currencySymbol;
    private final String totalDescription;
    private String totalPrice;
    private final String totalTitle;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepositPaymentTotalSectionItem)) {
            return false;
        }
        DepositPaymentTotalSectionItem depositPaymentTotalSectionItem = (DepositPaymentTotalSectionItem) other;
        return Intrinsics.areEqual(this.totalTitle, depositPaymentTotalSectionItem.totalTitle) && Intrinsics.areEqual(this.totalPrice, depositPaymentTotalSectionItem.totalPrice) && Intrinsics.areEqual(this.totalDescription, depositPaymentTotalSectionItem.totalDescription) && Intrinsics.areEqual(this.currencySymbol, depositPaymentTotalSectionItem.currencySymbol);
    }

    public int hashCode() {
        return (((((this.totalTitle.hashCode() * 31) + this.totalPrice.hashCode()) * 31) + this.totalDescription.hashCode()) * 31) + this.currencySymbol.hashCode();
    }

    public String toString() {
        return "DepositPaymentTotalSectionItem(totalTitle=" + this.totalTitle + ", totalPrice=" + this.totalPrice + ", totalDescription=" + this.totalDescription + ", currencySymbol=" + this.currencySymbol + ')';
    }

    public DepositPaymentTotalSectionItem(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "totalTitle");
        Intrinsics.checkNotNullParameter(str2, "totalPrice");
        Intrinsics.checkNotNullParameter(str3, "totalDescription");
        Intrinsics.checkNotNullParameter(str4, "currencySymbol");
        this.totalTitle = str;
        this.totalPrice = str2;
        this.totalDescription = str3;
        this.currencySymbol = str4;
    }

    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    public final String getTotalDescription() {
        return this.totalDescription;
    }

    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public final String getTotalTitle() {
        return this.totalTitle;
    }

    public final void setTotalPrice(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.totalPrice = str;
    }
}
