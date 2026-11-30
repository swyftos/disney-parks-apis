package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010&Jª\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b\u0013\u0010&\"\u0004\b'\u0010(¨\u0006<"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreationData;", C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_ORDER_ID, C4Constants.LogDomain.DEFAULT, "priceSummary", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreatePriceSummary;", "availableItems", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemData;", "unavailableItems", "updatedItems", "pricesCalculateResult", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "inapplicableVouchers", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreatePriceVoucher;", "applicableVouchers", "applicableCard", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "inapplicableCard", "isOrderUpdateNeeded", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreatePriceSummary;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Ljava/lang/Boolean;)V", "getOrderId", "()Ljava/lang/String;", "getPriceSummary", "()Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreatePriceSummary;", "getAvailableItems", "()Ljava/util/List;", "getUnavailableItems", "getUpdatedItems", "getPricesCalculateResult", "()Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "getInapplicableVouchers", "getApplicableVouchers", "getApplicableCard", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "getInapplicableCard", "()Ljava/lang/Boolean;", "setOrderUpdateNeeded", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreatePriceSummary;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Ljava/lang/Boolean;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreationData;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderCreationData {
    public static final int $stable = 8;
    private final CardResponse applicableCard;
    private final List<OrderCreatePriceVoucher> applicableVouchers;
    private final List<OrderCreateProductItemData> availableItems;
    private final CardResponse inapplicableCard;
    private final List<OrderCreatePriceVoucher> inapplicableVouchers;
    private Boolean isOrderUpdateNeeded;
    private final String orderId;
    private final OrderCreatePriceSummary priceSummary;
    private final PricesCalculateData pricesCalculateResult;
    private final List<OrderCreateProductItemData> unavailableItems;
    private final List<OrderCreateProductItemData> updatedItems;

    public OrderCreationData(String str, OrderCreatePriceSummary orderCreatePriceSummary, List<OrderCreateProductItemData> list, List<OrderCreateProductItemData> list2, List<OrderCreateProductItemData> list3, PricesCalculateData pricesCalculateData, List<OrderCreatePriceVoucher> list4, List<OrderCreatePriceVoucher> list5, CardResponse cardResponse, CardResponse cardResponse2, Boolean bool) {
        Intrinsics.checkNotNullParameter(list, "availableItems");
        Intrinsics.checkNotNullParameter(list2, "unavailableItems");
        Intrinsics.checkNotNullParameter(list3, "updatedItems");
        this.orderId = str;
        this.priceSummary = orderCreatePriceSummary;
        this.availableItems = list;
        this.unavailableItems = list2;
        this.updatedItems = list3;
        this.pricesCalculateResult = pricesCalculateData;
        this.inapplicableVouchers = list4;
        this.applicableVouchers = list5;
        this.applicableCard = cardResponse;
        this.inapplicableCard = cardResponse2;
        this.isOrderUpdateNeeded = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderCreationData copy$default(OrderCreationData orderCreationData, String str, OrderCreatePriceSummary orderCreatePriceSummary, List list, List list2, List list3, PricesCalculateData pricesCalculateData, List list4, List list5, CardResponse cardResponse, CardResponse cardResponse2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderCreationData.orderId;
        }
        if ((i & 2) != 0) {
            orderCreatePriceSummary = orderCreationData.priceSummary;
        }
        if ((i & 4) != 0) {
            list = orderCreationData.availableItems;
        }
        if ((i & 8) != 0) {
            list2 = orderCreationData.unavailableItems;
        }
        if ((i & 16) != 0) {
            list3 = orderCreationData.updatedItems;
        }
        if ((i & 32) != 0) {
            pricesCalculateData = orderCreationData.pricesCalculateResult;
        }
        if ((i & 64) != 0) {
            list4 = orderCreationData.inapplicableVouchers;
        }
        if ((i & 128) != 0) {
            list5 = orderCreationData.applicableVouchers;
        }
        if ((i & 256) != 0) {
            cardResponse = orderCreationData.applicableCard;
        }
        if ((i & 512) != 0) {
            cardResponse2 = orderCreationData.inapplicableCard;
        }
        if ((i & 1024) != 0) {
            bool = orderCreationData.isOrderUpdateNeeded;
        }
        CardResponse cardResponse3 = cardResponse2;
        Boolean bool2 = bool;
        List list6 = list5;
        CardResponse cardResponse4 = cardResponse;
        PricesCalculateData pricesCalculateData2 = pricesCalculateData;
        List list7 = list4;
        List list8 = list3;
        List list9 = list;
        return orderCreationData.copy(str, orderCreatePriceSummary, list9, list2, list8, pricesCalculateData2, list7, list6, cardResponse4, cardResponse3, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CardResponse getInapplicableCard() {
        return this.inapplicableCard;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsOrderUpdateNeeded() {
        return this.isOrderUpdateNeeded;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderCreatePriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    public final List<OrderCreateProductItemData> component3() {
        return this.availableItems;
    }

    public final List<OrderCreateProductItemData> component4() {
        return this.unavailableItems;
    }

    public final List<OrderCreateProductItemData> component5() {
        return this.updatedItems;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PricesCalculateData getPricesCalculateResult() {
        return this.pricesCalculateResult;
    }

    public final List<OrderCreatePriceVoucher> component7() {
        return this.inapplicableVouchers;
    }

    public final List<OrderCreatePriceVoucher> component8() {
        return this.applicableVouchers;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CardResponse getApplicableCard() {
        return this.applicableCard;
    }

    public final OrderCreationData copy(String orderId, OrderCreatePriceSummary priceSummary, List<OrderCreateProductItemData> availableItems, List<OrderCreateProductItemData> unavailableItems, List<OrderCreateProductItemData> updatedItems, PricesCalculateData pricesCalculateResult, List<OrderCreatePriceVoucher> inapplicableVouchers, List<OrderCreatePriceVoucher> applicableVouchers, CardResponse applicableCard, CardResponse inapplicableCard, Boolean isOrderUpdateNeeded) {
        Intrinsics.checkNotNullParameter(availableItems, "availableItems");
        Intrinsics.checkNotNullParameter(unavailableItems, "unavailableItems");
        Intrinsics.checkNotNullParameter(updatedItems, "updatedItems");
        return new OrderCreationData(orderId, priceSummary, availableItems, unavailableItems, updatedItems, pricesCalculateResult, inapplicableVouchers, applicableVouchers, applicableCard, inapplicableCard, isOrderUpdateNeeded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderCreationData)) {
            return false;
        }
        OrderCreationData orderCreationData = (OrderCreationData) other;
        return Intrinsics.areEqual(this.orderId, orderCreationData.orderId) && Intrinsics.areEqual(this.priceSummary, orderCreationData.priceSummary) && Intrinsics.areEqual(this.availableItems, orderCreationData.availableItems) && Intrinsics.areEqual(this.unavailableItems, orderCreationData.unavailableItems) && Intrinsics.areEqual(this.updatedItems, orderCreationData.updatedItems) && Intrinsics.areEqual(this.pricesCalculateResult, orderCreationData.pricesCalculateResult) && Intrinsics.areEqual(this.inapplicableVouchers, orderCreationData.inapplicableVouchers) && Intrinsics.areEqual(this.applicableVouchers, orderCreationData.applicableVouchers) && Intrinsics.areEqual(this.applicableCard, orderCreationData.applicableCard) && Intrinsics.areEqual(this.inapplicableCard, orderCreationData.inapplicableCard) && Intrinsics.areEqual(this.isOrderUpdateNeeded, orderCreationData.isOrderUpdateNeeded);
    }

    public final CardResponse getApplicableCard() {
        return this.applicableCard;
    }

    public final List<OrderCreatePriceVoucher> getApplicableVouchers() {
        return this.applicableVouchers;
    }

    public final List<OrderCreateProductItemData> getAvailableItems() {
        return this.availableItems;
    }

    public final CardResponse getInapplicableCard() {
        return this.inapplicableCard;
    }

    public final List<OrderCreatePriceVoucher> getInapplicableVouchers() {
        return this.inapplicableVouchers;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final OrderCreatePriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    public final PricesCalculateData getPricesCalculateResult() {
        return this.pricesCalculateResult;
    }

    public final List<OrderCreateProductItemData> getUnavailableItems() {
        return this.unavailableItems;
    }

    public final List<OrderCreateProductItemData> getUpdatedItems() {
        return this.updatedItems;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        OrderCreatePriceSummary orderCreatePriceSummary = this.priceSummary;
        int iHashCode2 = (((((((iHashCode + (orderCreatePriceSummary == null ? 0 : orderCreatePriceSummary.hashCode())) * 31) + this.availableItems.hashCode()) * 31) + this.unavailableItems.hashCode()) * 31) + this.updatedItems.hashCode()) * 31;
        PricesCalculateData pricesCalculateData = this.pricesCalculateResult;
        int iHashCode3 = (iHashCode2 + (pricesCalculateData == null ? 0 : pricesCalculateData.hashCode())) * 31;
        List<OrderCreatePriceVoucher> list = this.inapplicableVouchers;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<OrderCreatePriceVoucher> list2 = this.applicableVouchers;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CardResponse cardResponse = this.applicableCard;
        int iHashCode6 = (iHashCode5 + (cardResponse == null ? 0 : cardResponse.hashCode())) * 31;
        CardResponse cardResponse2 = this.inapplicableCard;
        int iHashCode7 = (iHashCode6 + (cardResponse2 == null ? 0 : cardResponse2.hashCode())) * 31;
        Boolean bool = this.isOrderUpdateNeeded;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isOrderUpdateNeeded() {
        return this.isOrderUpdateNeeded;
    }

    public final void setOrderUpdateNeeded(Boolean bool) {
        this.isOrderUpdateNeeded = bool;
    }

    public String toString() {
        return "OrderCreationData(orderId=" + this.orderId + ", priceSummary=" + this.priceSummary + ", availableItems=" + this.availableItems + ", unavailableItems=" + this.unavailableItems + ", updatedItems=" + this.updatedItems + ", pricesCalculateResult=" + this.pricesCalculateResult + ", inapplicableVouchers=" + this.inapplicableVouchers + ", applicableVouchers=" + this.applicableVouchers + ", applicableCard=" + this.applicableCard + ", inapplicableCard=" + this.inapplicableCard + ", isOrderUpdateNeeded=" + this.isOrderUpdateNeeded + ")";
    }

    public /* synthetic */ OrderCreationData(String str, OrderCreatePriceSummary orderCreatePriceSummary, List list, List list2, List list3, PricesCalculateData pricesCalculateData, List list4, List list5, CardResponse cardResponse, CardResponse cardResponse2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, orderCreatePriceSummary, list, list2, list3, pricesCalculateData, list4, list5, cardResponse, cardResponse2, (i & 1024) != 0 ? Boolean.FALSE : bool);
    }
}
