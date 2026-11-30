package com.disney.commerce.hkdlcommercelib.domain.entity.response;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J5\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/ProductPriceResponse;", C4Constants.LogDomain.DEFAULT, "productPrice", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Price;", "code", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Localization;", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getProductPrice", "()Ljava/util/Map;", "getCode", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductPriceResponse {
    public static final int $stable = 8;
    private final Map<String, Localization> code;
    private final Map<String, Price> productPrice;

    public ProductPriceResponse(Map<String, Price> map, Map<String, Localization> map2) {
        Intrinsics.checkNotNullParameter(map, "productPrice");
        Intrinsics.checkNotNullParameter(map2, "code");
        this.productPrice = map;
        this.code = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductPriceResponse copy$default(ProductPriceResponse productPriceResponse, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = productPriceResponse.productPrice;
        }
        if ((i & 2) != 0) {
            map2 = productPriceResponse.code;
        }
        return productPriceResponse.copy(map, map2);
    }

    public final Map<String, Price> component1() {
        return this.productPrice;
    }

    public final Map<String, Localization> component2() {
        return this.code;
    }

    public final ProductPriceResponse copy(Map<String, Price> productPrice, Map<String, Localization> code) {
        Intrinsics.checkNotNullParameter(productPrice, "productPrice");
        Intrinsics.checkNotNullParameter(code, "code");
        return new ProductPriceResponse(productPrice, code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductPriceResponse)) {
            return false;
        }
        ProductPriceResponse productPriceResponse = (ProductPriceResponse) other;
        return Intrinsics.areEqual(this.productPrice, productPriceResponse.productPrice) && Intrinsics.areEqual(this.code, productPriceResponse.code);
    }

    public final Map<String, Localization> getCode() {
        return this.code;
    }

    public final Map<String, Price> getProductPrice() {
        return this.productPrice;
    }

    public int hashCode() {
        return (this.productPrice.hashCode() * 31) + this.code.hashCode();
    }

    public String toString() {
        return "ProductPriceResponse(productPrice=" + this.productPrice + ", code=" + this.code + ")";
    }
}
