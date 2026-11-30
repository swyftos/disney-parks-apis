package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007HÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006#"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/CheckoutCartRequest;", "", "appSessionId", "", "orderId", "facilityId", "items", "", "Lcom/disney/wdpro/sag/data/service/model/CartItem;", "appetizeSignedCart", "paymentTypes", "Lcom/disney/wdpro/sag/data/service/model/PaymentType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getAppSessionId", "()Ljava/lang/String;", "getOrderId", "getFacilityId", "getItems", "()Ljava/util/List;", "getAppetizeSignedCart", "getPaymentTypes", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CheckoutCartRequest {
    public static final int $stable = 8;

    @NotNull
    private final String appSessionId;

    @NotNull
    private final String appetizeSignedCart;

    @NotNull
    private final String facilityId;

    @NotNull
    private final List<CartItem> items;

    @NotNull
    private final String orderId;

    @Nullable
    private final List<PaymentType> paymentTypes;

    public CheckoutCartRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<CartItem> list, @NotNull String str4, @Nullable List<PaymentType> list2) {
        Intrinsics.checkNotNullParameter(str, "appSessionId");
        Intrinsics.checkNotNullParameter(str2, "orderId");
        Intrinsics.checkNotNullParameter(str3, "facilityId");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(str4, "appetizeSignedCart");
        this.appSessionId = str;
        this.orderId = str2;
        this.facilityId = str3;
        this.items = list;
        this.appetizeSignedCart = str4;
        this.paymentTypes = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutCartRequest copy$default(CheckoutCartRequest checkoutCartRequest, String str, String str2, String str3, List list, String str4, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkoutCartRequest.appSessionId;
        }
        if ((i & 2) != 0) {
            str2 = checkoutCartRequest.orderId;
        }
        if ((i & 4) != 0) {
            str3 = checkoutCartRequest.facilityId;
        }
        if ((i & 8) != 0) {
            list = checkoutCartRequest.items;
        }
        if ((i & 16) != 0) {
            str4 = checkoutCartRequest.appetizeSignedCart;
        }
        if ((i & 32) != 0) {
            list2 = checkoutCartRequest.paymentTypes;
        }
        String str5 = str4;
        List list3 = list2;
        return checkoutCartRequest.copy(str, str2, str3, list, str5, list3);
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
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final List<CartItem> component4() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAppetizeSignedCart() {
        return this.appetizeSignedCart;
    }

    @Nullable
    public final List<PaymentType> component6() {
        return this.paymentTypes;
    }

    @NotNull
    public final CheckoutCartRequest copy(@NotNull String appSessionId, @NotNull String orderId, @NotNull String facilityId, @NotNull List<CartItem> items, @NotNull String appetizeSignedCart, @Nullable List<PaymentType> paymentTypes) {
        Intrinsics.checkNotNullParameter(appSessionId, "appSessionId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(appetizeSignedCart, "appetizeSignedCart");
        return new CheckoutCartRequest(appSessionId, orderId, facilityId, items, appetizeSignedCart, paymentTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutCartRequest)) {
            return false;
        }
        CheckoutCartRequest checkoutCartRequest = (CheckoutCartRequest) other;
        return Intrinsics.areEqual(this.appSessionId, checkoutCartRequest.appSessionId) && Intrinsics.areEqual(this.orderId, checkoutCartRequest.orderId) && Intrinsics.areEqual(this.facilityId, checkoutCartRequest.facilityId) && Intrinsics.areEqual(this.items, checkoutCartRequest.items) && Intrinsics.areEqual(this.appetizeSignedCart, checkoutCartRequest.appetizeSignedCart) && Intrinsics.areEqual(this.paymentTypes, checkoutCartRequest.paymentTypes);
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
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final List<CartItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final List<PaymentType> getPaymentTypes() {
        return this.paymentTypes;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.appSessionId.hashCode() * 31) + this.orderId.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.items.hashCode()) * 31) + this.appetizeSignedCart.hashCode()) * 31;
        List<PaymentType> list = this.paymentTypes;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "CheckoutCartRequest(appSessionId=" + this.appSessionId + ", orderId=" + this.orderId + ", facilityId=" + this.facilityId + ", items=" + this.items + ", appetizeSignedCart=" + this.appetizeSignedCart + ", paymentTypes=" + this.paymentTypes + ")";
    }
}
