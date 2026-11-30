package com.disney.commerce.hkdlcommercelib.domain.entity.response;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0081\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006,"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", C4Constants.LogDomain.DEFAULT, "priceSummary", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PriceSummary;", "availableItems", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Product;", "updatedItems", "unavailableItems", "inapplicableVouchers", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PriceVoucher;", "applicableVouchers", "applicableCard", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "inapplicableCard", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PriceSummary;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;)V", "getPriceSummary", "()Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PriceSummary;", "getAvailableItems", "()Ljava/util/List;", "getUpdatedItems", "getUnavailableItems", "getInapplicableVouchers", "getApplicableVouchers", "getApplicableCard", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "getInapplicableCard", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PricesCalculateData {
    public static final int $stable = 8;
    private final CardResponse applicableCard;
    private final List<PriceVoucher> applicableVouchers;
    private final List<Product> availableItems;
    private final CardResponse inapplicableCard;
    private final List<PriceVoucher> inapplicableVouchers;
    private final PriceSummary priceSummary;
    private final List<Product> unavailableItems;
    private final List<Product> updatedItems;

    public PricesCalculateData(PriceSummary priceSummary, List<Product> list, List<Product> list2, List<Product> list3, List<PriceVoucher> list4, List<PriceVoucher> list5, CardResponse cardResponse, CardResponse cardResponse2) {
        Intrinsics.checkNotNullParameter(list, "availableItems");
        Intrinsics.checkNotNullParameter(list2, "updatedItems");
        Intrinsics.checkNotNullParameter(list3, "unavailableItems");
        this.priceSummary = priceSummary;
        this.availableItems = list;
        this.updatedItems = list2;
        this.unavailableItems = list3;
        this.inapplicableVouchers = list4;
        this.applicableVouchers = list5;
        this.applicableCard = cardResponse;
        this.inapplicableCard = cardResponse2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricesCalculateData copy$default(PricesCalculateData pricesCalculateData, PriceSummary priceSummary, List list, List list2, List list3, List list4, List list5, CardResponse cardResponse, CardResponse cardResponse2, int i, Object obj) {
        if ((i & 1) != 0) {
            priceSummary = pricesCalculateData.priceSummary;
        }
        if ((i & 2) != 0) {
            list = pricesCalculateData.availableItems;
        }
        if ((i & 4) != 0) {
            list2 = pricesCalculateData.updatedItems;
        }
        if ((i & 8) != 0) {
            list3 = pricesCalculateData.unavailableItems;
        }
        if ((i & 16) != 0) {
            list4 = pricesCalculateData.inapplicableVouchers;
        }
        if ((i & 32) != 0) {
            list5 = pricesCalculateData.applicableVouchers;
        }
        if ((i & 64) != 0) {
            cardResponse = pricesCalculateData.applicableCard;
        }
        if ((i & 128) != 0) {
            cardResponse2 = pricesCalculateData.inapplicableCard;
        }
        CardResponse cardResponse3 = cardResponse;
        CardResponse cardResponse4 = cardResponse2;
        List list6 = list4;
        List list7 = list5;
        return pricesCalculateData.copy(priceSummary, list, list2, list3, list6, list7, cardResponse3, cardResponse4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    public final List<Product> component2() {
        return this.availableItems;
    }

    public final List<Product> component3() {
        return this.updatedItems;
    }

    public final List<Product> component4() {
        return this.unavailableItems;
    }

    public final List<PriceVoucher> component5() {
        return this.inapplicableVouchers;
    }

    public final List<PriceVoucher> component6() {
        return this.applicableVouchers;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CardResponse getApplicableCard() {
        return this.applicableCard;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CardResponse getInapplicableCard() {
        return this.inapplicableCard;
    }

    public final PricesCalculateData copy(PriceSummary priceSummary, List<Product> availableItems, List<Product> updatedItems, List<Product> unavailableItems, List<PriceVoucher> inapplicableVouchers, List<PriceVoucher> applicableVouchers, CardResponse applicableCard, CardResponse inapplicableCard) {
        Intrinsics.checkNotNullParameter(availableItems, "availableItems");
        Intrinsics.checkNotNullParameter(updatedItems, "updatedItems");
        Intrinsics.checkNotNullParameter(unavailableItems, "unavailableItems");
        return new PricesCalculateData(priceSummary, availableItems, updatedItems, unavailableItems, inapplicableVouchers, applicableVouchers, applicableCard, inapplicableCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricesCalculateData)) {
            return false;
        }
        PricesCalculateData pricesCalculateData = (PricesCalculateData) other;
        return Intrinsics.areEqual(this.priceSummary, pricesCalculateData.priceSummary) && Intrinsics.areEqual(this.availableItems, pricesCalculateData.availableItems) && Intrinsics.areEqual(this.updatedItems, pricesCalculateData.updatedItems) && Intrinsics.areEqual(this.unavailableItems, pricesCalculateData.unavailableItems) && Intrinsics.areEqual(this.inapplicableVouchers, pricesCalculateData.inapplicableVouchers) && Intrinsics.areEqual(this.applicableVouchers, pricesCalculateData.applicableVouchers) && Intrinsics.areEqual(this.applicableCard, pricesCalculateData.applicableCard) && Intrinsics.areEqual(this.inapplicableCard, pricesCalculateData.inapplicableCard);
    }

    public final CardResponse getApplicableCard() {
        return this.applicableCard;
    }

    public final List<PriceVoucher> getApplicableVouchers() {
        return this.applicableVouchers;
    }

    public final List<Product> getAvailableItems() {
        return this.availableItems;
    }

    public final CardResponse getInapplicableCard() {
        return this.inapplicableCard;
    }

    public final List<PriceVoucher> getInapplicableVouchers() {
        return this.inapplicableVouchers;
    }

    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    public final List<Product> getUnavailableItems() {
        return this.unavailableItems;
    }

    public final List<Product> getUpdatedItems() {
        return this.updatedItems;
    }

    public int hashCode() {
        PriceSummary priceSummary = this.priceSummary;
        int iHashCode = (((((((priceSummary == null ? 0 : priceSummary.hashCode()) * 31) + this.availableItems.hashCode()) * 31) + this.updatedItems.hashCode()) * 31) + this.unavailableItems.hashCode()) * 31;
        List<PriceVoucher> list = this.inapplicableVouchers;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PriceVoucher> list2 = this.applicableVouchers;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CardResponse cardResponse = this.applicableCard;
        int iHashCode4 = (iHashCode3 + (cardResponse == null ? 0 : cardResponse.hashCode())) * 31;
        CardResponse cardResponse2 = this.inapplicableCard;
        return iHashCode4 + (cardResponse2 != null ? cardResponse2.hashCode() : 0);
    }

    public String toString() {
        return "PricesCalculateData(priceSummary=" + this.priceSummary + ", availableItems=" + this.availableItems + ", updatedItems=" + this.updatedItems + ", unavailableItems=" + this.unavailableItems + ", inapplicableVouchers=" + this.inapplicableVouchers + ", applicableVouchers=" + this.applicableVouchers + ", applicableCard=" + this.applicableCard + ", inapplicableCard=" + this.inapplicableCard + ")";
    }
}
