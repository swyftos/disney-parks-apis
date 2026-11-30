package qr;

import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0097\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lqr/a;", "", "Lqr/b;", "checkoutDetails", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "balance", "screenTitle", "<init>", "(Lqr/b;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lqr/b;", "b", "()Lqr/b;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "c", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "Ljava/lang/String;", "a", "d", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CheckOutDetailsData {
    private final String balance;
    private final CheckoutDetails checkoutDetails;
    private final ResortItem resortItem;
    private final String screenTitle;

    public CheckOutDetailsData(CheckoutDetails checkoutDetails, ResortItem resortItem, String str, String str2) {
        Intrinsics.checkNotNullParameter(checkoutDetails, "checkoutDetails");
        this.checkoutDetails = checkoutDetails;
        this.resortItem = resortItem;
        this.balance = str;
        this.screenTitle = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public CheckoutDetails getCheckoutDetails() {
        return this.checkoutDetails;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public ResortItem getResortItem() {
        return this.resortItem;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getScreenTitle() {
        return this.screenTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckOutDetailsData)) {
            return false;
        }
        CheckOutDetailsData checkOutDetailsData = (CheckOutDetailsData) other;
        return Intrinsics.areEqual(getCheckoutDetails(), checkOutDetailsData.getCheckoutDetails()) && Intrinsics.areEqual(getResortItem(), checkOutDetailsData.getResortItem()) && Intrinsics.areEqual(getBalance(), checkOutDetailsData.getBalance()) && Intrinsics.areEqual(getScreenTitle(), checkOutDetailsData.getScreenTitle());
    }

    public int hashCode() {
        return (((((getCheckoutDetails().hashCode() * 31) + (getResortItem() == null ? 0 : getResortItem().hashCode())) * 31) + (getBalance() == null ? 0 : getBalance().hashCode())) * 31) + (getScreenTitle() != null ? getScreenTitle().hashCode() : 0);
    }

    public String toString() {
        return "CheckOutDetailsData(checkoutDetails=" + getCheckoutDetails() + ", resortItem=" + getResortItem() + ", balance=" + getBalance() + ", screenTitle=" + getScreenTitle() + ")";
    }
}
