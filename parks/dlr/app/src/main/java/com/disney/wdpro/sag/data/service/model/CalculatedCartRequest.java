package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.payment.model.ProductDetailInfo;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003J]\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/CalculatedCartRequest;", "", "orderId", "", "facilityId", "items", "", "Lcom/disney/wdpro/sag/data/service/model/CartItem;", "guestMetadata", "Lcom/google/gson/JsonObject;", "paymentTypes", "Lcom/disney/wdpro/sag/data/service/model/PaymentType;", "productType", "paymentMethodsCoverFullBalance", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/google/gson/JsonObject;Ljava/util/List;Ljava/lang/String;Z)V", "getOrderId", "()Ljava/lang/String;", "getFacilityId", "getItems", "()Ljava/util/List;", "getGuestMetadata", "()Lcom/google/gson/JsonObject;", "getPaymentTypes", "getProductType", "getPaymentMethodsCoverFullBalance", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CalculatedCartRequest {
    public static final int $stable = 8;

    @NotNull
    private final String facilityId;

    @NotNull
    private final JsonObject guestMetadata;

    @NotNull
    private final List<CartItem> items;

    @NotNull
    private final String orderId;
    private final boolean paymentMethodsCoverFullBalance;

    @Nullable
    private final List<PaymentType> paymentTypes;

    @NotNull
    private final String productType;

    public CalculatedCartRequest(@NotNull String str, @NotNull String str2, @NotNull List<CartItem> list, @NotNull JsonObject jsonObject, @Nullable List<PaymentType> list2, @NotNull String str3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "facilityId");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(jsonObject, "guestMetadata");
        Intrinsics.checkNotNullParameter(str3, "productType");
        this.orderId = str;
        this.facilityId = str2;
        this.items = list;
        this.guestMetadata = jsonObject;
        this.paymentTypes = list2;
        this.productType = str3;
        this.paymentMethodsCoverFullBalance = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalculatedCartRequest copy$default(CalculatedCartRequest calculatedCartRequest, String str, String str2, List list, JsonObject jsonObject, List list2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = calculatedCartRequest.orderId;
        }
        if ((i & 2) != 0) {
            str2 = calculatedCartRequest.facilityId;
        }
        if ((i & 4) != 0) {
            list = calculatedCartRequest.items;
        }
        if ((i & 8) != 0) {
            jsonObject = calculatedCartRequest.guestMetadata;
        }
        if ((i & 16) != 0) {
            list2 = calculatedCartRequest.paymentTypes;
        }
        if ((i & 32) != 0) {
            str3 = calculatedCartRequest.productType;
        }
        if ((i & 64) != 0) {
            z = calculatedCartRequest.paymentMethodsCoverFullBalance;
        }
        String str4 = str3;
        boolean z2 = z;
        List list3 = list2;
        List list4 = list;
        return calculatedCartRequest.copy(str, str2, list4, jsonObject, list3, str4, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final List<CartItem> component3() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonObject getGuestMetadata() {
        return this.guestMetadata;
    }

    @Nullable
    public final List<PaymentType> component5() {
        return this.paymentTypes;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPaymentMethodsCoverFullBalance() {
        return this.paymentMethodsCoverFullBalance;
    }

    @NotNull
    public final CalculatedCartRequest copy(@NotNull String orderId, @NotNull String facilityId, @NotNull List<CartItem> items, @NotNull JsonObject guestMetadata, @Nullable List<PaymentType> paymentTypes, @NotNull String productType, boolean paymentMethodsCoverFullBalance) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(guestMetadata, "guestMetadata");
        Intrinsics.checkNotNullParameter(productType, "productType");
        return new CalculatedCartRequest(orderId, facilityId, items, guestMetadata, paymentTypes, productType, paymentMethodsCoverFullBalance);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculatedCartRequest)) {
            return false;
        }
        CalculatedCartRequest calculatedCartRequest = (CalculatedCartRequest) other;
        return Intrinsics.areEqual(this.orderId, calculatedCartRequest.orderId) && Intrinsics.areEqual(this.facilityId, calculatedCartRequest.facilityId) && Intrinsics.areEqual(this.items, calculatedCartRequest.items) && Intrinsics.areEqual(this.guestMetadata, calculatedCartRequest.guestMetadata) && Intrinsics.areEqual(this.paymentTypes, calculatedCartRequest.paymentTypes) && Intrinsics.areEqual(this.productType, calculatedCartRequest.productType) && this.paymentMethodsCoverFullBalance == calculatedCartRequest.paymentMethodsCoverFullBalance;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final JsonObject getGuestMetadata() {
        return this.guestMetadata;
    }

    @NotNull
    public final List<CartItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public final boolean getPaymentMethodsCoverFullBalance() {
        return this.paymentMethodsCoverFullBalance;
    }

    @Nullable
    public final List<PaymentType> getPaymentTypes() {
        return this.paymentTypes;
    }

    @NotNull
    public final String getProductType() {
        return this.productType;
    }

    public int hashCode() {
        int iHashCode = ((((((this.orderId.hashCode() * 31) + this.facilityId.hashCode()) * 31) + this.items.hashCode()) * 31) + this.guestMetadata.hashCode()) * 31;
        List<PaymentType> list = this.paymentTypes;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.productType.hashCode()) * 31) + Boolean.hashCode(this.paymentMethodsCoverFullBalance);
    }

    @NotNull
    public String toString() {
        return "CalculatedCartRequest(orderId=" + this.orderId + ", facilityId=" + this.facilityId + ", items=" + this.items + ", guestMetadata=" + this.guestMetadata + ", paymentTypes=" + this.paymentTypes + ", productType=" + this.productType + ", paymentMethodsCoverFullBalance=" + this.paymentMethodsCoverFullBalance + ")";
    }

    public /* synthetic */ CalculatedCartRequest(String str, String str2, List list, JsonObject jsonObject, List list2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, jsonObject, list2, (i & 32) != 0 ? ProductDetailInfo.PRODUCT_TYPE_VALUE : str3, z);
    }
}
