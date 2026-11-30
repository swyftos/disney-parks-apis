package com.disney.commerce.hkdlcommercelib.models.requests;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011¨\u0006'"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateRequest;", C4Constants.LogDomain.DEFAULT, "salesChannel", C4Constants.LogDomain.DEFAULT, "products", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateProductItem;", "vouchers", "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateVoucher;", "card", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "orderOptions", "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateOrderOption;", "fulfillmentLocation", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateOrderOption;Ljava/lang/String;)V", "getSalesChannel", "()Ljava/lang/String;", "getProducts", "()Ljava/util/List;", "getVouchers", "getCard", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "getOrderOptions", "()Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateOrderOption;", "getFulfillmentLocation", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketCreateRequest {
    public static final int $stable = 8;
    private final CardResponse card;
    private final String fulfillmentLocation;
    private final BasketCreateOrderOption orderOptions;
    private final List<BasketCreateProductItem> products;
    private final String salesChannel;
    private final List<BasketCreateVoucher> vouchers;

    public BasketCreateRequest() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasketCreateRequest copy$default(BasketCreateRequest basketCreateRequest, String str, List list, List list2, CardResponse cardResponse, BasketCreateOrderOption basketCreateOrderOption, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = basketCreateRequest.salesChannel;
        }
        if ((i & 2) != 0) {
            list = basketCreateRequest.products;
        }
        if ((i & 4) != 0) {
            list2 = basketCreateRequest.vouchers;
        }
        if ((i & 8) != 0) {
            cardResponse = basketCreateRequest.card;
        }
        if ((i & 16) != 0) {
            basketCreateOrderOption = basketCreateRequest.orderOptions;
        }
        if ((i & 32) != 0) {
            str2 = basketCreateRequest.fulfillmentLocation;
        }
        BasketCreateOrderOption basketCreateOrderOption2 = basketCreateOrderOption;
        String str3 = str2;
        return basketCreateRequest.copy(str, list, list2, cardResponse, basketCreateOrderOption2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSalesChannel() {
        return this.salesChannel;
    }

    public final List<BasketCreateProductItem> component2() {
        return this.products;
    }

    public final List<BasketCreateVoucher> component3() {
        return this.vouchers;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CardResponse getCard() {
        return this.card;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BasketCreateOrderOption getOrderOptions() {
        return this.orderOptions;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFulfillmentLocation() {
        return this.fulfillmentLocation;
    }

    public final BasketCreateRequest copy(String salesChannel, List<BasketCreateProductItem> products, List<BasketCreateVoucher> vouchers, CardResponse card, BasketCreateOrderOption orderOptions, String fulfillmentLocation) {
        Intrinsics.checkNotNullParameter(products, "products");
        return new BasketCreateRequest(salesChannel, products, vouchers, card, orderOptions, fulfillmentLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketCreateRequest)) {
            return false;
        }
        BasketCreateRequest basketCreateRequest = (BasketCreateRequest) other;
        return Intrinsics.areEqual(this.salesChannel, basketCreateRequest.salesChannel) && Intrinsics.areEqual(this.products, basketCreateRequest.products) && Intrinsics.areEqual(this.vouchers, basketCreateRequest.vouchers) && Intrinsics.areEqual(this.card, basketCreateRequest.card) && Intrinsics.areEqual(this.orderOptions, basketCreateRequest.orderOptions) && Intrinsics.areEqual(this.fulfillmentLocation, basketCreateRequest.fulfillmentLocation);
    }

    public final CardResponse getCard() {
        return this.card;
    }

    public final String getFulfillmentLocation() {
        return this.fulfillmentLocation;
    }

    public final BasketCreateOrderOption getOrderOptions() {
        return this.orderOptions;
    }

    public final List<BasketCreateProductItem> getProducts() {
        return this.products;
    }

    public final String getSalesChannel() {
        return this.salesChannel;
    }

    public final List<BasketCreateVoucher> getVouchers() {
        return this.vouchers;
    }

    public int hashCode() {
        String str = this.salesChannel;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.products.hashCode()) * 31;
        List<BasketCreateVoucher> list = this.vouchers;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        CardResponse cardResponse = this.card;
        int iHashCode3 = (iHashCode2 + (cardResponse == null ? 0 : cardResponse.hashCode())) * 31;
        BasketCreateOrderOption basketCreateOrderOption = this.orderOptions;
        int iHashCode4 = (iHashCode3 + (basketCreateOrderOption == null ? 0 : basketCreateOrderOption.hashCode())) * 31;
        String str2 = this.fulfillmentLocation;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "BasketCreateRequest(salesChannel=" + this.salesChannel + ", products=" + this.products + ", vouchers=" + this.vouchers + ", card=" + this.card + ", orderOptions=" + this.orderOptions + ", fulfillmentLocation=" + this.fulfillmentLocation + ")";
    }

    public BasketCreateRequest(String str, List<BasketCreateProductItem> list, List<BasketCreateVoucher> list2, CardResponse cardResponse, BasketCreateOrderOption basketCreateOrderOption, String str2) {
        Intrinsics.checkNotNullParameter(list, "products");
        this.salesChannel = str;
        this.products = list;
        this.vouchers = list2;
        this.card = cardResponse;
        this.orderOptions = basketCreateOrderOption;
        this.fulfillmentLocation = str2;
    }

    public /* synthetic */ BasketCreateRequest(String str, List list, List list2, CardResponse cardResponse, BasketCreateOrderOption basketCreateOrderOption, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : cardResponse, (i & 16) != 0 ? null : basketCreateOrderOption, (i & 32) != 0 ? null : str2);
    }
}
