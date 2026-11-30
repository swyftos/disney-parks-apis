package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/CheckoutResponse;", "", ScanAndGoApiPathConstants.PATH_CART, "Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "confirmationId", "", "paymentMethods", "", "Lcom/disney/wdpro/sag/data/service/model/PaymentMethodResponse;", "<init>", "(Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;Ljava/lang/String;Ljava/util/List;)V", "getCart", "()Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "getConfirmationId", "()Ljava/lang/String;", "getPaymentMethods", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CheckoutResponse {
    public static final int $stable = 8;

    @NotNull
    private final SignedCartResponse cart;

    @NotNull
    private final String confirmationId;

    @NotNull
    private final List<PaymentMethodResponse> paymentMethods;

    public CheckoutResponse(@NotNull SignedCartResponse signedCartResponse, @NotNull String str, @NotNull List<PaymentMethodResponse> list) {
        Intrinsics.checkNotNullParameter(signedCartResponse, ScanAndGoApiPathConstants.PATH_CART);
        Intrinsics.checkNotNullParameter(str, "confirmationId");
        Intrinsics.checkNotNullParameter(list, "paymentMethods");
        this.cart = signedCartResponse;
        this.confirmationId = str;
        this.paymentMethods = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutResponse copy$default(CheckoutResponse checkoutResponse, SignedCartResponse signedCartResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            signedCartResponse = checkoutResponse.cart;
        }
        if ((i & 2) != 0) {
            str = checkoutResponse.confirmationId;
        }
        if ((i & 4) != 0) {
            list = checkoutResponse.paymentMethods;
        }
        return checkoutResponse.copy(signedCartResponse, str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SignedCartResponse getCart() {
        return this.cart;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmationId() {
        return this.confirmationId;
    }

    @NotNull
    public final List<PaymentMethodResponse> component3() {
        return this.paymentMethods;
    }

    @NotNull
    public final CheckoutResponse copy(@NotNull SignedCartResponse cart, @NotNull String confirmationId, @NotNull List<PaymentMethodResponse> paymentMethods) {
        Intrinsics.checkNotNullParameter(cart, ScanAndGoApiPathConstants.PATH_CART);
        Intrinsics.checkNotNullParameter(confirmationId, "confirmationId");
        Intrinsics.checkNotNullParameter(paymentMethods, "paymentMethods");
        return new CheckoutResponse(cart, confirmationId, paymentMethods);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutResponse)) {
            return false;
        }
        CheckoutResponse checkoutResponse = (CheckoutResponse) other;
        return Intrinsics.areEqual(this.cart, checkoutResponse.cart) && Intrinsics.areEqual(this.confirmationId, checkoutResponse.confirmationId) && Intrinsics.areEqual(this.paymentMethods, checkoutResponse.paymentMethods);
    }

    @NotNull
    public final SignedCartResponse getCart() {
        return this.cart;
    }

    @NotNull
    public final String getConfirmationId() {
        return this.confirmationId;
    }

    @NotNull
    public final List<PaymentMethodResponse> getPaymentMethods() {
        return this.paymentMethods;
    }

    public int hashCode() {
        return (((this.cart.hashCode() * 31) + this.confirmationId.hashCode()) * 31) + this.paymentMethods.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutResponse(cart=" + this.cart + ", confirmationId=" + this.confirmationId + ", paymentMethods=" + this.paymentMethods + ")";
    }
}
