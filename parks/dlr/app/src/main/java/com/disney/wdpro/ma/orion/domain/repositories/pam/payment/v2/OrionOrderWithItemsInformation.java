package com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002*+BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003Ja\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation;", "", EADetailsManagerImpl.ORDER_ID, "", "subTotal", "", "displaySubTotal", "taxDue", "displayTaxDue", "total", "displayTotal", "items", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation$OrionOrderItem;", "<init>", "(Ljava/lang/String;FLjava/lang/String;FLjava/lang/String;FLjava/lang/String;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getSubTotal", "()F", "getDisplaySubTotal", "getTaxDue", "getDisplayTaxDue", "getTotal", "getDisplayTotal", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionOrderItem", "OrionOrderItemProduct", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionOrderWithItemsInformation {

    @NotNull
    private final String displaySubTotal;

    @NotNull
    private final String displayTaxDue;

    @NotNull
    private final String displayTotal;

    @Nullable
    private final List<OrionOrderItem> items;

    @NotNull
    private final String orderId;
    private final float subTotal;
    private final float taxDue;
    private final float total;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\\\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation$OrionOrderItem;", "", EADetailsManagerImpl.ORDER_ITEM_ID, "", "product", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation$OrionOrderItemProduct;", "productDate", "Ljava/time/LocalDate;", "totalPrice", "", "displayTotalPrice", "guests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation$OrionOrderItemProduct;Ljava/time/LocalDate;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;)V", "getOrderItemId", "()Ljava/lang/String;", "getProduct", "()Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation$OrionOrderItemProduct;", "getProductDate", "()Ljava/time/LocalDate;", "getTotalPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayTotalPrice", "getGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation$OrionOrderItemProduct;Ljava/time/LocalDate;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation$OrionOrderItem;", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionOrderItem {

        @Nullable
        private final String displayTotalPrice;

        @Nullable
        private final List<OrionGuestModel> guests;

        @Nullable
        private final String orderItemId;

        @Nullable
        private final OrionOrderItemProduct product;

        @Nullable
        private final LocalDate productDate;

        @Nullable
        private final Float totalPrice;

        public OrionOrderItem(@Nullable String str, @Nullable OrionOrderItemProduct orionOrderItemProduct, @Nullable LocalDate localDate, @Nullable Float f, @Nullable String str2, @Nullable List<OrionGuestModel> list) {
            this.orderItemId = str;
            this.product = orionOrderItemProduct;
            this.productDate = localDate;
            this.totalPrice = f;
            this.displayTotalPrice = str2;
            this.guests = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionOrderItem copy$default(OrionOrderItem orionOrderItem, String str, OrionOrderItemProduct orionOrderItemProduct, LocalDate localDate, Float f, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionOrderItem.orderItemId;
            }
            if ((i & 2) != 0) {
                orionOrderItemProduct = orionOrderItem.product;
            }
            if ((i & 4) != 0) {
                localDate = orionOrderItem.productDate;
            }
            if ((i & 8) != 0) {
                f = orionOrderItem.totalPrice;
            }
            if ((i & 16) != 0) {
                str2 = orionOrderItem.displayTotalPrice;
            }
            if ((i & 32) != 0) {
                list = orionOrderItem.guests;
            }
            String str3 = str2;
            List list2 = list;
            return orionOrderItem.copy(str, orionOrderItemProduct, localDate, f, str3, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderItemId() {
            return this.orderItemId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionOrderItemProduct getProduct() {
            return this.product;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDate getProductDate() {
            return this.productDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Float getTotalPrice() {
            return this.totalPrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDisplayTotalPrice() {
            return this.displayTotalPrice;
        }

        @Nullable
        public final List<OrionGuestModel> component6() {
            return this.guests;
        }

        @NotNull
        public final OrionOrderItem copy(@Nullable String orderItemId, @Nullable OrionOrderItemProduct product, @Nullable LocalDate productDate, @Nullable Float totalPrice, @Nullable String displayTotalPrice, @Nullable List<OrionGuestModel> guests) {
            return new OrionOrderItem(orderItemId, product, productDate, totalPrice, displayTotalPrice, guests);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionOrderItem)) {
                return false;
            }
            OrionOrderItem orionOrderItem = (OrionOrderItem) other;
            return Intrinsics.areEqual(this.orderItemId, orionOrderItem.orderItemId) && Intrinsics.areEqual(this.product, orionOrderItem.product) && Intrinsics.areEqual(this.productDate, orionOrderItem.productDate) && Intrinsics.areEqual(this.totalPrice, orionOrderItem.totalPrice) && Intrinsics.areEqual(this.displayTotalPrice, orionOrderItem.displayTotalPrice) && Intrinsics.areEqual(this.guests, orionOrderItem.guests);
        }

        @Nullable
        public final String getDisplayTotalPrice() {
            return this.displayTotalPrice;
        }

        @Nullable
        public final List<OrionGuestModel> getGuests() {
            return this.guests;
        }

        @Nullable
        public final String getOrderItemId() {
            return this.orderItemId;
        }

        @Nullable
        public final OrionOrderItemProduct getProduct() {
            return this.product;
        }

        @Nullable
        public final LocalDate getProductDate() {
            return this.productDate;
        }

        @Nullable
        public final Float getTotalPrice() {
            return this.totalPrice;
        }

        public int hashCode() {
            String str = this.orderItemId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            OrionOrderItemProduct orionOrderItemProduct = this.product;
            int iHashCode2 = (iHashCode + (orionOrderItemProduct == null ? 0 : orionOrderItemProduct.hashCode())) * 31;
            LocalDate localDate = this.productDate;
            int iHashCode3 = (iHashCode2 + (localDate == null ? 0 : localDate.hashCode())) * 31;
            Float f = this.totalPrice;
            int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
            String str2 = this.displayTotalPrice;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<OrionGuestModel> list = this.guests;
            return iHashCode5 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionOrderItem(orderItemId=" + this.orderItemId + ", product=" + this.product + ", productDate=" + this.productDate + ", totalPrice=" + this.totalPrice + ", displayTotalPrice=" + this.displayTotalPrice + ", guests=" + this.guests + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation$OrionOrderItemProduct;", "", "productId", "", "productDisplayName", "pricePer", "", "displayPricePer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getProductDisplayName", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayPricePer", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation$OrionOrderItemProduct;", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionOrderItemProduct {

        @Nullable
        private final String displayPricePer;

        @Nullable
        private final Float pricePer;

        @Nullable
        private final String productDisplayName;

        @Nullable
        private final String productId;

        public OrionOrderItemProduct(@Nullable String str, @Nullable String str2, @Nullable Float f, @Nullable String str3) {
            this.productId = str;
            this.productDisplayName = str2;
            this.pricePer = f;
            this.displayPricePer = str3;
        }

        public static /* synthetic */ OrionOrderItemProduct copy$default(OrionOrderItemProduct orionOrderItemProduct, String str, String str2, Float f, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionOrderItemProduct.productId;
            }
            if ((i & 2) != 0) {
                str2 = orionOrderItemProduct.productDisplayName;
            }
            if ((i & 4) != 0) {
                f = orionOrderItemProduct.pricePer;
            }
            if ((i & 8) != 0) {
                str3 = orionOrderItemProduct.displayPricePer;
            }
            return orionOrderItemProduct.copy(str, str2, f, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductDisplayName() {
            return this.productDisplayName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getPricePer() {
            return this.pricePer;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDisplayPricePer() {
            return this.displayPricePer;
        }

        @NotNull
        public final OrionOrderItemProduct copy(@Nullable String productId, @Nullable String productDisplayName, @Nullable Float pricePer, @Nullable String displayPricePer) {
            return new OrionOrderItemProduct(productId, productDisplayName, pricePer, displayPricePer);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionOrderItemProduct)) {
                return false;
            }
            OrionOrderItemProduct orionOrderItemProduct = (OrionOrderItemProduct) other;
            return Intrinsics.areEqual(this.productId, orionOrderItemProduct.productId) && Intrinsics.areEqual(this.productDisplayName, orionOrderItemProduct.productDisplayName) && Intrinsics.areEqual(this.pricePer, orionOrderItemProduct.pricePer) && Intrinsics.areEqual(this.displayPricePer, orionOrderItemProduct.displayPricePer);
        }

        @Nullable
        public final String getDisplayPricePer() {
            return this.displayPricePer;
        }

        @Nullable
        public final Float getPricePer() {
            return this.pricePer;
        }

        @Nullable
        public final String getProductDisplayName() {
            return this.productDisplayName;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            String str = this.productId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productDisplayName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Float f = this.pricePer;
            int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
            String str3 = this.displayPricePer;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionOrderItemProduct(productId=" + this.productId + ", productDisplayName=" + this.productDisplayName + ", pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ")";
        }
    }

    public OrionOrderWithItemsInformation(@NotNull String str, float f, @NotNull String str2, float f2, @NotNull String str3, float f3, @NotNull String str4, @Nullable List<OrionOrderItem> list) {
        Intrinsics.checkNotNullParameter(str, EADetailsManagerImpl.ORDER_ID);
        Intrinsics.checkNotNullParameter(str2, "displaySubTotal");
        Intrinsics.checkNotNullParameter(str3, "displayTaxDue");
        Intrinsics.checkNotNullParameter(str4, "displayTotal");
        this.orderId = str;
        this.subTotal = f;
        this.displaySubTotal = str2;
        this.taxDue = f2;
        this.displayTaxDue = str3;
        this.total = f3;
        this.displayTotal = str4;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionOrderWithItemsInformation copy$default(OrionOrderWithItemsInformation orionOrderWithItemsInformation, String str, float f, String str2, float f2, String str3, float f3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionOrderWithItemsInformation.orderId;
        }
        if ((i & 2) != 0) {
            f = orionOrderWithItemsInformation.subTotal;
        }
        if ((i & 4) != 0) {
            str2 = orionOrderWithItemsInformation.displaySubTotal;
        }
        if ((i & 8) != 0) {
            f2 = orionOrderWithItemsInformation.taxDue;
        }
        if ((i & 16) != 0) {
            str3 = orionOrderWithItemsInformation.displayTaxDue;
        }
        if ((i & 32) != 0) {
            f3 = orionOrderWithItemsInformation.total;
        }
        if ((i & 64) != 0) {
            str4 = orionOrderWithItemsInformation.displayTotal;
        }
        if ((i & 128) != 0) {
            list = orionOrderWithItemsInformation.items;
        }
        String str5 = str4;
        List list2 = list;
        String str6 = str3;
        float f4 = f3;
        return orionOrderWithItemsInformation.copy(str, f, str2, f2, str6, f4, str5, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTaxDue() {
        return this.taxDue;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayTaxDue() {
        return this.displayTaxDue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayTotal() {
        return this.displayTotal;
    }

    @Nullable
    public final List<OrionOrderItem> component8() {
        return this.items;
    }

    @NotNull
    public final OrionOrderWithItemsInformation copy(@NotNull String orderId, float subTotal, @NotNull String displaySubTotal, float taxDue, @NotNull String displayTaxDue, float total, @NotNull String displayTotal, @Nullable List<OrionOrderItem> items) {
        Intrinsics.checkNotNullParameter(orderId, EADetailsManagerImpl.ORDER_ID);
        Intrinsics.checkNotNullParameter(displaySubTotal, "displaySubTotal");
        Intrinsics.checkNotNullParameter(displayTaxDue, "displayTaxDue");
        Intrinsics.checkNotNullParameter(displayTotal, "displayTotal");
        return new OrionOrderWithItemsInformation(orderId, subTotal, displaySubTotal, taxDue, displayTaxDue, total, displayTotal, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionOrderWithItemsInformation)) {
            return false;
        }
        OrionOrderWithItemsInformation orionOrderWithItemsInformation = (OrionOrderWithItemsInformation) other;
        return Intrinsics.areEqual(this.orderId, orionOrderWithItemsInformation.orderId) && Float.compare(this.subTotal, orionOrderWithItemsInformation.subTotal) == 0 && Intrinsics.areEqual(this.displaySubTotal, orionOrderWithItemsInformation.displaySubTotal) && Float.compare(this.taxDue, orionOrderWithItemsInformation.taxDue) == 0 && Intrinsics.areEqual(this.displayTaxDue, orionOrderWithItemsInformation.displayTaxDue) && Float.compare(this.total, orionOrderWithItemsInformation.total) == 0 && Intrinsics.areEqual(this.displayTotal, orionOrderWithItemsInformation.displayTotal) && Intrinsics.areEqual(this.items, orionOrderWithItemsInformation.items);
    }

    @NotNull
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    @NotNull
    public final String getDisplayTaxDue() {
        return this.displayTaxDue;
    }

    @NotNull
    public final String getDisplayTotal() {
        return this.displayTotal;
    }

    @Nullable
    public final List<OrionOrderItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public final float getSubTotal() {
        return this.subTotal;
    }

    public final float getTaxDue() {
        return this.taxDue;
    }

    public final float getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.orderId.hashCode() * 31) + Float.hashCode(this.subTotal)) * 31) + this.displaySubTotal.hashCode()) * 31) + Float.hashCode(this.taxDue)) * 31) + this.displayTaxDue.hashCode()) * 31) + Float.hashCode(this.total)) * 31) + this.displayTotal.hashCode()) * 31;
        List<OrionOrderItem> list = this.items;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionOrderWithItemsInformation(orderId=" + this.orderId + ", subTotal=" + this.subTotal + ", displaySubTotal=" + this.displaySubTotal + ", taxDue=" + this.taxDue + ", displayTaxDue=" + this.displayTaxDue + ", total=" + this.total + ", displayTotal=" + this.displayTotal + ", items=" + this.items + ")";
    }
}
