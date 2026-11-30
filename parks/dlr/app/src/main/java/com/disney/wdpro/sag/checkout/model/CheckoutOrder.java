package com.disney.wdpro.sag.checkout.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.model.PaymentMethod;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/CheckoutOrder;", "", "confirmationId", "", "signedCart", "Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "paymentMethods", "", "Lcom/disney/wdpro/sag/data/model/PaymentMethod;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/sag/checkout/model/SignedCart;Ljava/util/List;)V", "getConfirmationId", "()Ljava/lang/String;", "getSignedCart", "()Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "getPaymentMethods", "()Ljava/util/List;", "setPaymentMethods", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CheckoutOrder {
    public static final int $stable = 8;

    @NotNull
    private final String confirmationId;

    @NotNull
    private List<PaymentMethod> paymentMethods;

    @NotNull
    private final SignedCart signedCart;

    public CheckoutOrder(@NotNull String str, @NotNull SignedCart signedCart, @NotNull List<PaymentMethod> list) {
        Intrinsics.checkNotNullParameter(str, "confirmationId");
        Intrinsics.checkNotNullParameter(signedCart, "signedCart");
        Intrinsics.checkNotNullParameter(list, "paymentMethods");
        this.confirmationId = str;
        this.signedCart = signedCart;
        this.paymentMethods = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutOrder copy$default(CheckoutOrder checkoutOrder, String str, SignedCart signedCart, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkoutOrder.confirmationId;
        }
        if ((i & 2) != 0) {
            signedCart = checkoutOrder.signedCart;
        }
        if ((i & 4) != 0) {
            list = checkoutOrder.paymentMethods;
        }
        return checkoutOrder.copy(str, signedCart, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfirmationId() {
        return this.confirmationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SignedCart getSignedCart() {
        return this.signedCart;
    }

    @NotNull
    public final List<PaymentMethod> component3() {
        return this.paymentMethods;
    }

    @NotNull
    public final CheckoutOrder copy(@NotNull String confirmationId, @NotNull SignedCart signedCart, @NotNull List<PaymentMethod> paymentMethods) {
        Intrinsics.checkNotNullParameter(confirmationId, "confirmationId");
        Intrinsics.checkNotNullParameter(signedCart, "signedCart");
        Intrinsics.checkNotNullParameter(paymentMethods, "paymentMethods");
        return new CheckoutOrder(confirmationId, signedCart, paymentMethods);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutOrder)) {
            return false;
        }
        CheckoutOrder checkoutOrder = (CheckoutOrder) other;
        return Intrinsics.areEqual(this.confirmationId, checkoutOrder.confirmationId) && Intrinsics.areEqual(this.signedCart, checkoutOrder.signedCart) && Intrinsics.areEqual(this.paymentMethods, checkoutOrder.paymentMethods);
    }

    @NotNull
    public final String getConfirmationId() {
        return this.confirmationId;
    }

    @NotNull
    public final List<PaymentMethod> getPaymentMethods() {
        return this.paymentMethods;
    }

    @NotNull
    public final SignedCart getSignedCart() {
        return this.signedCart;
    }

    public int hashCode() {
        return (((this.confirmationId.hashCode() * 31) + this.signedCart.hashCode()) * 31) + this.paymentMethods.hashCode();
    }

    public final void setPaymentMethods(@NotNull List<PaymentMethod> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.paymentMethods = list;
    }

    @NotNull
    public String toString() {
        return "CheckoutOrder(confirmationId=" + this.confirmationId + ", signedCart=" + this.signedCart + ", paymentMethods=" + this.paymentMethods + ")";
    }
}
