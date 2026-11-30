package com.disney.commerce.hkdlcommercelib.domain.entity.request;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003JM\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/PricesCalculateProductRequest;", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE, C4Constants.LogDomain.DEFAULT, "salesChannel", "products", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/PricesCalculateProduct;", "vouchers", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/VoucherRequest;", "card", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;)V", "getLanguage", "()Ljava/lang/String;", "getSalesChannel", "getProducts", "()Ljava/util/List;", "getVouchers", "getCard", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PricesCalculateProductRequest {
    public static final int $stable = 8;
    private final CardResponse card;
    private final String language;
    private final List<PricesCalculateProduct> products;
    private final String salesChannel;
    private final List<VoucherRequest> vouchers;

    public PricesCalculateProductRequest(String str, String str2, List<PricesCalculateProduct> list, List<VoucherRequest> list2, CardResponse cardResponse) {
        Intrinsics.checkNotNullParameter(str, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE);
        Intrinsics.checkNotNullParameter(list, "products");
        this.language = str;
        this.salesChannel = str2;
        this.products = list;
        this.vouchers = list2;
        this.card = cardResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricesCalculateProductRequest copy$default(PricesCalculateProductRequest pricesCalculateProductRequest, String str, String str2, List list, List list2, CardResponse cardResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pricesCalculateProductRequest.language;
        }
        if ((i & 2) != 0) {
            str2 = pricesCalculateProductRequest.salesChannel;
        }
        if ((i & 4) != 0) {
            list = pricesCalculateProductRequest.products;
        }
        if ((i & 8) != 0) {
            list2 = pricesCalculateProductRequest.vouchers;
        }
        if ((i & 16) != 0) {
            cardResponse = pricesCalculateProductRequest.card;
        }
        CardResponse cardResponse2 = cardResponse;
        List list3 = list;
        return pricesCalculateProductRequest.copy(str, str2, list3, list2, cardResponse2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSalesChannel() {
        return this.salesChannel;
    }

    public final List<PricesCalculateProduct> component3() {
        return this.products;
    }

    public final List<VoucherRequest> component4() {
        return this.vouchers;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CardResponse getCard() {
        return this.card;
    }

    public final PricesCalculateProductRequest copy(String language, String salesChannel, List<PricesCalculateProduct> products, List<VoucherRequest> vouchers, CardResponse card) {
        Intrinsics.checkNotNullParameter(language, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE);
        Intrinsics.checkNotNullParameter(products, "products");
        return new PricesCalculateProductRequest(language, salesChannel, products, vouchers, card);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricesCalculateProductRequest)) {
            return false;
        }
        PricesCalculateProductRequest pricesCalculateProductRequest = (PricesCalculateProductRequest) other;
        return Intrinsics.areEqual(this.language, pricesCalculateProductRequest.language) && Intrinsics.areEqual(this.salesChannel, pricesCalculateProductRequest.salesChannel) && Intrinsics.areEqual(this.products, pricesCalculateProductRequest.products) && Intrinsics.areEqual(this.vouchers, pricesCalculateProductRequest.vouchers) && Intrinsics.areEqual(this.card, pricesCalculateProductRequest.card);
    }

    public final CardResponse getCard() {
        return this.card;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final List<PricesCalculateProduct> getProducts() {
        return this.products;
    }

    public final String getSalesChannel() {
        return this.salesChannel;
    }

    public final List<VoucherRequest> getVouchers() {
        return this.vouchers;
    }

    public int hashCode() {
        int iHashCode = this.language.hashCode() * 31;
        String str = this.salesChannel;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.products.hashCode()) * 31;
        List<VoucherRequest> list = this.vouchers;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        CardResponse cardResponse = this.card;
        return iHashCode3 + (cardResponse != null ? cardResponse.hashCode() : 0);
    }

    public String toString() {
        return "PricesCalculateProductRequest(language=" + this.language + ", salesChannel=" + this.salesChannel + ", products=" + this.products + ", vouchers=" + this.vouchers + ", card=" + this.card + ")";
    }

    public /* synthetic */ PricesCalculateProductRequest(String str, String str2, List list, List list2, CardResponse cardResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? null : cardResponse);
    }
}
