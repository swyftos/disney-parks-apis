package com.disney.wdpro.eservices_ui.commons.data.dto;

import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;", "", "checkoutDetails", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "balance", "", "screenTitle", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "getCheckoutDetails", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "getBalance", "()Ljava/lang/String;", "getScreenTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CheckOutDetailsData {

    @Nullable
    private final String balance;

    @NotNull
    private final CheckoutDetails checkoutDetails;

    @Nullable
    private final ResortItem resortItem;

    @Nullable
    private final String screenTitle;

    public CheckOutDetailsData(@NotNull CheckoutDetails checkoutDetails, @Nullable ResortItem resortItem, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(checkoutDetails, "checkoutDetails");
        this.checkoutDetails = checkoutDetails;
        this.resortItem = resortItem;
        this.balance = str;
        this.screenTitle = str2;
    }

    public static /* synthetic */ CheckOutDetailsData copy$default(CheckOutDetailsData checkOutDetailsData, CheckoutDetails checkoutDetails, ResortItem resortItem, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            checkoutDetails = checkOutDetailsData.getCheckoutDetails();
        }
        if ((i & 2) != 0) {
            resortItem = checkOutDetailsData.getResortItem();
        }
        if ((i & 4) != 0) {
            str = checkOutDetailsData.getBalance();
        }
        if ((i & 8) != 0) {
            str2 = checkOutDetailsData.getScreenTitle();
        }
        return checkOutDetailsData.copy(checkoutDetails, resortItem, str, str2);
    }

    @NotNull
    public final CheckoutDetails component1() {
        return getCheckoutDetails();
    }

    @Nullable
    public final ResortItem component2() {
        return getResortItem();
    }

    @Nullable
    public final String component3() {
        return getBalance();
    }

    @Nullable
    public final String component4() {
        return getScreenTitle();
    }

    @NotNull
    public final CheckOutDetailsData copy(@NotNull CheckoutDetails checkoutDetails, @Nullable ResortItem resortItem, @Nullable String balance, @Nullable String screenTitle) {
        Intrinsics.checkNotNullParameter(checkoutDetails, "checkoutDetails");
        return new CheckOutDetailsData(checkoutDetails, resortItem, balance, screenTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckOutDetailsData)) {
            return false;
        }
        CheckOutDetailsData checkOutDetailsData = (CheckOutDetailsData) other;
        return Intrinsics.areEqual(getCheckoutDetails(), checkOutDetailsData.getCheckoutDetails()) && Intrinsics.areEqual(getResortItem(), checkOutDetailsData.getResortItem()) && Intrinsics.areEqual(getBalance(), checkOutDetailsData.getBalance()) && Intrinsics.areEqual(getScreenTitle(), checkOutDetailsData.getScreenTitle());
    }

    @Nullable
    public String getBalance() {
        return this.balance;
    }

    @NotNull
    public CheckoutDetails getCheckoutDetails() {
        return this.checkoutDetails;
    }

    @Nullable
    public ResortItem getResortItem() {
        return this.resortItem;
    }

    @Nullable
    public String getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return (((((getCheckoutDetails().hashCode() * 31) + (getResortItem() == null ? 0 : getResortItem().hashCode())) * 31) + (getBalance() == null ? 0 : getBalance().hashCode())) * 31) + (getScreenTitle() != null ? getScreenTitle().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckOutDetailsData(checkoutDetails=" + getCheckoutDetails() + ", resortItem=" + getResortItem() + ", balance=" + getBalance() + ", screenTitle=" + getScreenTitle() + ")";
    }
}
