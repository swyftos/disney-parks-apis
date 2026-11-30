package com.disney.commerce.hkdlcommercelib.domain.entity.response;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Product;", C4Constants.LogDomain.DEFAULT, "referenceId", C4Constants.LogDomain.DEFAULT, "signature", "detail", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/ProductDetail;", "quantity", C4Constants.LogDomain.DEFAULT, "price", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/ProductPrice;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILcom/disney/commerce/hkdlcommercelib/domain/entity/response/ProductPrice;)V", "getReferenceId", "()Ljava/lang/String;", "getSignature", "getDetail", "()Ljava/util/List;", "getQuantity", "()I", "getPrice", "()Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/ProductPrice;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Product {
    public static final int $stable = 8;
    private final List<ProductDetail> detail;
    private final ProductPrice price;
    private final int quantity;
    private final String referenceId;
    private final String signature;

    public Product(String str, String str2, List<ProductDetail> list, int i, ProductPrice productPrice) {
        Intrinsics.checkNotNullParameter(str2, "signature");
        this.referenceId = str;
        this.signature = str2;
        this.detail = list;
        this.quantity = i;
        this.price = productPrice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Product copy$default(Product product, String str, String str2, List list, int i, ProductPrice productPrice, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = product.referenceId;
        }
        if ((i2 & 2) != 0) {
            str2 = product.signature;
        }
        if ((i2 & 4) != 0) {
            list = product.detail;
        }
        if ((i2 & 8) != 0) {
            i = product.quantity;
        }
        if ((i2 & 16) != 0) {
            productPrice = product.price;
        }
        ProductPrice productPrice2 = productPrice;
        List list2 = list;
        return product.copy(str, str2, list2, i, productPrice2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    public final List<ProductDetail> component3() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ProductPrice getPrice() {
        return this.price;
    }

    public final Product copy(String referenceId, String signature, List<ProductDetail> detail, int quantity, ProductPrice price) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new Product(referenceId, signature, detail, quantity, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Product)) {
            return false;
        }
        Product product = (Product) other;
        return Intrinsics.areEqual(this.referenceId, product.referenceId) && Intrinsics.areEqual(this.signature, product.signature) && Intrinsics.areEqual(this.detail, product.detail) && this.quantity == product.quantity && Intrinsics.areEqual(this.price, product.price);
    }

    public final List<ProductDetail> getDetail() {
        return this.detail;
    }

    public final ProductPrice getPrice() {
        return this.price;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        String str = this.referenceId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.signature.hashCode()) * 31;
        List<ProductDetail> list = this.detail;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31;
        ProductPrice productPrice = this.price;
        return iHashCode2 + (productPrice != null ? productPrice.hashCode() : 0);
    }

    public String toString() {
        return "Product(referenceId=" + this.referenceId + ", signature=" + this.signature + ", detail=" + this.detail + ", quantity=" + this.quantity + ", price=" + this.price + ")";
    }
}
