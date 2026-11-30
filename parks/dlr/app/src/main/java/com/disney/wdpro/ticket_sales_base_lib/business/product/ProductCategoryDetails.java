package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.google.common.base.o;
import java.io.Serializable;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ProductCategoryDetails implements Serializable {
    private static final long serialVersionUID = 1;
    private final ProductCategoryType productCategoryType;
    private final Set<String> productIdsForCategoryType;

    public ProductCategoryDetails(ProductCategoryType productCategoryType, Set<String> set) {
        this.productCategoryType = productCategoryType;
        this.productIdsForCategoryType = set;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ProductCategoryDetails) {
            ProductCategoryDetails productCategoryDetails = (ProductCategoryDetails) obj;
            if (o.a(this.productCategoryType, productCategoryDetails.productCategoryType) && o.a(this.productIdsForCategoryType, productCategoryDetails.productIdsForCategoryType)) {
                return true;
            }
        }
        return false;
    }

    public ProductCategoryType getProductCategoryType() {
        return this.productCategoryType;
    }

    public Set<String> getProductIds() {
        return Collections.unmodifiableSet(this.productIdsForCategoryType);
    }

    public int hashCode() {
        return o.b(new Object[]{this.productCategoryType}) + o.b(new Object[]{this.productIdsForCategoryType});
    }

    public String toString() {
        return String.format("Product details %s[%s]", this.productCategoryType, this.productIdsForCategoryType);
    }
}
