package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductResponse;", "", "product", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductDetails;", "oneClickToggle", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/FeatureToggle;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductDetails;Lcom/disney/wdpro/ma/orion/services/ea/models/response/FeatureToggle;)V", "getProduct", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductDetails;", "getOneClickToggle", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/FeatureToggle;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductResponse {

    @Nullable
    private final FeatureToggle oneClickToggle;

    @Nullable
    private final ProductDetails product;

    public ProductResponse(@Nullable ProductDetails productDetails, @Nullable FeatureToggle featureToggle) {
        this.product = productDetails;
        this.oneClickToggle = featureToggle;
    }

    public static /* synthetic */ ProductResponse copy$default(ProductResponse productResponse, ProductDetails productDetails, FeatureToggle featureToggle, int i, Object obj) {
        if ((i & 1) != 0) {
            productDetails = productResponse.product;
        }
        if ((i & 2) != 0) {
            featureToggle = productResponse.oneClickToggle;
        }
        return productResponse.copy(productDetails, featureToggle);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProductDetails getProduct() {
        return this.product;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FeatureToggle getOneClickToggle() {
        return this.oneClickToggle;
    }

    @NotNull
    public final ProductResponse copy(@Nullable ProductDetails product, @Nullable FeatureToggle oneClickToggle) {
        return new ProductResponse(product, oneClickToggle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductResponse)) {
            return false;
        }
        ProductResponse productResponse = (ProductResponse) other;
        return Intrinsics.areEqual(this.product, productResponse.product) && Intrinsics.areEqual(this.oneClickToggle, productResponse.oneClickToggle);
    }

    @Nullable
    public final FeatureToggle getOneClickToggle() {
        return this.oneClickToggle;
    }

    @Nullable
    public final ProductDetails getProduct() {
        return this.product;
    }

    public int hashCode() {
        ProductDetails productDetails = this.product;
        int iHashCode = (productDetails == null ? 0 : productDetails.hashCode()) * 31;
        FeatureToggle featureToggle = this.oneClickToggle;
        return iHashCode + (featureToggle != null ? featureToggle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductResponse(product=" + this.product + ", oneClickToggle=" + this.oneClickToggle + ")";
    }
}
