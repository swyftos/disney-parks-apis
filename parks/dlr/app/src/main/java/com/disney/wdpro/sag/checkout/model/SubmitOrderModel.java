package com.disney.wdpro.sag.checkout.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003JI\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/SubmitOrderModel;", "", "appSessionId", "", "orderId", "cartItemsWithDiscounts", "", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "appetizeSignedCart", "paymentTypes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getAppSessionId", "()Ljava/lang/String;", "getOrderId", "getCartItemsWithDiscounts", "()Ljava/util/List;", "getAppetizeSignedCart", "getPaymentTypes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SubmitOrderModel {
    public static final int $stable = 8;

    @NotNull
    private final String appSessionId;

    @NotNull
    private final String appetizeSignedCart;

    @NotNull
    private final List<CartItemWithDiscounts> cartItemsWithDiscounts;

    @NotNull
    private final String orderId;

    @Nullable
    private final List<String> paymentTypes;

    public SubmitOrderModel(@NotNull String str, @NotNull String str2, @NotNull List<CartItemWithDiscounts> list, @NotNull String str3, @Nullable List<String> list2) {
        Intrinsics.checkNotNullParameter(str, "appSessionId");
        Intrinsics.checkNotNullParameter(str2, "orderId");
        Intrinsics.checkNotNullParameter(list, "cartItemsWithDiscounts");
        Intrinsics.checkNotNullParameter(str3, "appetizeSignedCart");
        this.appSessionId = str;
        this.orderId = str2;
        this.cartItemsWithDiscounts = list;
        this.appetizeSignedCart = str3;
        this.paymentTypes = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubmitOrderModel copy$default(SubmitOrderModel submitOrderModel, String str, String str2, List list, String str3, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = submitOrderModel.appSessionId;
        }
        if ((i & 2) != 0) {
            str2 = submitOrderModel.orderId;
        }
        if ((i & 4) != 0) {
            list = submitOrderModel.cartItemsWithDiscounts;
        }
        if ((i & 8) != 0) {
            str3 = submitOrderModel.appetizeSignedCart;
        }
        if ((i & 16) != 0) {
            list2 = submitOrderModel.paymentTypes;
        }
        List list3 = list2;
        List list4 = list;
        return submitOrderModel.copy(str, str2, list4, str3, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final List<CartItemWithDiscounts> component3() {
        return this.cartItemsWithDiscounts;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppetizeSignedCart() {
        return this.appetizeSignedCart;
    }

    @Nullable
    public final List<String> component5() {
        return this.paymentTypes;
    }

    @NotNull
    public final SubmitOrderModel copy(@NotNull String appSessionId, @NotNull String orderId, @NotNull List<CartItemWithDiscounts> cartItemsWithDiscounts, @NotNull String appetizeSignedCart, @Nullable List<String> paymentTypes) {
        Intrinsics.checkNotNullParameter(appSessionId, "appSessionId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(cartItemsWithDiscounts, "cartItemsWithDiscounts");
        Intrinsics.checkNotNullParameter(appetizeSignedCart, "appetizeSignedCart");
        return new SubmitOrderModel(appSessionId, orderId, cartItemsWithDiscounts, appetizeSignedCart, paymentTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitOrderModel)) {
            return false;
        }
        SubmitOrderModel submitOrderModel = (SubmitOrderModel) other;
        return Intrinsics.areEqual(this.appSessionId, submitOrderModel.appSessionId) && Intrinsics.areEqual(this.orderId, submitOrderModel.orderId) && Intrinsics.areEqual(this.cartItemsWithDiscounts, submitOrderModel.cartItemsWithDiscounts) && Intrinsics.areEqual(this.appetizeSignedCart, submitOrderModel.appetizeSignedCart) && Intrinsics.areEqual(this.paymentTypes, submitOrderModel.paymentTypes);
    }

    @NotNull
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @NotNull
    public final String getAppetizeSignedCart() {
        return this.appetizeSignedCart;
    }

    @NotNull
    public final List<CartItemWithDiscounts> getCartItemsWithDiscounts() {
        return this.cartItemsWithDiscounts;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final List<String> getPaymentTypes() {
        return this.paymentTypes;
    }

    public int hashCode() {
        int iHashCode = ((((((this.appSessionId.hashCode() * 31) + this.orderId.hashCode()) * 31) + this.cartItemsWithDiscounts.hashCode()) * 31) + this.appetizeSignedCart.hashCode()) * 31;
        List<String> list = this.paymentTypes;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "SubmitOrderModel(appSessionId=" + this.appSessionId + ", orderId=" + this.orderId + ", cartItemsWithDiscounts=" + this.cartItemsWithDiscounts + ", appetizeSignedCart=" + this.appetizeSignedCart + ", paymentTypes=" + this.paymentTypes + ")";
    }
}
